package X;

import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* renamed from: X.0gIS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1164370gIS {
    public ValueAnimator LIZ;
    public ValueAnimator LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final void LIZ() {
        ValueAnimator valueAnimator = this.LIZIZ;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.LIZIZ.end();
        }
        ValueAnimator valueAnimator2 = this.LIZ;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.LIZ.end();
        }
    }

    public final void LIZIZ() {
        long j;
        LIZ();
        if (this.LIZLLL == 0) {
            return;
        }
        if (this.LIZIZ == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.LIZIZ = valueAnimator;
            valueAnimator.setFloatValues(0.0f, 1.0f);
            ValueAnimator valueAnimator2 = this.LIZIZ;
            int i = this.LIZJ;
            if (i == 0) {
                j = 200;
            } else {
                j = i;
            }
            valueAnimator2.setDuration(j);
            this.LIZIZ.setInterpolator(new InterpolatorC291820BPd(0.32f, 0.94f, 0.6f, 1.0f));
            final C1164360gIR c1164360gIR = (C1164360gIR) this;
            this.LIZIZ.addUpdateListener(new AUListenerS211S0100000_26(c1164360gIR, 13));
            TimonTransmit.android_animation_Animator_addListener(this.LIZIZ, new AnimatorListenerAdapter() { // from class: X.0gIV
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    C1164360gIR c1164360gIR2 = (C1164360gIR) c1164360gIR;
                    c1164360gIR2.LIZJ = BalanceExecutionNormalLow.ID;
                    c1164360gIR2.LJFF = UnitUtils.dp2px(0.0d);
                    c1164360gIR.LIZLLL = 0;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    C1164360gIR c1164360gIR2 = (C1164360gIR) c1164360gIR;
                    c1164360gIR2.LJ.setVisibility(0);
                    c1164360gIR2.LJ.setTranslationY(c1164360gIR2.LJFF);
                    c1164360gIR2.LJ.setAlpha(0.0f);
                }
            });
        }
        this.LIZIZ.start();
    }
}
