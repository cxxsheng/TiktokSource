package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartTabLandingConfig;

@ABKey("smart_tab_landing_ml")
/* renamed from: X.130b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199818130b {
    public static SmartTabLandingConfig LIZ;
    public static boolean LIZIZ;

    public static Integer LIZ(String str) {
        JsonObject tabConfig;
        SmartTabLandingConfig smartTabLandingConfig = LIZ;
        if (smartTabLandingConfig != null && (tabConfig = smartTabLandingConfig.getTabConfig()) != null) {
            if (str == null) {
                str = "default";
            }
            JsonPrimitive asJsonPrimitive = tabConfig.getAsJsonPrimitive(str);
            if (asJsonPrimitive != null) {
                return Integer.valueOf(asJsonPrimitive.getAsInt());
            }
            return null;
        }
        return null;
    }
}
