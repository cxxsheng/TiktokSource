package X;

import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1INg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2386411INg extends C2386351INa {
    public Insets LJIIL;

    @Override // X.C2386361INb
    public boolean LJIILJJIL() {
        return this.LIZJ.isConsumed();
    }

    @Override // X.C2386361INb
    public WindowInsetsCompat LIZIZ() {
        return WindowInsetsCompat.toWindowInsetsCompat(this.LIZJ.consumeStableInsets());
    }

    @Override // X.C2386361INb
    public WindowInsetsCompat LIZJ() {
        return WindowInsetsCompat.toWindowInsetsCompat(this.LIZJ.consumeSystemWindowInsets());
    }

    @Override // X.C2386361INb
    public final Insets LJIIIZ() {
        if (this.LJIIL == null) {
            this.LJIIL = Insets.LIZIZ(this.LIZJ.getStableInsetLeft(), this.LIZJ.getStableInsetTop(), this.LIZJ.getStableInsetRight(), this.LIZJ.getStableInsetBottom());
        }
        return this.LJIIL;
    }

    @Override // X.C2386361INb
    public void LJIJJ(Insets insets) {
        this.LJIIL = insets;
    }

    public C2386411INg(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    public C2386411INg(WindowInsetsCompat windowInsetsCompat, C2386411INg c2386411INg) {
        super(windowInsetsCompat, c2386411INg);
        this.LJIIL = c2386411INg.LJIIL;
    }
}
