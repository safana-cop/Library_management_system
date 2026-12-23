
import java.util.*;
import java.io.*;

public class library {

    ArrayList<Book> books = new ArrayList<>();

    library() {
        loadBooks();
    }

    void addBook(Book b) {
        books.add(b);
        saveBooks();
        System.out.println("Book added successfully!");
    }

    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }

    void searchBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                b.display();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    saveBooks();
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book already issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (b.isIssued) {
                    b.isIssued = false;
                    saveBooks();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not issued.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    void saveBooks() {
        try {
            FileWriter fw = new FileWriter("books.txt");

            for (Book b : books) {
                fw.write(b.id + "," + b.name + "," +
                         b.author + "," + b.isIssued + "\n");
            }

            fw.close();

        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    void loadBooks() {
        try {
            File file = new File("books.txt");

            if (!file.exists()) {
                return;
            }

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String data[] = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String author = data[2];
                boolean issued = Boolean.parseBoolean(data[3]);

                Book b = new Book(id, name, author);
                b.isIssued = issued;

                books.add(b);
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading books.");
        }
    }
}
