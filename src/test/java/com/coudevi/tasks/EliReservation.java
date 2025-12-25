package com.coudevi.tasks;

import com.coudevi.interactions.TapOn;
import com.coudevi.interactions.TypeInto;
import com.coudevi.interactions.WaitUntilVisible;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static com.coudevi.ui.ReservationFormUI.*;
import static com.coudevi.ui.ReservationListUI.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class EliReservation implements Task {


    private final String placa;

    public EliReservation(String placa) {
        this.placa = placa;
    }

    public static EliReservation withPlaca(String placa) {
        return instrumented(EliReservation.class, placa);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                TapOn.element(itemWithPlaca(placa)),
                TapOn.element(BTN_DELETE)
        );
    }
}
