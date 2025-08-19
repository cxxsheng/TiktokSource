package X;

import Y.AUListenerS33S0101000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1FTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class RunnableC2311611FTo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ITransition a;
    public final /* synthetic */ C2311601FTn b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZ.LIZIZ();
        this.b.LIZIZ();
        this.a.LIZIZ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.addUpdateListener(new AUListenerS33S0101000_50(this, this.b.LIZIZ.getMeasuredHeight(), 0));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTp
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

    public RunnableC2311611FTo(C2311601FTn c2311601FTn, C696830REw c696830REw) {
        this.b = c2311601FTn;
        this.a = c696830REw;
    }
}
