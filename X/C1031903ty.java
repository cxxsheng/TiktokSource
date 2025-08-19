package X;

import android.animation.Animator;
import android.os.Build;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C1031903ty implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final Animator.AnimatorListener a = null;

    public void LIZ(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public C1031903ty(int i) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Animator.AnimatorListener animatorListener = this.a;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animation);
        }
        LIZ(animation);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Animator.AnimatorListener animatorListener = this.a;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animation);
        }
        LIZ(animation);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Animator.AnimatorListener animatorListener = this.a;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Animator.AnimatorListener animatorListener = this.a;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation, boolean z) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (Build.VERSION.SDK_INT >= 26) {
            Animator.AnimatorListener animatorListener = this.a;
            if (animatorListener != null) {
                animatorListener.onAnimationEnd(animation, z);
            }
        } else {
            Animator.AnimatorListener animatorListener2 = this.a;
            if (animatorListener2 != null) {
                animatorListener2.onAnimationEnd(animation);
            }
        }
        LIZ(animation);
    }
}
