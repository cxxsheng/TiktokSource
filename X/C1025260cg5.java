package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1025260cg5 {
    public boolean LIZ;
    public boolean LIZIZ;
    public final View LIZJ;

    public int LIZJ() {
        return 0;
    }

    public void LJ() {
    }

    public void LJFF() {
        throw null;
    }

    public boolean LJI() {
        return !(this instanceof C1025290cg8);
    }

    public final void LJIIIIZZ(boolean z) {
        View view;
        if (this.LIZ == z) {
            return;
        }
        if (z && (view = this.LIZJ) != null) {
            LIZ(view);
        }
        this.LIZ = z;
    }

    public C1025260cg5(ViewStub viewStub) {
        View viewInflate;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = null;
        if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
            int iLIZJ = LIZJ();
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (!(this instanceof C1025230cg2)) {
                    marginLayoutParams.topMargin = iLIZJ;
                } else {
                    marginLayoutParams.bottomMargin = iLIZJ;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, marginLayoutParams);
            }
            viewInflate.setAlpha(0.0f);
            view = viewInflate;
        }
        this.LIZJ = view;
    }

    public static void LIZLLL(C1025260cg5 c1025260cg5) {
        Animation animation;
        Animation animation2;
        c1025260cg5.LIZIZ = false;
        View view = c1025260cg5.LIZJ;
        if (view != null && view.getVisibility() != 8 && ((animation = view.getAnimation()) == null || !animation.hasStarted() || (animation2 = view.getAnimation()) == null || animation2.hasEnded())) {
            if (c1025260cg5.LJI()) {
                c1025260cg5.LIZ(view);
            } else {
                view.setVisibility(8);
                view.setAlpha(0.0f);
            }
        }
        c1025260cg5.LJ();
    }

    public void LIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.animate().alpha(0.0f).setDuration(150L).withEndAction(new Runnable() { // from class: X.0cg6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
            }
        }).start();
    }

    public void LIZIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTranslationY(UnitUtils.dp2px(-16.0d));
        view.animate().translationY(0.0f).alpha(1.0f).setDuration(250L).withStartAction(new Runnable() { // from class: X.0cg7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(0);
            }
        }).start();
    }

    public final void LJII(InterfaceC1024800cfL interfaceC1024800cfL) {
        Animation animation;
        Animation animation2;
        if (this.LIZ) {
            return;
        }
        this.LIZIZ = true;
        View view = this.LIZJ;
        if (view != null && view.getVisibility() != 0 && ((animation = view.getAnimation()) == null || !animation.hasStarted() || (animation2 = view.getAnimation()) == null || animation2.hasEnded())) {
            if (LJI()) {
                LIZIZ(view);
            } else {
                view.setVisibility(0);
                view.setAlpha(1.0f);
            }
        }
        if (interfaceC1024800cfL != null) {
            interfaceC1024800cfL.onShow();
        }
        LJFF();
    }
}
