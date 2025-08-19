package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C958403i7 {
    public WeakReference<ValueAnimator> LIZ;

    public final void LIZ(final View view, final View view2, final Function0<Unit> function0) {
        ValueAnimator valueAnimator;
        WeakReference<ValueAnimator> weakReference = this.LIZ;
        if (weakReference != null && (valueAnimator = weakReference.get()) != null && valueAnimator.isRunning()) {
            return;
        }
        if (view2 != null && view2.getVisibility() == 0) {
            return;
        }
        if (view2 != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(8));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view2, 110));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03YF
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view2.setAlpha(1.0f);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view3 = view;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    view2.setVisibility(0);
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
            this.LIZ = new WeakReference<>(valueAnimatorOfFloat);
            valueAnimatorOfFloat.start();
            return;
        }
        if (view != null) {
            view.setVisibility(8);
        }
        function0.invoke();
    }
}
