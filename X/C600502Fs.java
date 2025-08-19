package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.IDLXDynamic;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C600502Fs {
    public static final /* synthetic */ int LIZ = 0;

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
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(index)");
                arrayList.add(LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(index)");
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
            String key = itKeys.next();
            Object objOpt = json.opt(key);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Long.valueOf(json.optLong(key)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Double.valueOf(json.optDouble(key)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Integer.valueOf(json.optInt(key)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, json.optString(key));
            } else if (objOpt instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(key);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(key)");
                linkedHashMap.put(key, LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(key);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(key)");
                linkedHashMap.put(key, LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Boolean.valueOf(json.optBoolean(key)));
            } else {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, null);
            }
        }
        return linkedHashMap;
    }

    public static JSONArray LIZJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            try {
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
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        jSONArray.put(LIZLLL((Map) obj));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xb.ut.JsonUtils", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else if (obj instanceof List) {
                    try {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                        jSONArray.put(LIZJ((List) obj));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.xb.ut.JsonUtils", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else if (obj instanceof IDLXDynamic) {
                    jSONArray.put(C600902Fw.LIZ((IDLXDynamic) obj));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xb.ut.JsonUtils", "litjson", "java/lang/Throwable", ProfileManager.VERSION);
                C1499270p0c.LIZ("listToJSON error:" + th.getMessage() + ",entry:" + obj);
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZLLL(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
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
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xb.ut.JsonUtils", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else if (value instanceof List) {
                    try {
                        jSONObject.put(str, LIZJ((List) value));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.xb.ut.JsonUtils", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else if (value instanceof IDLXDynamic) {
                    jSONObject.put(str, C600902Fw.LIZ((IDLXDynamic) value));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xb.ut.JsonUtils", "matjson", "java/lang/Throwable", ProfileManager.VERSION);
                C1499270p0c.LIZ("mapToJSON error:" + th.getMessage() + ",entry:" + entry);
            }
        }
        return jSONObject;
    }
}
