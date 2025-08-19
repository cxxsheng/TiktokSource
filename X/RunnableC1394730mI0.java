package X;

import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0mI0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class RunnableC1394730mI0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AdjustPercentBar a;

    @Override // java.lang.Runnable
    public final void run() {
        AdjustPercentBar adjustPercentBar = this.a;
        if (!adjustPercentBar.T) {
            return;
        }
        ValueAnimator valueAnimator = adjustPercentBar.S;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.a.S.cancel();
        }
        AdjustPercentBar adjustPercentBar2 = this.a;
        adjustPercentBar2.u.setShadowLayer(0.0f, 0.0f, 0.0f, adjustPercentBar2.h);
        this.a.S = ValueAnimator.ofFloat(1.0f);
        this.a.S.addUpdateListener(new AUListenerS213S0100000_29(this, 5));
        TimonTransmit.android_animation_Animator_addListener(this.a.S, new AnimatorListenerAdapter() { // from class: X.07lD
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        this.a.S.setDuration(300L);
        this.a.S.start();
        this.a.T = false;
    }

    public RunnableC1394730mI0(AdjustPercentBar adjustPercentBar) {
        this.a = adjustPercentBar;
    }
}
