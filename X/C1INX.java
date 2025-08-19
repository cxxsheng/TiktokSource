package X;

import android.view.WindowInsets;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1INX, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1INX extends C1INZ {
    public final WindowInsets.Builder LIZJ;

    public C1INX() {
        this.LIZJ = new WindowInsets.Builder();
    }

    @Override // X.C1INZ
    public WindowInsetsCompat LIZIZ() {
        LIZ();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(this.LIZJ.build());
        windowInsetsCompat.setOverriddenInsets(this.LIZIZ);
        return windowInsetsCompat;
    }

    @Override // X.C1INZ
    public void LIZLLL(Insets insets) {
        this.LIZJ.setMandatorySystemGestureInsets(insets.LIZLLL());
    }

    @Override // X.C1INZ
    public void LJ(Insets insets) {
        this.LIZJ.setStableInsets(insets.LIZLLL());
    }

    @Override // X.C1INZ
    public void LJFF(Insets insets) {
        this.LIZJ.setSystemGestureInsets(insets.LIZLLL());
    }

    @Override // X.C1INZ
    public void LJI(Insets insets) {
        this.LIZJ.setSystemWindowInsets(insets.LIZLLL());
    }

    @Override // X.C1INZ
    public void LJII(Insets insets) {
        this.LIZJ.setTappableElementInsets(insets.LIZLLL());
    }

    public C1INX(WindowInsetsCompat windowInsetsCompat) {
        WindowInsets.Builder builder;
        super(windowInsetsCompat);
        WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets != null) {
            builder = new WindowInsets.Builder(windowInsets);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.LIZJ = builder;
    }
}
