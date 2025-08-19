package com.bytedance.android.live.core.monitor;

import X.C936910aNa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class LiveColdStartMonitor {
    public static long LIZ;

    public static void monitorStartTime() {
        LIZ = System.currentTimeMillis();
    }

    public static void monitorEndTime() throws JSONException {
        if (LIZ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cold_start_cost_time", jCurrentTimeMillis);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv466", "moendti", "org/json/JSONException", ProfileManager.VERSION);
        }
        C936910aNa.LJIIJJI("ttlive_cold_start_enter_room_all", 0, null, jSONObject);
        LIZ = 0L;
    }
}
