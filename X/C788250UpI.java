package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0UpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C788250UpI {
    public final String LIZ;
    public Map<String, String> LIZIZ;

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, String> map = this.LIZIZ;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.mod15", "gexjv2", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Module: ");
        sb.append(this.LIZ);
        sb.append(" : ");
        sb.append(this.LIZIZ.toString());
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("active", 1);
            Map<String, String> map = this.LIZIZ;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.mod15", "gexj", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public C788250UpI(String str, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
