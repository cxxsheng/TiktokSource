package X;

import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1INb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2386361INb {
    public static final WindowInsetsCompat LIZIZ = new C1INY().LIZ().consumeDisplayCutout().consumeStableInsets().consumeSystemWindowInsets();
    public final WindowInsetsCompat LIZ;

    public void LIZLLL(View view) {
    }

    public void LJ(WindowInsetsCompat windowInsetsCompat) {
    }

    public C1CFC LJFF() {
        return null;
    }

    public boolean LJIILJJIL() {
        return false;
    }

    public boolean LJIILL() {
        return false;
    }

    public boolean LJIILLIIL(int i) {
        return true;
    }

    public void LJIIZILJ(Insets[] insetsArr) {
    }

    public void LJIJ(Insets insets) {
    }

    public void LJIJI(WindowInsetsCompat windowInsetsCompat) {
    }

    public void LJIJJ(Insets insets) {
    }

    public WindowInsetsCompat LIZ() {
        return this.LIZ;
    }

    public WindowInsetsCompat LIZIZ() {
        return this.LIZ;
    }

    public WindowInsetsCompat LIZJ() {
        return this.LIZ;
    }

    public Insets LJIIIZ() {
        return Insets.LIZ;
    }

    public Insets LJIIJJI() {
        return Insets.LIZ;
    }

    public Insets LJIIIIZZ() {
        return LJIIJJI();
    }

    public Insets LJIIJ() {
        return LJIIJJI();
    }

    public Insets LJIIL() {
        return LJIIJJI();
    }

    public int hashCode() {
        return C0HKO.LIZIZ(Boolean.valueOf(LJIILL()), Boolean.valueOf(LJIILJJIL()), LJIIJJI(), LJIIIZ(), LJFF());
    }

    public Insets LJI(int i) {
        return Insets.LIZ;
    }

    public C2386361INb(WindowInsetsCompat windowInsetsCompat) {
        this.LIZ = windowInsetsCompat;
    }

    public Insets LJII(int i) {
        if ((i & 8) == 0) {
            return Insets.LIZ;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2386361INb)) {
            return false;
        }
        C2386361INb c2386361INb = (C2386361INb) obj;
        if (LJIILL() == c2386361INb.LJIILL() && LJIILJJIL() == c2386361INb.LJIILJJIL() && C0HKO.LIZ(LJIIJJI(), c2386361INb.LJIIJJI()) && C0HKO.LIZ(LJIIIZ(), c2386361INb.LJIIIZ()) && C0HKO.LIZ(LJFF(), c2386361INb.LJFF())) {
            return true;
        }
        return false;
    }

    public WindowInsetsCompat LJIILIIL(int i, int i2, int i3, int i4) {
        return LIZIZ;
    }
}
