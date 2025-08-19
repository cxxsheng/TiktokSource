package X;

import android.animation.TypeEvaluator;

/* renamed from: X.0PqP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661540PqP implements TypeEvaluator<Float> {
    @Override // android.animation.TypeEvaluator
    public final Float evaluate(float f, Float f2, Float f3) {
        float fFloatValue = f2.floatValue();
        return Float.valueOf(fFloatValue + ((f3.floatValue() - fFloatValue) * f));
    }
}
