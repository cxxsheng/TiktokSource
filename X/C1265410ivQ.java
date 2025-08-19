package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265410ivQ {
    public static boolean LJI(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            return false;
        }
        return true;
    }

    public static boolean LJII(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            return false;
        }
        return true;
    }

    public static void LIZ(JSONObject jSONObject, Object... objArr) throws JSONException {
        if (jSONObject != null && objArr.length % 2 == 0 && objArr.length != 0) {
            for (int i = 0; i < objArr.length; i += 2) {
                LJIIIZ(jSONObject, String.valueOf(objArr[i]), objArr[i + 1]);
            }
        }
    }

    public static JSONObject LJ(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                try {
                    jSONObject.put(str, jSONObjectOptJSONObject);
                    return jSONObjectOptJSONObject;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.cr.uti.jso11", "g", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            return jSONObjectOptJSONObject;
        }
        return jSONObject;
    }

    public static JSONObject LJFF(JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            return null;
        }
        for (int i = 0; i < strArr.length - 1; i++) {
            jSONObject = jSONObject.optJSONObject(strArr[i]);
            if (jSONObject == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("err get json: not found node:");
                sb.append(strArr[i]);
                StringBuilderCache.release(sb);
                return null;
            }
        }
        return jSONObject;
    }

    public static void LJIIIIZZ(Map map, JSONObject jSONObject) {
        if (jSONObject != null && map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.uti.jso11", "jsonPutAll", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LJIIJ(Map map, JSONObject jSONObject) {
        if (jSONObject != null && map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.uti.jso11", "pu", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZLLL(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null && jSONObject2.length() > 0) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null) {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } else if (objOpt instanceof JSONObject) {
                        LIZLLL(JSONObjectProtectorUtils.getJSONObject(jSONObject, next), JSONObjectProtectorUtils.getJSONObject(jSONObject2, next));
                    } else if (objOpt instanceof JSONArray) {
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            JSONArray jSONArray = (JSONArray) objOpt;
                            if (jSONArray.length() == 1 && (jSONArray.opt(0) instanceof JSONObject) && (jSONArrayOptJSONArray.opt(0) instanceof JSONObject)) {
                                LIZLLL(JSONArrayProtectorUtils.getJSONObject(jSONArray, 0), JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0));
                            } else {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    jSONArray.put(jSONArrayOptJSONArray.get(i));
                                }
                            }
                        }
                    } else {
                        jSONObject.put(next, jSONObject2.opt(next));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.uti.jso11", "combineJson", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (obj != null) {
            try {
                jSONObject.put(str, String.valueOf(obj));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.uti.jso11", "ap", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str2 != null) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.uti.jso11", "ap", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static JSONObject LJIIIZ(JSONObject jSONObject, String str, Object obj) throws JSONException {
        if (jSONObject != null && obj != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, obj);
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.uti.jso11", "pu", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }
}
