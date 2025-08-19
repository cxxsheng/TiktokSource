package X;

import Y.AUListenerS189S0100000_1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834310WhO {
    public AnimatorSet LIZ;

    public static ValueAnimator LIZ(long j, View view) {
        TypeEvaluator<Float> typeEvaluator = new TypeEvaluator<Float>() { // from class: X.0WBS
            @Override // android.animation.TypeEvaluator
            public final Float evaluate(float f, Float f2, Float f3) {
                if (f <= 0.15f && 0.0f <= f) {
                    return Float.valueOf(f / 0.15f);
                }
                if (f <= 1.0f && 0.85f <= f) {
                    return Float.valueOf((1 - f) / 0.15f);
                }
                return Float.valueOf(1.0f);
            }
        };
        Float fValueOf = Float.valueOf(0.0f);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(typeEvaluator, fValueOf, fValueOf);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfObject, "ofObject(...)");
        valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1(view, 221));
        valueAnimatorOfObject.setDuration(j);
        valueAnimatorOfObject.setRepeatCount(-1);
        valueAnimatorOfObject.setRepeatMode(1);
        return valueAnimatorOfObject;
    }

    public static ObjectAnimator LIZIZ(View view, long j, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        return objectAnimatorOfFloat;
    }
}
