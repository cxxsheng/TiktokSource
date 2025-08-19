package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.util.AnimaXLog;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0288, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0288 {
    public static String LIZ(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    return Uri.parse(str).buildUpon().clearQuery().build().toString();
                }
                return "unknown";
            } catch (UnsupportedOperationException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearUrlQuery failed, error: ");
                sb.append(e.toString());
                AnimaXLog.LIZ("AnimaXMonitor", StringBuilderCache.release(sb));
                return "unknown";
            }
        }
        return "unknown";
    }

    public static JSONObject LIZIZ(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Converting hashMap to JSON failed, error: ");
            sb.append(e.toString());
            AnimaXLog.LIZ("AnimaXMonitor", StringBuilderCache.release(sb));
        }
        return jSONObject;
    }
}
