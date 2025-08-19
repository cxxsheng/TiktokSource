package X;

import Y.AUListenerS28S0101000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0mCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391310mCU implements ITransition {
    public final View LIZ;
    public final InterfaceC696820REv LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZJ() {
        this.LIZIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZ() {
        this.LIZIZ.LIZ();
        this.LIZ.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZIZ() {
        this.LIZIZ.LIZIZ();
        this.LIZ.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void onShowEnd() {
        this.LIZIZ.onShowEnd();
        this.LIZ.setTranslationY(0.0f);
    }

    public final void LJFF() {
        int height = this.LIZ.getHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.LIZLLL);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC1392700mEj());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS28S0101000_29(height, this, 8));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0mCV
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
                this.a.LIZ();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ();
            }
        });
        valueAnimatorOfFloat.start();
    }

    public C1391310mCU(View targetView, InterfaceC696820REv listener) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = targetView;
        this.LIZIZ = listener;
        this.LIZJ = 490L;
        this.LIZLLL = 500L;
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZIZ.LJ(f, i, i2);
        this.LIZ.setTranslationY((i2 - i) * f);
    }

    @Override // com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        this.LIZIZ.LIZLLL(f, i, i2);
        float f2 = i2 + ((i - i2) * f);
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        this.LIZ.setTranslationY(f2);
    }
}
