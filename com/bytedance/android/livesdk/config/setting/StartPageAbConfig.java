package com.bytedance.android.livesdk.config.setting;

import X.C458601jh;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StartPageAbConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(388));

    public static boolean LIZ() {
        HashMap<String, Object> value = C458601jh.LIZ.getValue();
        if (value != null) {
            return Intrinsics.areEqual(value.get("tab_config_ab"), Double.valueOf(1.0d));
        }
        return false;
    }

    public static boolean LIZIZ() {
        HashMap<String, Object> value = C458601jh.LIZ.getValue();
        if (value != null) {
            return Intrinsics.areEqual(value.get("tab_config_ab"), Double.valueOf(2.0d));
        }
        return false;
    }

    public static boolean LIZJ() {
        HashMap<String, Object> value = C458601jh.LIZ.getValue();
        if (value != null) {
            return Intrinsics.areEqual(value.get("tab_config_ab"), Double.valueOf(3.0d));
        }
        return false;
    }

    public static boolean LIZLLL() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }
}
