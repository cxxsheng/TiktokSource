package X;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.collection.RenamedSimpleArrayMap;
import com.GlobalProxyLancet;

/* renamed from: X.19gp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21646419gp extends C21646019gl {
    public final WindowInsetsController LIZ;
    public final C21646519gq LIZIZ;
    public final Window LIZJ;

    @Override // X.C21646019gl
    public final int LIZ() {
        return this.LIZ.getSystemBarsBehavior();
    }

    @Override // X.C21646019gl
    public final boolean LIZJ() {
        if ((this.LIZ.getSystemBarsAppearance() & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.C21646019gl
    public final void LJFF(int i) {
        this.LIZ.setSystemBarsBehavior(i);
    }

    @Override // X.C21646019gl
    public final void LIZIZ(int i) {
        if ((i & 8) != 0) {
            this.LIZIZ.LIZ.LIZ();
        }
        this.LIZ.hide(i & (-9));
    }

    @Override // X.C21646019gl
    public final void LJI(int i) {
        if ((i & 8) != 0) {
            this.LIZIZ.LIZ.LIZIZ();
        }
        this.LIZ.show(i & (-9));
    }

    @Override // X.C21646019gl
    public final void LIZLLL(boolean z) {
        if (z) {
            Window window = this.LIZJ;
            if (window != null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 16);
            }
            this.LIZ.setSystemBarsAppearance(16, 16);
            return;
        }
        Window window2 = this.LIZJ;
        if (window2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2) & (-17));
        }
        this.LIZ.setSystemBarsAppearance(0, 16);
    }

    @Override // X.C21646019gl
    public final void LJ(boolean z) {
        if (z) {
            Window window = this.LIZJ;
            if (window != null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 8192);
            }
            this.LIZ.setSystemBarsAppearance(8, 8);
            return;
        }
        Window window2 = this.LIZJ;
        if (window2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2) & (-8193));
        }
        this.LIZ.setSystemBarsAppearance(0, 8);
    }

    public C21646419gp(Window window, C21646519gq c21646519gq) {
        this(window.getInsetsController(), c21646519gq);
        this.LIZJ = window;
    }

    public C21646419gp(WindowInsetsController windowInsetsController, C21646519gq c21646519gq) {
        new RenamedSimpleArrayMap();
        this.LIZ = windowInsetsController;
        this.LIZIZ = c21646519gq;
    }
}
