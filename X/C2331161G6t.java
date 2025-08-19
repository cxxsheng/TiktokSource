package X;

import com.bytedance.frankie.secondary.MonitorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331161G6t {
    public static long LIZ = -1;

    public static void LIZ(int i, boolean z) throws JSONException {
        if (C1G6V.LIZJ().LIZJ) {
            C1G6V c1g6vLIZJ = C1G6V.LIZJ();
            c1g6vLIZJ.LIZ();
            C2330991G6c c2330991G6c = c1g6vLIZJ.LIZLLL;
            c2330991G6c.LIZJ();
            JSONArray jSONArray = new JSONArray();
            for (C2331051G6i c2331051G6i : c2330991G6c.LJII.keySet()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("better_name", c2331051G6i.LJIIJ);
                jSONObject.putOpt("version_code", c2331051G6i.LJIIIZ);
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
            MonitorService.LIZIZ().monitorCommonLog("bd_better_monitor", jSONObject2);
        }
    }
}
