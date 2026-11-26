
package tn.enis.calcul;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculMetierTest {

    @Test
    public void testAddition() {
        CalculMetier metier = new CalculMetier();

        assertEquals(19.0, metier.addition(9, 10), 0.0001);
    }

    @Test
    public void testProduit() {
        CalculMetier metier = new CalculMetier();

        assertEquals(90.0, metier.multiplication(9, 10), 0.0001);
    }
}
