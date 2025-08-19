package X;

import Y.AUListenerS28S0101000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0mCF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1391160mCF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1391310mCU a;

    public RunnableC1391160mCF(C1391310mCU c1391310mCU) {
        this.a = c1391310mCU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height = this.a.LIZ.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final C1391310mCU c1391310mCU = this.a;
        valueAnimatorOfFloat.setDuration(c1391310mCU.LIZJ);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC1392700mEj());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS28S0101000_29(height, c1391310mCU, 9));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0mCT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c1391310mCU.onShowEnd();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c1391310mCU.LIZIZ();
            }
        });
        valueAnimatorOfFloat.start();
    }
}
