package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C918803bj {
    public static void LIZ(final View view) {
        Animator animator;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 4) {
            view.setAlpha(1.0f);
            return;
        }
        if (view.getTag(R.id.aks) != null) {
            return;
        }
        Object tag = view.getTag(R.id.akx);
        final Function0 function0 = null;
        if ((tag instanceof Animator) && (animator = (Animator) tag) != null) {
            animator.end();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        view.setTag(R.id.aks, valueAnimatorOfFloat);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 392));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03bk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                view.setTag(R.id.aks, null);
                view.setVisibility(4);
                view.setAlpha(1.0f);
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        valueAnimatorOfFloat.setDuration(80L);
        valueAnimatorOfFloat.start();
    }
}
