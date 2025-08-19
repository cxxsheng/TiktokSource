package X;

import Y.AUListenerS33S0101000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1FIM, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FIM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ITransition a;
    public final /* synthetic */ int b;
    public final /* synthetic */ C1FIL c;

    @Override // java.lang.Runnable
    public final void run() {
        this.c.LIZ.LIZIZ();
        this.c.LIZIZ();
        this.a.LIZIZ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(new EaseOutInterpolator());
        int measuredHeight = this.b;
        if (measuredHeight == -1) {
            measuredHeight = this.c.LIZJ.getMeasuredHeight();
        }
        duration.addUpdateListener(new AUListenerS33S0101000_50(this, measuredHeight, 1));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FIN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.c.LIZ.onShowEnd();
                this.a.c.getClass();
                this.a.a.onShowEnd();
            }
        });
        duration.start();
    }

    public C1FIM(int i, C1FIL c1fil, C696830REw c696830REw) {
        this.c = c1fil;
        this.a = c696830REw;
        this.b = i;
    }
}
