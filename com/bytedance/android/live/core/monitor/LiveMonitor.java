package com.bytedance.android.live.core.monitor;

import X.C936980aNh;
import X.InterfaceC919900Zw9;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LiveMonitor {
    public String LIZ;
    public LiveTracingMonitor.EventModule LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;

    public void LIZ() {
        if (this.LJFF) {
            HashMap map = new HashMap();
            map.put("service_name", this.LIZ);
            LIZIZ(map, this.LIZLLL);
            LIZIZ(map, this.LJ);
            LIZIZ(map, this.LIZJ);
            ALogger.i("LiveMonitorALog", map.toString());
        }
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        if (this.LJI) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = this.LIZLLL;
            int iOptInt = 0;
            if (jSONObject2 != null) {
                iOptInt = jSONObject2.optInt("status_code", 0);
            }
            try {
                jSONObject.put("status", iOptInt);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv178", "r", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            JSONObject jSONObject3 = this.LJ;
            if (jSONObject3 != null) {
                long jOptLong = jSONObject3.optLong("latency", -1L);
                if (jOptLong > 0) {
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put("duration", jOptLong);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.co.mon.liv178", "duj", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    try {
                        jSONObject.put("value", jSONObject4);
                        jSONObject.put(MiPushMessage.KEY_EXTRA, this.LIZJ);
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.l.co.mon.liv178", "r", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
            if (this.LJII) {
                InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
                if (interfaceC919900Zw9LJII != null) {
                    interfaceC919900Zw9LJII.zi(this.LIZ, this.LIZLLL, this.LJ, jSONObject);
                    return;
                } else {
                    LiveTracingMonitor.LJII(this.LIZ, this.LIZLLL, this.LJ, jSONObject);
                    return;
                }
            }
            LiveTracingMonitor.LJII(this.LIZ, this.LIZLLL, this.LJ, jSONObject);
            return;
        }
        if (this.LJII) {
            InterfaceC919900Zw9 interfaceC919900Zw9LJII2 = C936980aNh.LJII();
            if (interfaceC919900Zw9LJII2 != null) {
                interfaceC919900Zw9LJII2.vi(this.LIZ, this.LIZIZ.getName(), this.LIZLLL, this.LJ, this.LIZJ, LiveTracingMonitor.EventType.BUSSINESS_API_CALL.getName());
                return;
            }
            LiveTracingMonitor.LIZLLL(this.LIZ, this.LIZIZ, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, this.LIZLLL, this.LJ, this.LIZJ);
            return;
        }
        LiveTracingMonitor.LIZLLL(this.LIZ, this.LIZIZ, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, this.LIZLLL, this.LJ, this.LIZJ);
    }

    public static void LIZIZ(Map map, JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt == null) {
                    objOpt = "";
                }
                ((HashMap) map).put(next, objOpt);
            }
        }
    }
}
