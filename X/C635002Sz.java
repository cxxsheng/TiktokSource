package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.02Sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C635002Sz {
    public static Map<String, Integer> LIZ(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, next)));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.JsonUtils", "jtma", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("JsonUtils", "[jsonToMap]error ", th);
        }
        return map;
    }

    public static JSONObject LIZIZ(Map<String, Integer> map) {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.JsonUtils", "matj", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("JsonUtils", "[mapToJson]error ", th);
        }
        return jSONObject;
    }
}
