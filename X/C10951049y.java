package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.049y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10951049y {
    public static final void LIZ(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        if (animator.isRunning()) {
            animator.cancel();
            animator.removeAllListeners();
        }
    }

    public static final void LIZIZ(Animator animator, final Function1 action) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.03YO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                action.invoke(animation);
            }
        });
    }
}
