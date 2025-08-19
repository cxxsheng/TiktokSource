package X;

import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feature.api.SmartFullEventService;
import org.json.JSONObject;

/* renamed from: X.12u2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19944712u2 {
    public static boolean LIZ;

    public static void onAppLogEvent(String str, JSONObject jSONObject) {
        if (LIZ && str != null && jSONObject != null) {
            MLDataCenterService.instance().onAppLogEvent(str, jSONObject, null);
        }
    }

    public static void onAppLogEvent(String str, JSONObject jSONObject, String str2) {
        if (LIZ) {
            if (str != null && jSONObject != null) {
                MLDataCenterService.instance().onAppLogEvent(str, jSONObject, str2);
            } else {
                return;
            }
        } else if (str == null || jSONObject == null) {
            return;
        }
        SmartFullEventService.instance().onAppLogEvent(str, jSONObject);
    }
}
