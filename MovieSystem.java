import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

class Movie {
    private String name;
    private int availableSeats;

    public Movie(String name, int availableSeats) {
        this.name = name;
        this.availableSeats = availableSeats;
    }

    public String getName() {
        return name;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void bookSeat(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
        }
    }
}

class Booking {
    private String customerName;
    private String movieName;
    private int seats;

    public Booking(String customerName, String movieName, int seats) {
        this.customerName = customerName;
        this.movieName = movieName;
        this.seats = seats;
    }

    public String toString() {
        return customerName + " booked " + seats + " seats for " + movieName;
    }
}

public class MovieSystem extends Application {

    ArrayList<Movie> movies = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    @Override
    public void start(Stage stage) {

        TextField movieNameField = new TextField();
        movieNameField.setPromptText("Movie Name");

        TextField seatsField = new TextField();
        seatsField.setPromptText("Seats");

        TextField customerField = new TextField();
        customerField.setPromptText("Customer Name");

        TextArea output = new TextArea();

        Button addMovieBtn = new Button("Add Movie");
        Button bookBtn = new Button("Book Ticket");
        Button viewBtn = new Button("View Bookings");

        // ✅ ADD MOVIE
        addMovieBtn.setOnAction(e -> {
            String name = movieNameField.getText();

            int seats;
            try {
                seats = Integer.parseInt(seatsField.getText());
            } catch (Exception ex) {
                output.setText("Please enter valid number of seats!");
                return;
            }

            movies.add(new Movie(name, seats));
            output.setText("Movie Added!");
        });

        // ✅ BOOK TICKET
        bookBtn.setOnAction(e -> {
            String customer = customerField.getText();
            String movieName = movieNameField.getText();

            int seats;
            try {
                seats = Integer.parseInt(seatsField.getText());
            } catch (Exception ex) {
                output.setText("Please enter valid number of seats!");
                return;
            }

            for (Movie m : movies) {
                if (m.getName().equals(movieName) && m.getAvailableSeats() >= seats) {
                    m.bookSeat(seats);
                    bookings.add(new Booking(customer, movieName, seats));
                    output.setText("Booking Successful!");
                    return;
                }
            }

            output.setText("Booking Failed!");
        });

        // ✅ VIEW BOOKINGS
        viewBtn.setOnAction(e -> {
            String result = "";
            for (Booking b : bookings) {
                result += b.toString() + "\n";
            }
            output.setText(result);
        });

        VBox root = new VBox(10,
                new Label("Movie Ticket System"),
                movieNameField,
                seatsField,
                customerField,
                addMovieBtn,
                bookBtn,
                viewBtn,
                output
        );

        Scene scene = new Scene(root, 350, 400);
        stage.setScene(scene);
        stage.setTitle("Movie Ticket System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}