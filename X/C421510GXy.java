package X;

import android.animation.Animator;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0GXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421510GXy {
    public static final Task<Boolean> LIZ(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "<this>");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        TimonTransmit.android_animation_Animator_addListener(animator, new Animator.AnimatorListener() { // from class: X.0GXz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                taskCompletionSource.trySetResult(Boolean.FALSE);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                taskCompletionSource.trySetResult(Boolean.TRUE);
            }
        });
        animator.start();
        Task<Boolean> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }
}
