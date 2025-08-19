package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196121AqV {
    public final C2197501Asj LIZ;

    public final void LIZ() {
        final C2197501Asj c2197501Asj = this.LIZ;
        c2197501Asj.LIZIZ.cancel();
        c2197501Asj.LIZIZ.removeAllListeners();
        if (c2197501Asj.LIZLLL != null || c2197501Asj.LJ != null) {
            TimonTransmit.android_animation_Animator_addListener(c2197501Asj.LIZIZ, new AnimatorListenerAdapter() { // from class: X.1AqW
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c2197501Asj.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = c2197501Asj.LIZLLL;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
        c2197501Asj.LIZIZ.playSequentially(c2197501Asj.LIZJ);
        c2197501Asj.LIZIZ.start();
    }

    public C2196121AqV(C2197501Asj animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.LIZ = animator;
    }
}
