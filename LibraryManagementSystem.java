import java.util.*;

interface LibraryOperations {
    void issueBook(String bookId, String studentId) throws Exception;
    void returnBook(String bookId, String studentId) throws Exception;
}

abstract class Person {
    private String id;
    private String name;

    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract void displayDetails();
}

class Book {
    private String bookId;
    private String bookName;
    private String authorName;
    private boolean available;

    public Book(String bookId, String bookName, String authorName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.available = true;
    }

    public String getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayDetails() {
        System.out.println("Book ID: " + bookId + ", Name: " + bookName + ", Author: " + authorName + ", Status: " + (available ? "Available" : "Issued"));
    }
}

class Student extends Person {
    private String department;
    private List<Book> borrowedBooks;

    public Student(String id, String name, String department) {
        super(id, name);
        this.department = department;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + getId() + ", Name: " + getName() + ", Department: " + department);
        System.out.println("Borrowed Books: " + borrowedBooks.size());
        for (Book b : borrowedBooks) {
            System.out.println("  - " + b.getBookName());
        }
    }
}

class Librarian extends Person {
    public Librarian(String id, String name) {
        super(id, name);
    }

    @Override
    public void displayDetails() {
        System.out.println("Librarian ID: " + getId() + ", Name: " + getName());
    }
}

class Library implements LibraryOperations {
    private List<Book> books;
    private List<Student> students;
    private Librarian librarian;

    public Library(Librarian librarian) {
        this.books = new ArrayList<>();
        this.students = new ArrayList<>();
        this.librarian = librarian;
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void viewAllBooks() {
        System.out.println("\n=== All Books ===");
        for (Book book : books) {
            book.displayDetails();
        }
    }

    public Book findBook(String bookId) throws Exception {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                return book;
            }
        }
        throw new Exception("Book not found!");
    }

    public Student findStudent(String studentId) throws Exception {
        for (Student student : students) {
            if (student.getId().equals(studentId)) {
                return student;
            }
        }
        throw new Exception("Student not found!");
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    @Override
    public void issueBook(String bookId, String studentId) throws Exception {
        Book book = findBook(bookId);
        Student student = findStudent(studentId);

        if (!book.isAvailable()) {
            throw new Exception("Book already issued!");
        }
        if (student.getBorrowedBooks().size() >= 3) {
            throw new Exception("Student exceeds borrow limit (max 3 books)!");
        }

        book.setAvailable(false);
        student.borrowBook(book);
        System.out.println("Book issued successfully to " + student.getName());
    }

    @Override
    public void returnBook(String bookId, String studentId) throws Exception {
        Book book = findBook(bookId);
        Student student = findStudent(studentId);

        if (book.isAvailable()) {
            throw new Exception("Book is not issued!");
        }
        if (!student.getBorrowedBooks().contains(book)) {
            throw new Exception("Student did not borrow this book!");
        }

        book.setAvailable(true);
        student.returnBook(book);
        System.out.println("Book returned successfully by " + student.getName());
    }

    public void viewStudentDetails(String studentId) throws Exception {
        Student student = findStudent(studentId);
        student.displayDetails();
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Librarian librarian = new Librarian("L001", "Admin Librarian");
        Library library = new Library(librarian);

        while (true) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Add Student");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View Student Details");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        String bid = scanner.nextLine();
                        System.out.print("Enter Book Name: ");
                        String bname = scanner.nextLine();
                        System.out.print("Enter Author: ");
                        String author = scanner.nextLine();
                        library.addBook(new Book(bid, bname, author));
                        break;

                    case 2:
                        library.viewAllBooks();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        String sid = scanner.nextLine();
                        System.out.print("Enter Student Name: ");
                        String sname = scanner.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = scanner.nextLine();
                        library.addStudent(new Student(sid, sname, dept));
                        break;

                    case 4:
                        System.out.print("Enter Book ID: ");
                        String ibid = scanner.nextLine();
                        System.out.print("Enter Student ID: ");
                        String isid = scanner.nextLine();
                        library.issueBook(ibid, isid);
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        String rbid = scanner.nextLine();
                        System.out.print("Enter Student ID: ");
                        String rsid = scanner.nextLine();
                        library.returnBook(rbid, rsid);
                        break;

                    case 6:
                        System.out.print("Enter Student ID: ");
                        String vsid = scanner.nextLine();
                        library.viewStudentDetails(vsid);
                        break;

                    case 7:
                        System.out.println("Thank you for using the system!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}