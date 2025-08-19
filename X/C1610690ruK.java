package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ruK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610690ruK {
    public final C1610670ruI LIZ;

    public final void LIZ() {
        AnimatorSet animatorSet;
        final C1610670ruI c1610670ruI = this.LIZ;
        c1610670ruI.LIZIZ.cancel();
        c1610670ruI.LIZIZ.removeAllListeners();
        if (c1610670ruI.LIZLLL != null || c1610670ruI.LJ != null) {
            TimonTransmit.android_animation_Animator_addListener(c1610670ruI.LIZIZ, new AnimatorListenerAdapter() { // from class: X.0ruL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c1610670ruI.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c1610670ruI.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c1610670ruI.LIZLLL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        Animator animator = c1610670ruI.LIZIZ;
        if ((animator instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator) != null) {
            animatorSet.playSequentially(c1610670ruI.LIZJ);
        }
        c1610670ruI.LIZIZ.start();
    }

    public C1610690ruK(C1610670ruI animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.LIZ = animator;
    }
}
