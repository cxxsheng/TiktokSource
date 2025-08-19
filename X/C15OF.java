package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15OF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15OF {
    public static final void LIZ(Animator animator, final Function1 callback) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonTransmit.android_animation_Animator_addListener(animator, new C15O4() { // from class: X.15O5
            public DelegateAnimatorListener _d_p;
            public boolean a;

            @Override // X.C15O4, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a = true;
            }

            @Override // X.C15O4, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a) {
                    callback.invoke(animation);
                }
            }

            @Override // X.C15O4, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a = false;
            }
        });
    }

    public static final void LIZIZ(Animator animator, final Function1 callback) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonTransmit.android_animation_Animator_addListener(animator, new C15O4() { // from class: X.15O6
            public DelegateAnimatorListener _d_p;

            @Override // X.C15O4, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                callback.invoke(animation);
            }
        });
    }

    public static final AnimatorSet LIZJ(View target, float... values) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(values, "values");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(target, "scaleX", Arrays.copyOf(values, values.length)), ObjectAnimator.ofFloat(target, "scaleY", Arrays.copyOf(values, values.length)));
        return animatorSet;
    }
}
