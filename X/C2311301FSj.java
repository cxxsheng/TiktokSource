package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.1FSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311301FSj implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final InterfaceC2311391FSs a;
    public final InterfaceC2311411FSu b;
    public final FrameLayout c;
    public LottieAnimationView d;
    public int e;
    public boolean f;
    public final ValueAnimator.AnimatorUpdateListener g;
    public final Animator.AnimatorListener h;
    public final InterfaceC699930RQu i;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        Animator.AnimatorListener animatorListener = this.h;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f = false;
        this.i.d("record cound down onAnimationCancel() called");
        this.a.T();
        InterfaceC2311411FSu interfaceC2311411FSu = this.b;
        if (interfaceC2311411FSu != null) {
            interfaceC2311411FSu.release();
        }
        Animator.AnimatorListener animatorListener = this.h;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Animator.AnimatorListener animatorListener = this.h;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animator);
        }
        InterfaceC2311411FSu interfaceC2311411FSu = this.b;
        if (interfaceC2311411FSu != null) {
            interfaceC2311411FSu.LIZ(this.e);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.i.d("record cound down onAnimationEnd() called");
        this.f = false;
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView != null && this.c != null) {
            lottieAnimationView.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c, this.d);
        }
        this.a.LLLLIL();
        InterfaceC2311411FSu interfaceC2311411FSu = this.b;
        if (interfaceC2311411FSu != null) {
            interfaceC2311411FSu.release();
        }
        Animator.AnimatorListener animatorListener = this.h;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animator);
        }
    }

    public C2311301FSj(FrameLayout frameLayout, C2311331FSm c2311331FSm, C2349381Gr7 c2349381Gr7) {
        C0RQ1 c0rq1 = C0RQ1.LIZ;
        this.c = frameLayout;
        this.a = c2311331FSm;
        this.b = c2349381Gr7;
        this.g = null;
        this.h = null;
        this.i = c0rq1;
    }
}
