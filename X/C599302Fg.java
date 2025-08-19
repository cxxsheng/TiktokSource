package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599302Fg {
    public static final JSONArray LIZ(List<? extends Object> list) throws JSONException {
        Intrinsics.checkNotNullParameter(list, "list");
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
                if (obj != null) {
                    try {
                        jSONArray.put(LIZIZ((Map) obj));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.UtilsKt", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                }
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.UtilsKt", "litjson", "java/lang/Exception", ProfileManager.VERSION);
            } else if (obj instanceof List) {
                if (obj != null) {
                    try {
                        jSONArray.put(LIZ((List) obj));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.scr8.co.UtilsKt", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                }
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.scr8.co.UtilsKt", "litjson", "java/lang/Exception", ProfileManager.VERSION);
            } else if (obj == null) {
                jSONArray.put(JSONObject.NULL);
            }
        }
        return jSONArray;
    }

    public static final JSONObject LIZIZ(Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            try {
                Object value = entry.getValue();
                if (value instanceof Long) {
                    jSONObject.put(key, ((Number) value).longValue());
                } else if (value instanceof Float) {
                    jSONObject.put(key, ((Number) value).floatValue());
                } else if (value instanceof Integer) {
                    jSONObject.put(key, ((Number) value).intValue());
                } else if (value instanceof Double) {
                    jSONObject.put(key, ((Number) value).doubleValue());
                } else if (value instanceof String) {
                    jSONObject.put(key, value);
                } else if (value instanceof Boolean) {
                    jSONObject.put(key, ((Boolean) value).booleanValue());
                } else if (value instanceof JSONObject) {
                    jSONObject.put(key, value);
                } else if (value instanceof JSONArray) {
                    jSONObject.put(key, value);
                } else if (value instanceof Map) {
                    jSONObject.put(key, LIZIZ((Map) value));
                } else if (value instanceof List) {
                    jSONObject.put(key, LIZ((List) value));
                } else if (value == null) {
                    jSONObject.put(key, JSONObject.NULL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.UtilsKt", "matjson", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }
}
