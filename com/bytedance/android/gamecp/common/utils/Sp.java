package com.bytedance.android.gamecp.common.utils;

import android.content.SharedPreferences;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class Sp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(155));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(154));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(153));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(152));

    public static Keva LIZ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static SharedPreferences LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }
}
