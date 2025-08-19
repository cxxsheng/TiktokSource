package X;

import Y.AUListenerS3S0100001_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.08QV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08QV implements Runnable {
    public CallbackRunnable _d_p;

    public C08QV() {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        float fLIZJ = FunctoolsKt.LIZJ(34.0f);
        valueAnimatorOfFloat.setDuration(250L);
        final C1349740l7R c1349740l7R = null;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS3S0100001_4(fLIZJ, null, 4));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08QW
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
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c1349740l7R.setModuleVisibility(8);
            }
        });
        valueAnimatorOfFloat.start();
    }
}
