package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.script.core.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599202Ff {
    public static JSONObject LIZ(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            try {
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
                    GsonUtils.Companion.getClass();
                    jSONObject.put(str, LIZ((Map) value));
                } else if (value instanceof List) {
                    jSONObject.put(str, C599302Fg.LIZ((List) value));
                } else if (value == null) {
                    jSONObject.put(str, JSONObject.NULL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.GsonUtils$Companion", "matjson", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }
}
