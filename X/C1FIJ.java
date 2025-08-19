package X;

import Y.AUListenerS33S0101000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1FIJ, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FIJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ITransition a;
    public final /* synthetic */ C1FIH b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZ.LIZIZ();
        this.b.LIZIZ();
        this.a.LIZIZ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(490L);
        duration.setInterpolator(new InterpolatorC1392700mEj());
        duration.addUpdateListener(new AUListenerS33S0101000_50(this, this.b.LIZJ.getMeasuredHeight(), 2));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FIK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.b.LIZ.onShowEnd();
                this.a.b.getClass();
                this.a.a.onShowEnd();
            }
        });
        duration.start();
    }

    public C1FIJ(C1FIH c1fih, C696830REw c696830REw) {
        this.b = c1fih;
        this.a = c696830REw;
    }
}
