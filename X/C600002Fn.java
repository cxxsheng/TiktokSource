package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C600002Fn {
    public static List LIZ(JSONArray json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ArrayList arrayList = new ArrayList();
        int length = json.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = json.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(Long.valueOf(json.optLong(i)));
            } else if (objOpt instanceof Double) {
                arrayList.add(Double.valueOf(json.optDouble(i)));
            } else if (objOpt instanceof Integer) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(json, i)));
            } else if (objOpt instanceof String) {
                arrayList.add(json.optString(i));
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                arrayList.add(LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                arrayList.add(LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                arrayList.add(Boolean.valueOf(json.optBoolean(i)));
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = json.opt(next);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Long.valueOf(json.optLong(next)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Double.valueOf(json.optDouble(next)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Integer.valueOf(json.optInt(next)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, json.optString(next));
            } else if (objOpt instanceof JSONObject) {
                Intrinsics.checkNotNull(next);
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(next);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                linkedHashMap.put(next, LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkNotNull(next);
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(next);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                linkedHashMap.put(next, LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Boolean.valueOf(json.optBoolean(next)));
            } else {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, null);
            }
        }
        return linkedHashMap;
    }

    public static JSONArray LIZJ(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Float) {
                jSONArray.put(((Number) obj).floatValue());
            } else if (obj instanceof Long) {
                jSONArray.put(((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                jSONArray.put(obj);
            } else if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Map) {
                try {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                    jSONArray.put(LIZLLL((Map) obj));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "litjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "litjson", "org/json/JSONException", ProfileManager.VERSION);
                }
            } else if (obj instanceof List) {
                try {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                    jSONArray.put(LIZJ((List) obj));
                } catch (ClassCastException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "litjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "litjson", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZLLL(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            return jSONObject;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Long) {
                jSONObject.put(str, ((Number) value).longValue());
            } else if (value instanceof Float) {
                jSONObject.put(str, ((Number) value).floatValue());
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Map) {
                try {
                    jSONObject.put(str, LIZLLL((Map) value));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "matjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "matjson", "org/json/JSONException", ProfileManager.VERSION);
                }
            } else if (value instanceof List) {
                try {
                    jSONObject.put(str, LIZJ((List) value));
                } catch (ClassCastException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "matjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.uti.JsonUtils", "matjson", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        return jSONObject;
    }
}
