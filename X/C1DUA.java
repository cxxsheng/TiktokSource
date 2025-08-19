package X;

import Y.AUListenerS27S0201000_48;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.music.ui.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.1DUA, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DUA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ITransition a;
    public final /* synthetic */ C1DU9 b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZ.LIZIZ();
        this.b.LIZIZ();
        this.a.LIZIZ();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(490L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC1392700mEj());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS27S0201000_48(this, this.b.LIZJ.getMeasuredHeight(), this.a, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1DUD
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.b.LIZ.onShowEnd();
                this.a.b.getClass();
                this.a.a.onShowEnd();
            }
        });
        valueAnimatorOfFloat.start();
    }

    public C1DUA(C1DU9 c1du9, C1DU5 c1du5) {
        this.b = c1du9;
        this.a = c1du5;
    }
}
