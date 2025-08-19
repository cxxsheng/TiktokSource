package com.bytedance.android.ec.core.utils;

import X.C1356190lHq;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class AnimatorUtilsKt {
    public static final <T extends Animator> T doOnEnd(T t2, final Function1<? super Animator, Unit> callback) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonTransmit.android_animation_Animator_addListener(t2, new C1356190lHq() { // from class: X.0lHr
            public DelegateAnimatorListener _d_p;

            @Override // X.C1356190lHq, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                callback.invoke(animation);
            }
        });
        return t2;
    }

    public static final AnimatorSet LIZ(View target, float... values) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(values, "values");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(target, "scaleX", Arrays.copyOf(values, values.length)), ObjectAnimator.ofFloat(target, "scaleY", Arrays.copyOf(values, values.length)));
        return animatorSet;
    }

    public static final <T extends ViewPropertyAnimator> T doOnEnd(T t2, final Function1<? super Animator, Unit> callback) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        t2.setListener(new AnimatorListenerAdapter() { // from class: X.03YM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                callback.invoke(animation);
            }
        });
        return t2;
    }
}
