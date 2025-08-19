package X;

import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1INf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2386401INf extends C2386371INc {
    public Insets LJIILIIL;
    public Insets LJIILJJIL;
    public Insets LJIILL;

    @Override // X.C2386411INg, X.C2386361INb
    public void LJIJJ(Insets insets) {
    }

    @Override // X.C2386361INb
    public Insets LJIIIIZZ() {
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = Insets.LIZJ(this.LIZJ.getMandatorySystemGestureInsets());
        }
        return this.LJIILJJIL;
    }

    @Override // X.C2386361INb
    public Insets LJIIJ() {
        if (this.LJIILIIL == null) {
            this.LJIILIIL = Insets.LIZJ(this.LIZJ.getSystemGestureInsets());
        }
        return this.LJIILIIL;
    }

    @Override // X.C2386361INb
    public Insets LJIIL() {
        if (this.LJIILL == null) {
            this.LJIILL = Insets.LIZJ(this.LIZJ.getTappableElementInsets());
        }
        return this.LJIILL;
    }

    public C2386401INf(WindowInsetsCompat windowInsetsCompat, C2386401INf c2386401INf) {
        super(windowInsetsCompat, c2386401INf);
    }

    public C2386401INf(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    @Override // X.C2386351INa, X.C2386361INb
    public WindowInsetsCompat LJIILIIL(int i, int i2, int i3, int i4) {
        return WindowInsetsCompat.toWindowInsetsCompat(this.LIZJ.inset(i, i2, i3, i4));
    }
}
