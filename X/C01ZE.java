package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01ZE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ZE {
    public final Map<String, Object> LIZ = new ConcurrentHashMap();

    public final String LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : ((ConcurrentHashMap) this.LIZ).entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.Java2JsMsg", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }

    public final void LIZ(Object obj, String str) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            ((ConcurrentHashMap) this.LIZ).put(str, obj);
        }
    }
}
