package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1ESm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285851ESm {
    public final C2285901ESr LIZ;

    public final void LIZ() {
        final C2285901ESr c2285901ESr = this.LIZ;
        c2285901ESr.LIZIZ.cancel();
        c2285901ESr.LIZIZ.removeAllListeners();
        if (c2285901ESr.LIZLLL != null || c2285901ESr.LJ != null) {
            TimonTransmit.android_animation_Animator_addListener(c2285901ESr.LIZIZ, new AnimatorListenerAdapter() { // from class: X.1ESn
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c2285901ESr.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c2285901ESr.LIZLLL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        c2285901ESr.LIZIZ.playSequentially(c2285901ESr.LIZJ);
        c2285901ESr.LIZIZ.start();
    }

    public C2285851ESm(C2285901ESr animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.LIZ = animator;
    }
}
