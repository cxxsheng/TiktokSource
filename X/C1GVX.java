package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GVX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVX {
    public static JSONObject LJIIIZ(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return new JSONObject();
            }
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.JsonUtils", "safeToJsonOb", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
            return new JSONObject();
        }
    }

    public static JSONObject LIZJ(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject.optJSONObject(str);
    }

    public static Object LIZLLL(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return new Object();
        }
        return jSONObject.opt(str);
    }

    public static String LJ(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return "";
        }
        return jSONObject.optString(str, "");
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    LJII(jSONObject, next, LIZLLL(jSONObject2, next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.JsonUtils", "deecop", "java/lang/Exception", ProfileManager.VERSION);
                C2337581GVl.LIZ();
            }
        }
    }

    public static boolean LIZIZ(JSONObject jSONObject, String str, Boolean bool) {
        if (jSONObject == null) {
            return bool.booleanValue();
        }
        return jSONObject.optBoolean(str, bool.booleanValue());
    }

    public static void LJFF(JSONObject jSONObject, String str, int i) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.JsonUtils", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public static void LJI(JSONObject jSONObject, String str, long j) throws JSONException {
        try {
            jSONObject.put(str, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.JsonUtils", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public static void LJII(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.JsonUtils", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public static void LJIIIIZZ(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.JsonUtils", "safpu", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }
}
