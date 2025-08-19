package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H9K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H9K {
    public static AbstractC791160Utz LIZ;

    public static JSONArray LIZ(Map<String, Double> map) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry<String, Double> entry : map.entrySet()) {
            try {
                JSONObject jSONObject = new JSONObject();
                String key = entry.getKey();
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                for (char c : key.toCharArray()) {
                    if (c >= '0' && c <= '9') {
                        if (!z) {
                            sb.append('*');
                            z = true;
                        }
                    } else {
                        sb.append(c);
                        z = false;
                    }
                }
                jSONObject.put("thread_name", sb.toString().replaceAll("[\\s|.]", "_"));
                jSONObject.put("cpu_usage", String.format(Locale.CHINA, "%.3f", entry.getValue()));
                jSONObject.put("thread_raw_name", entry.getKey());
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.cpu5.thr14", "buj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONArray;
    }
}
