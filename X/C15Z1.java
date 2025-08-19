package X;

import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Z1, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15Z1 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final View LIZ;
    public C15Z3 LIZIZ;
    public int LIZJ;

    public C15Z1(Dialog dialog) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.15Z2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    C15Z1 c15z1 = this.a;
                    if (c15z1.LIZJ == 0) {
                        c15z1.LIZJ = c15z1.LIZ.getHeight();
                    }
                    C15Z1 c15z12 = this.a;
                    if (c15z12.LIZJ == c15z12.LIZ.getHeight()) {
                        return;
                    }
                    C15Z1 c15z13 = this.a;
                    if (c15z13.LIZJ - c15z13.LIZ.getHeight() > 200) {
                        C15Z3 c15z3 = this.a.LIZIZ;
                        if (c15z3 != null) {
                            c15z3.LIZIZ();
                        }
                    } else {
                        C15Z3 c15z32 = this.a.LIZIZ;
                        if (c15z32 != null) {
                            c15z32.LIZ();
                        }
                    }
                    C15Z1 c15z14 = this.a;
                    c15z14.LIZJ = c15z14.LIZ.getHeight();
                }
            });
        }
    }
}
