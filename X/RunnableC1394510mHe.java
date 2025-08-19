package X;

import Y.AUListenerS28S0101000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0mHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class RunnableC1394510mHe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ITransition a;
    public final /* synthetic */ C1394500mHd b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZ.LIZIZ();
        this.b.LIZIZ();
        this.a.LIZIZ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(490L);
        duration.setInterpolator(new InterpolatorC1392700mEj());
        duration.addUpdateListener(new AUListenerS28S0101000_29(this.b.LIZJ.getMeasuredHeight(), this, 1));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0mHf
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.b.LIZ.onShowEnd();
                this.a.b.onShowEnd();
                this.a.a.onShowEnd();
            }
        });
        duration.start();
    }

    public RunnableC1394510mHe(C1394500mHd c1394500mHd, C696830REw c696830REw) {
        this.b = c1394500mHd;
        this.a = c696830REw;
    }
}
