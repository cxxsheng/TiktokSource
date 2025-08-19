package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C637502Ty {
    public static final JsonParser LIZ = new JsonParser();

    public static String LJ(Map<String, String> map) {
        if (map != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                LIZ(map, jSONObject);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.JsonUtil", "matjstr", "java/lang/Exception", ProfileManager.VERSION);
                return "{}";
            }
        }
        return "{}";
    }

    public static Map<String, String> LIZJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    public static JsonObject LJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return LIZ.parse(str).getAsJsonObject();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.JsonUtil", "parseObject", "java/lang/Throwable", ProfileManager.VERSION);
            throw new JsonParseException(th);
        }
    }

    public static String LJIIIIZZ(Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            return GsonHelper.get().toJson(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.JsonUtil", "tjsonstr", "java/lang/Throwable", ProfileManager.VERSION);
            throw new JsonParseException(th);
        }
    }

    public static List<Object> LIZIZ(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                Object obj = jSONArray.get(i);
                if (obj != null) {
                    if (obj instanceof JSONObject) {
                        arrayList.add(LIZJ((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        arrayList.add(LIZIZ((JSONArray) obj));
                    } else {
                        arrayList.add(obj);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.JsonUtil", "jsonArrayToList", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    public static Map<String, Object> LIZLLL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj != null && next != null) {
                    if (obj instanceof JSONObject) {
                        map.put(next, LIZLLL((JSONObject) obj));
                    } else if (obj instanceof JSONArray) {
                        map.put(next, LIZIZ((JSONArray) obj));
                    } else {
                        map.put(next, obj);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.JsonUtil", "jtma", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return map;
    }

    public static <T> T LJFF(String str, Type type) {
        if (str == null) {
            return null;
        }
        try {
            return (T) GsonHelper.get().fromJson(str, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.JsonUtil", "pa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LIZ(Map map, JSONObject jSONObject) throws JSONException {
        for (Map.Entry entry : map.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
    }

    public static Object LJII(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return GsonHelper.get().fromJson(str, cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.JsonUtil", "safeParseObject", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
