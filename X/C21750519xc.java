package X;

import com.bytedance.reparo.secondary.MonitorService;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21750519xc {
    public static long LIZ = -1;

    public static void LIZ(int i, boolean z) throws JSONException {
        if (C1G78.LIZIZ().LIZJ) {
            JSONArray jSONArray = new JSONArray();
            for (C1G7C c1g7c : ((ConcurrentHashMap) C1G78.LIZIZ().LIZLLL()).keySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("better_name", c1g7c.LJIIIZ);
                jSONObject.putOpt("version_code", c1g7c.LJIIIIZZ);
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject2.putOpt("timestamp", Long.valueOf(jCurrentTimeMillis));
            jSONObject2.putOpt("betters", jSONArray);
            if (z) {
                if (LIZ == -1) {
                    LIZ = jCurrentTimeMillis;
                }
                jSONObject2.putOpt("last_report_list_time", Long.valueOf(LIZ));
                LIZ = jCurrentTimeMillis;
            }
            if (i != -1) {
                jSONObject2.putOpt("status", Integer.valueOf(i));
            }
            MonitorService.LIZJ().monitorCommonLog("bd_better_monitor", jSONObject2);
        }
    }
}
