package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@ABKey("cast_pre_search_device")
/* renamed from: X.01Yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C395601Yx {
    public static JSONObject LIZ;

    public static boolean LIZ() {
        LIZIZ();
        JSONObject jSONObject = LIZ;
        if (jSONObject == null || jSONObject.optInt("enable", 0) != 1) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        String stringValue;
        try {
            if (LIZ == null && (stringValue = ABManager.getInstance().getStringValue(true, "cast_pre_search_device", 31744, "{\"enable\": 0}")) != null && !StringsKt__StringsKt.isBlank(stringValue)) {
                LIZ = new JSONObject(stringValue);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.ex.cas20", "inexp5j", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
