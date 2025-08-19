package X;

import android.animation.Animator;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0JEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C492960JEt implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ RunnableC492950JEs a;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    public C492960JEt(RunnableC492950JEs runnableC492950JEs) {
        this.a = runnableC492950JEs;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        TimonTransmit.android_view_View_post(this.a.b, new Runnable() { // from class: X.0JEu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewParent parent = this.a.a.b.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a.a.b);
                }
            }
        });
        InterfaceC492980JEv interfaceC492980JEv = this.a.a;
        if (interfaceC492980JEv != null) {
            interfaceC492980JEv.finish();
        }
    }
}
