package com.bytedance.android.anniex.lite.utils;

import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.base.service.AnnieXSettingsService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(52));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(53));

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ(String str) {
        JSONObject jSONObjectLIZ;
        AnnieXServiceCenter.LIZ.getClass();
        AnnieXSettingsService annieXSettingsService = (AnnieXSettingsService) AnnieXServiceCenter.LIZLLL(AnnieXSettingsService.class, "default_bid");
        if (annieXSettingsService != null) {
            jSONObjectLIZ = annieXSettingsService.LIZ();
        } else {
            jSONObjectLIZ = null;
        }
        if (jSONObjectLIZ == null) {
            return false;
        }
        return jSONObjectLIZ.optBoolean(str, false);
    }
}
