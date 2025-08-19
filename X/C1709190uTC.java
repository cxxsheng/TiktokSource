package X;

import Y.AUListenerS20S0101000_1;
import Y.AUListenerS30S0101000_34;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0uTC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709190uTC {
    public final View LIZ;
    public final float LIZIZ;
    public final InterpolatorC827910WTa LIZJ;

    public final void LIZIZ() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJ = ZoomUtils.LJ(context, this.LIZIZ);
        this.LIZ.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iLJ;
        }
    }

    public final void LIZJ() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final int iLJ = ZoomUtils.LJ(context, this.LIZIZ);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, iLJ);
        valueAnimatorOfFloat.setInterpolator(this.LIZJ);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS30S0101000_34(this, iLJ, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0uTD
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                this.a.LIZ.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.LIZ.setAlpha(0.0f);
                this.a.LIZ.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LIZ.setAlpha(1.0f);
                this.a.LIZ.getLayoutParams().height = iLJ;
                this.a.LIZ.setVisibility(0);
                this.a.LIZ.requestLayout();
                EventBusWrapper.post(new C1708710uSQ(false));
            }
        });
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.start();
    }

    public final void LIZ() {
        final View view = this.LIZ;
        if (view.getHeight() > 0) {
            int height = view.getHeight();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(height, 0.0f);
            valueAnimatorOfFloat.setInterpolator(this.LIZJ);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(height, view, 17));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03kY
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    view.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view.setAlpha(0.0f);
                    view.getLayoutParams().height = 0;
                    view.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
            });
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.start();
            return;
        }
        this.LIZ.setVisibility(8);
    }

    public C1709190uTC(View myView, float f) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        this.LIZ = myView;
        this.LIZIZ = f;
        this.LIZJ = new InterpolatorC827910WTa(0.32f, 0.94f, 0.6f, 1.0f);
    }
}
