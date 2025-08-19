package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599402Fh {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONArray LIZ(List list) throws JSONException {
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
                try {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    jSONArray.put(LIZIZ((Map) obj));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.com.ut.con14", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof List) {
                try {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    jSONArray.put(LIZ((List) obj));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.com.ut.con14", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj == null) {
                jSONArray.put(JSONObject.NULL);
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZIZ(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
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
            } else if (value instanceof JSONObject) {
                jSONObject.put(str, value);
            } else if (value instanceof JSONArray) {
                jSONObject.put(str, value);
            } else if (value instanceof Map) {
                try {
                    jSONObject.put(str, LIZIZ((Map) value));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.com.ut.con14", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof List) {
                try {
                    jSONObject.put(str, LIZ((List) value));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.com.ut.con14", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value == null) {
                jSONObject.put(str, JSONObject.NULL);
            }
        }
        return jSONObject;
    }
}
