package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ZF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03ZF {
    public static void LIZ(final View view, final boolean z, long j, final boolean z2, Float f, final Function0 function0, int i) {
        float fFloatValue;
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            j = 400;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            f = null;
        }
        if ((i & 16) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z2 && !z) {
            view.setVisibility(0);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (f != null) {
            fFloatValue = f.floatValue();
        } else if (z) {
            fFloatValue = 0.0f;
        } else {
            fFloatValue = 1.0f;
        }
        viewPropertyAnimatorAnimate.alpha(fFloatValue).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: X.03ZE
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int i2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                if (z2) {
                    View view2 = view;
                    if (z) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    view2.setVisibility(i2);
                }
            }
        }).start();
    }
}
