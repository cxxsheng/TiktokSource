package com.bytedance.android.annie.scheme.helper;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LiveSchemaUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(23));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(22));

    @JvmStatic
    public static final boolean LIZ() {
        Boolean fixScheme = (Boolean) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(fixScheme, "fixScheme");
        if (fixScheme.booleanValue()) {
            Boolean enableSchemePerformance = (Boolean) LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(enableSchemePerformance, "enableSchemePerformance");
            if (enableSchemePerformance.booleanValue()) {
                return true;
            }
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_OPTIMIZE_SCHEMA_PERFORMANCE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_OPTIMIZE_SCHEMA_PERFORMANCE.value");
        if (!boolLIZ.booleanValue()) {
            return false;
        }
        return true;
    }
}
