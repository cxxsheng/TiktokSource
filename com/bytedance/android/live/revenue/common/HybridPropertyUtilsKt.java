package com.bytedance.android.live.revenue.common;

import X.C1621630sBy;
import X.C19780612Kr;
import X.C362640E3n;
import Y.AObjectS275S0000000_6;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class HybridPropertyUtilsKt {
    public static final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), "js_kv_methods_20191113", 0);
    public static final C362640E3n<Map<String, String>> LIZIZ = new C362640E3n<>(new AObjectS275S0000000_6(0), HybridPropertyUtilsKt$STRING_MAP_ADAPTER$2.INSTANCE);
    public static final C362640E3n<Boolean> LIZJ = new C362640E3n<>(new AObjectS275S0000000_6(1), HybridPropertyUtilsKt$BOOLEAN_ADAPTER$2.INSTANCE);
    public static final C362640E3n<String> LIZLLL;

    static {
        new C362640E3n(new AObjectS275S0000000_6(2), HybridPropertyUtilsKt$INT_ADAPTER$2.INSTANCE);
        new C362640E3n(new AObjectS275S0000000_6(3), HybridPropertyUtilsKt$LONG_ADAPTER$2.INSTANCE);
        new C362640E3n(new AObjectS275S0000000_6(4), HybridPropertyUtilsKt$FLOAT_ADAPTER$2.INSTANCE);
        LIZLLL = new C362640E3n<>(new AObjectS275S0000000_6(5), HybridPropertyUtilsKt$STRING_ADAPTER$2.INSTANCE);
    }

    public static final C19780612Kr LIZ(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return new C19780612Kr(key, defaultValue, LIZLLL);
    }

    public static final C19780612Kr LIZIZ(String key, Map defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return new C19780612Kr(key, defaultValue, LIZIZ);
    }

    public static final void LIZJ(Object obj, String str) {
        LIZ.edit().putString(str, obj.toString()).apply();
    }
}
