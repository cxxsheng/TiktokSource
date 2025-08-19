package X;

import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1INZ, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1INZ {
    public final WindowInsetsCompat LIZ;
    public Insets[] LIZIZ;

    public WindowInsetsCompat LIZIZ() {
        throw null;
    }

    public void LIZLLL(Insets insets) {
    }

    public void LJ(Insets insets) {
        throw null;
    }

    public void LJFF(Insets insets) {
    }

    public void LJI(Insets insets) {
        throw null;
    }

    public void LJII(Insets insets) {
    }

    public C1INZ() {
        this(new WindowInsetsCompat((WindowInsetsCompat) null));
    }

    public final void LIZ() {
        Insets[] insetsArr = this.LIZIZ;
        if (insetsArr != null) {
            Insets insets = insetsArr[WindowInsetsCompat.Type.LIZ(1)];
            Insets insets2 = this.LIZIZ[WindowInsetsCompat.Type.LIZ(2)];
            if (insets2 == null) {
                insets2 = this.LIZ.getInsets(2);
            }
            if (insets == null) {
                insets = this.LIZ.getInsets(1);
            }
            LJI(Insets.LIZ(insets, insets2));
            Insets insets3 = this.LIZIZ[WindowInsetsCompat.Type.LIZ(16)];
            if (insets3 != null) {
                LJFF(insets3);
            }
            Insets insets4 = this.LIZIZ[WindowInsetsCompat.Type.LIZ(32)];
            if (insets4 != null) {
                LIZLLL(insets4);
            }
            Insets insets5 = this.LIZIZ[WindowInsetsCompat.Type.LIZ(64)];
            if (insets5 != null) {
                LJII(insets5);
            }
        }
    }

    public C1INZ(WindowInsetsCompat windowInsetsCompat) {
        this.LIZ = windowInsetsCompat;
    }

    public void LIZJ(int i, Insets insets) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new Insets[9];
        }
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                this.LIZIZ[WindowInsetsCompat.Type.LIZ(i2)] = insets;
            }
            i2 <<= 1;
        } while (i2 <= 256);
    }
}
