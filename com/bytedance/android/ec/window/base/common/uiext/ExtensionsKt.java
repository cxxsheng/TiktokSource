package com.bytedance.android.ec.window.base.common.uiext;

import android.util.DisplayMetrics;
import android.util.TypedValue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExtensionsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(124));

    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) Math.rint(TypedValue.applyDimension(1, number.floatValue(), (DisplayMetrics) LIZ.getValue()));
    }

    public static final float LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return TypedValue.applyDimension(1, number.floatValue(), (DisplayMetrics) LIZ.getValue());
    }
}
