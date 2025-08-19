package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12L8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12L8 implements C12LC {
    public final long LIZ;
    public C19786312Mw<Long, Long> LIZIZ;

    public C12L8(long j) {
        this.LIZ = j;
        this.LIZIZ = new C19786312Mw<>(j, new C12LG() { // from class: X.12L6
            @Override // X.C12LG
            public final boolean accept(Object obj) throws JSONException {
                C12L8 c12l8 = this.LIZ;
                c12l8.getClass();
                long jLongValue = ((Long) obj).longValue();
                if (jLongValue != 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        new JSONObject().put("interval", String.valueOf(c12l8.LIZ));
                        jSONObject.put("count", jLongValue);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.mon.apm.cou37", "up", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    LiveTracingMonitor.LIZJ("ttlive_network_apm", LiveTracingMonitor.EventModule.NETWORK, null, jSONObject, null);
                    return true;
                }
                return true;
            }
        }, new InterfaceC19786612Mz() { // from class: X.12LD
            @Override // X.InterfaceC19786612Mz
            public final Object LIZ(Object obj, Object obj2) {
                Long l = (Long) obj2;
                if (l == null) {
                    l = 0L;
                }
                return Long.valueOf(l.longValue() + 1);
            }
        });
    }

    @Override // X.C12LC
    public final void LIZ(Request request, Exception exc) {
        this.LIZIZ.LIZ(1L);
    }

    @Override // X.C12LC
    public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
        this.LIZIZ.LIZ(1L);
    }
}
