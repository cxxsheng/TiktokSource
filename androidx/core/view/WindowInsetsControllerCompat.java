package androidx.core.view;

import X.C21646019gl;
import X.C21646219gn;
import X.C21646419gp;
import X.C21646519gq;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.GlobalProxyLancet;

/* loaded from: classes40.dex */
public final class WindowInsetsControllerCompat {
    public final C21646019gl LIZ;

    public void hide(int i) {
        this.LIZ.LIZIZ(i);
    }

    public void setAppearanceLightNavigationBars(boolean z) {
        this.LIZ.LIZLLL(z);
    }

    public void setAppearanceLightStatusBars(boolean z) {
        this.LIZ.LJ(z);
    }

    public void show(int i) {
        this.LIZ.LJI(i);
    }

    public WindowInsetsControllerCompat(WindowInsetsController windowInsetsController) {
        this.LIZ = new C21646419gp(windowInsetsController, new C21646519gq(windowInsetsController));
    }

    public WindowInsetsControllerCompat(final Window window, View view) {
        final C21646519gq c21646519gq = new C21646519gq(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.LIZ = new C21646419gp(window, c21646519gq);
        } else if (i >= 26) {
            this.LIZ = new C21646219gn(window, c21646519gq) { // from class: X.19gm
                @Override // X.C21646019gl
                public final void LIZLLL(boolean z) {
                    if (z) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(this.LIZ, 134217728);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(this.LIZ, Integer.MIN_VALUE);
                        LJII(16);
                        return;
                    }
                    LJIIIIZZ(16);
                }
            };
        } else {
            this.LIZ = new C21646219gn(window, c21646519gq);
        }
    }
}
