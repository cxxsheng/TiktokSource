package X;

import android.animation.Animator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ixigua.utility.GlobalHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.1Gwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352941Gwr implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final View b;
    public final InterfaceC2352971Gwu d;
    public final int e;
    public final RecyclerView a = null;
    public final int c = 0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(final Animator animator) {
        GlobalHandler.getMainHandler().post(new Runnable(animator) { // from class: X.1Gws
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2352941Gwr c2352941Gwr = this.a;
                if (c2352941Gwr.c == 1) {
                    c2352941Gwr.a.scrollBy(0, -c2352941Gwr.e);
                } else {
                    ViewGroup.LayoutParams layoutParams = c2352941Gwr.b.getLayoutParams();
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.b, layoutParams);
                }
                InterfaceC2352971Gwu interfaceC2352971Gwu = this.a.d;
                if (interfaceC2352971Gwu != null) {
                    interfaceC2352971Gwu.getClass();
                }
            }
        });
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(final Animator animator) {
        GlobalHandler.getMainHandler().post(new Runnable(animator) { // from class: X.1Gwq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                C2352941Gwr c2352941Gwr = this.a;
                if (c2352941Gwr.c == 1) {
                    c2352941Gwr.a.scrollBy(0, -c2352941Gwr.e);
                } else {
                    ViewGroup.LayoutParams layoutParams = c2352941Gwr.b.getLayoutParams();
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.b, layoutParams);
                }
                InterfaceC2352971Gwu interfaceC2352971Gwu = this.a.d;
                if (interfaceC2352971Gwu != null) {
                    C2352821Gwf c2352821Gwf = ((C2352921Gwp) interfaceC2352971Gwu).LIZ;
                    if (c2352821Gwf.d) {
                        c2352821Gwf.GV();
                    }
                }
            }
        });
    }

    public C2352941Gwr(View view, int i, C2352921Gwp c2352921Gwp) {
        this.b = view;
        this.d = c2352921Gwp;
        this.e = i;
    }
}
