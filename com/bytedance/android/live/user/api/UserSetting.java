package com.bytedance.android.live.user.api;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class UserSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(50));

    @JvmStatic
    public static final boolean LIZ() {
        Intrinsics.checkNotNullExpressionValue(LIZ.getValue(), "getValue(...)");
        return !((Boolean) r1).booleanValue();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }
}
