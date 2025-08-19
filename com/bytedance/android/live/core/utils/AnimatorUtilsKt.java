package com.bytedance.android.live.core.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class AnimatorUtilsKt {
    public static final <T extends Animator> T doOnComplete(T t2, final Function1<? super Animator, Unit> callback) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonTransmit.android_animation_Animator_addListener(t2, new BaseAnimatorListener() { // from class: X.0Ps9
            public DelegateAnimatorListener _d_p;
            public boolean a;

            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a = true;
            }

            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a) {
                    callback.invoke(animation);
                }
            }

            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a = false;
            }
        });
        return t2;
    }

    public static final <T extends Animator> T doOnEnd(T t2, final Function1<? super Animator, Unit> callback) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonTransmit.android_animation_Animator_addListener(t2, new BaseAnimatorListener() { // from class: X.0PsA
            public DelegateAnimatorListener _d_p;

            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                callback.invoke(animation);
            }
        });
        return t2;
    }

    public static final <T extends Animator> T doOnStart(T t2, final Function1<? super Animator, Unit> callback) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonTransmit.android_animation_Animator_addListener(t2, new BaseAnimatorListener() { // from class: X.0PsB
            public DelegateAnimatorListener _d_p;

            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                callback.invoke(animation);
            }
        });
        return t2;
    }

    public static final AnimatorSet scaleAnimatorOf(View target, float... values) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(values, "values");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(target, "scaleX", Arrays.copyOf(values, values.length)), ObjectAnimator.ofFloat(target, "scaleY", Arrays.copyOf(values, values.length)));
        return animatorSet;
    }
}
