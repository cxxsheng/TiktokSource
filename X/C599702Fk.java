package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599702Fk {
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
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                    jSONArray.put(LIZIZ((Map) obj));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.MapUtils", "litjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    e.getMessage();
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.e.co.hy.ut.MapUtils", "litjson", "org/json/JSONException", ProfileManager.VERSION);
                    e2.getMessage();
                }
            } else if (obj instanceof List) {
                try {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                    jSONArray.put(LIZ((List) obj));
                } catch (ClassCastException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.e.co.hy.ut.MapUtils", "litjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    e3.getMessage();
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.e.co.hy.ut.MapUtils", "litjson", "org/json/JSONException", ProfileManager.VERSION);
                    e4.getMessage();
                }
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZIZ(Map map) throws JSONException {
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
                    jSONObject.put(str, LIZIZ((Map) value));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.ut.MapUtils", "matjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    e.getMessage();
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.e.co.hy.ut.MapUtils", "matjson", "org/json/JSONException", ProfileManager.VERSION);
                    e2.getMessage();
                }
            } else if (value instanceof List) {
                try {
                    jSONObject.put(str, LIZ((List) value));
                } catch (ClassCastException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.e.co.hy.ut.MapUtils", "matjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    e3.getMessage();
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.e.co.hy.ut.MapUtils", "matjson", "org/json/JSONException", ProfileManager.VERSION);
                    e4.getMessage();
                }
            }
        }
        return jSONObject;
    }
}
