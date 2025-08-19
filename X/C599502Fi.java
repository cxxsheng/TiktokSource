package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TypeCastException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599502Fi {
    @Deprecated(message = "未经过线上真实逻辑验证，谨慎使用")
    public static final JSONArray LIZ(List<? extends Object> list) {
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            for (Object obj : list) {
                try {
                    if (obj instanceof Float) {
                        jSONArray.put(obj);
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
                                CatcherTrace.reportThrowable(e, "c.b.a.e.y.com.ut.YataGsonExtKt", "yataListToJSONArray", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        }
                    } else if (obj instanceof List) {
                        if (obj != null) {
                            try {
                                jSONArray.put(LIZ((List) obj));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.e.y.com.ut.YataGsonExtKt", "yataListToJSONArray", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                        }
                    } else {
                        jSONArray.put(obj);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.ut.YataGsonExtKt", "yataListToJSONArray", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return jSONArray;
        }
        return null;
    }

    @Deprecated(message = "未经过线上真实逻辑验证，谨慎使用")
    public static final JSONObject LIZIZ(Map<String, ? extends Object> map) {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof Long) {
                        jSONObject.put(key, ((Number) value).longValue());
                    } else if (value instanceof Float) {
                        jSONObject.put(key, value);
                    } else if (value instanceof Integer) {
                        jSONObject.put(key, ((Number) value).intValue());
                    } else if (value instanceof Double) {
                        jSONObject.put(key, ((Number) value).doubleValue());
                    } else if (value instanceof String) {
                        jSONObject.put(key, value);
                    } else if (value instanceof Boolean) {
                        jSONObject.put(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Map) {
                        try {
                            jSONObject.put(key, LIZIZ((Map) value));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.y.com.ut.YataGsonExtKt", "yataMapToJSONObject", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else if (value instanceof List) {
                        try {
                            jSONObject.put(key, LIZ((List) value));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.e.y.com.ut.YataGsonExtKt", "yataMapToJSONObject", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else {
                        jSONObject.put(key, value);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.ut.YataGsonExtKt", "yataMapToJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return jSONObject;
        }
        return null;
    }
}
