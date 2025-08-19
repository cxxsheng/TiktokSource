package X;

import android.animation.ArgbEvaluator;
import android.animation.TypeEvaluator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185720gqt implements TypeEvaluator<Integer> {
    public final ArgbEvaluator LIZ = new ArgbEvaluator();

    @Override // android.animation.TypeEvaluator
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final Integer evaluate(float f, Integer num, Integer num2) {
        Object objEvaluate = this.LIZ.evaluate(f, num, num2);
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return (Integer) objEvaluate;
    }
}
