package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11fF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19598211fF {
    public String LIZ;
    public LiveTracingMonitor.EventModule LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;
    public JSONObject LJ;
    public boolean LJFF;

    public final void LIZ() throws JSONException {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
        }
        if (this.LJFF) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = this.LIZLLL;
            int iOptInt = 0;
            if (jSONObject2 != null) {
                iOptInt = jSONObject2.optInt("status_code", 0);
            }
            try {
                jSONObject.put("status", iOptInt);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.mon.liv178", "r", "org/json/JSONException", ProfileManager.VERSION);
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
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.com.mon.liv178", "duj", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    try {
                        jSONObject.put("value", jSONObject4);
                        jSONObject.put(MiPushMessage.KEY_EXTRA, this.LIZJ);
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.g.com.mon.liv178", "r", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
            String strRelease = this.LIZ;
            JSONObject jSONObject5 = this.LIZLLL;
            JSONObject jSONObject6 = this.LJ;
            if (HostProxy.getHostService().getHostMonitorService() != null) {
                if (!strRelease.startsWith("ttlive_")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttlive_");
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                }
                LiveTracingMonitor.LJ(jSONObject, "tag", "ttlive_sdk");
                LiveTracingMonitor.LJ(jSONObject, "ttlive_sdk_version", HostProxy.getHostService().getLiveService().getLiveSdkVersion());
                IHostMonitorService hostMonitorService = HostProxy.getHostService().getHostMonitorService();
                if (hostMonitorService != null) {
                    hostMonitorService.monitorEvent(strRelease, jSONObject5, jSONObject6, jSONObject);
                    return;
                }
                return;
            }
            return;
        }
        LiveTracingMonitor.LIZIZ(this.LIZ, this.LIZIZ, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, this.LIZLLL, this.LJ, this.LIZJ);
    }
}
