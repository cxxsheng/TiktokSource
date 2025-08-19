package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import androidx.core.util.Consumer;
import com.bytedance.ies.dmt.ui.interpolator.EaseOutInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1356400lIB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1355750lH8 animParam, final Consumer consumer, final Consumer consumer2, Function1 function1) {
        float f;
        TimeInterpolator easeOutInterpolator;
        Intrinsics.checkNotNullParameter(animParam, "animParam");
        View view = animParam.LIZIZ;
        float[] fArr = new float[2];
        boolean z = animParam.LIZ;
        float f2 = 0.0f;
        if (z) {
            f = animParam.LIZJ;
        } else {
            f = 0.0f;
        }
        fArr[0] = f;
        if (!z) {
            f2 = animParam.LIZJ;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", fArr);
        objectAnimatorOfFloat.setDuration(animParam.LIZLLL);
        if (function1 != null) {
            objectAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(function1, 344));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        if (animParam.LIZ) {
            easeOutInterpolator = new C1140190ffS();
        } else {
            easeOutInterpolator = new EaseOutInterpolator();
        }
        animatorSet.setInterpolator(easeOutInterpolator);
        animatorSet.playTogether(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0YWz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Consumer<Unit> consumer3 = consumer2;
                if (consumer3 != null) {
                    consumer3.accept(null);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Consumer<Unit> consumer3 = consumer;
                if (consumer3 != null) {
                    consumer3.accept(null);
                }
            }
        });
        animatorSet.start();
    }
}
