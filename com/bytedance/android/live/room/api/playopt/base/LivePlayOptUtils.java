package com.bytedance.android.live.room.api.playopt.base;

import X.C1610980run;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LivePlayOptUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(30));

    public static C1610980run LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1610980run) value;
    }

    public static long LIZIZ() {
        return LIZ().LIZIZ() * 1000;
    }
}
