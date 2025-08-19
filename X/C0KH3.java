package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Map;

/* renamed from: X.0KH3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KH3 {
    public static boolean LIZ;
    public static String LIZIZ;
    public static int LIZJ;
    public static JsonObject LIZLLL;

    public static JsonObject LIZ(Map map) {
        String strValueOf;
        if (map != null && !map.isEmpty()) {
            JsonObject jsonObject = new JsonObject();
            try {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        strValueOf = (String) value;
                    } else {
                        strValueOf = String.valueOf(value);
                    }
                    jsonObject.addProperty(str, strValueOf);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.co.ev.BusinessEventManager", "matj", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.e("BusinessEventManager", "mapToJson e:" + th);
            }
            return jsonObject;
        }
        return null;
    }
}
