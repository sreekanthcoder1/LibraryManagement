import java.util.*;


    interface Library {
        void librarian();
        void Students();
        void staffs();
        int availableBooks();
    }

    abstract class Books implements Library {
        Map<String, Integer> bookCodes = new LinkedHashMap<>();

        public Books() {
            // Initialize available books
            bookCodes.put("English", 54710);
            bookCodes.put("Physics", 15201);
            bookCodes.put("Chemistry", 32518);
            bookCodes.put("Mathematics", 65451);
            bookCodes.put("OOPS", 32905);
        }

        @Override
        public int availableBooks() {
            System.out.println("\n📚 Available Books:");
            for (Map.Entry<String, Integer> pair : bookCodes.entrySet()) {
                System.out.println("- " + pair.getKey() + " [Code: " + pair.getValue() + "]");
            }
            return bookCodes.size();
        }
    }

    class LibraryHead extends Books {

        @Override
        public void Students() {
            System.out.println("\n👩‍🎓 Student View:");
            List<String> booksToBorrow = new ArrayList<>();
            int count = 0;

            // Pick first 2 books
            for (String book : bookCodes.keySet()) {
                if (count < 2) {
                    booksToBorrow.add(book);
                    count++;
                }
            }

            // Remove borrowed books
            for (String book : booksToBorrow) {
                System.out.println("Student borrowed: " + book);
                bookCodes.remove(book);
            }
        }

        @Override
        public void staffs() {
            System.out.println("\n👨‍🏫 Staff View:");
            Iterator<String> iterator = bookCodes.keySet().iterator();
            if (iterator.hasNext()) {
                String book = iterator.next();
                System.out.println("Staff borrowed: " + book);
                bookCodes.remove(book);
            }
        }

        @Override
        public void librarian() {
            System.out.println("\n👨‍🏫 Librarian View:");
            int total = availableBooks();
            System.out.println("Total available books now: " + total);
        }
    }

    class MainLibrary {
        public static void main(String[] args) {
            LibraryHead lib = new LibraryHead();

            // Before any borrowing
            lib.librarian();

            // Student borrows 2 books
            lib.Students();

            // Staff borrows 1 book
            lib.staffs();

            // Librarian checks remaining
            lib.librarian();
        }
    }
