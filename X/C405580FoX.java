package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405580FoX {
    public final String LIZ;
    public final Map<String, Long> LIZIZ = new HashMap();
    public long LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("biz", this.LIZ);
            jSONObject.put("usage", this.LIZJ);
            JSONArray jSONArray = new JSONArray();
            Map<String, Long> map = this.LIZIZ;
            if (map != null && ((HashMap) map).size() > 0) {
                for (Map.Entry entry : ((HashMap) this.LIZIZ).entrySet()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("source_id", entry.getKey());
                    jSONObject2.put("usage", entry.getValue());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put("detail", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.BizData", "tjsonob", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C405580FoX(String str) {
        this.LIZ = str;
    }

    public final JSONObject LIZIZ(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("biz", this.LIZ);
            jSONObject.put("usage", this.LIZJ);
            JSONArray jSONArray = new JSONArray();
            Map<String, Long> map = this.LIZIZ;
            if (map != null && ((HashMap) map).size() > 0) {
                for (Map.Entry entry : ((HashMap) this.LIZIZ).entrySet()) {
                    if (((Long) entry.getValue()).longValue() >= j) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("source_id", entry.getKey());
                        jSONObject2.put("usage", entry.getValue());
                        jSONArray.put(jSONObject2);
                    }
                }
            }
            jSONObject.put("detail", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.BizData", "tjsonob", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
