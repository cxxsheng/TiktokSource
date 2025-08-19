package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12LO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12LO implements C12MZ {
    public final long LIZ;
    public C19786412Mx<Long, Long> LIZIZ;

    public C12LO(long j) {
        this.LIZ = j;
        this.LIZIZ = new C19786412Mx<>(j, new C12LM() { // from class: X.12LN
            @Override // X.C12LM
            public final boolean accept(Object obj) throws JSONException {
                C12LO c12lo = this.LIZ;
                c12lo.getClass();
                long jLongValue = ((Long) obj).longValue();
                if (jLongValue != 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        new JSONObject().put("interval", String.valueOf(c12lo.LIZ));
                        jSONObject.put("count", jLongValue);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.mon.apm.cou37", "up", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    LiveTracingMonitor.LJ("ttlive_network_apm", LiveTracingMonitor.EventModule.NETWORK, null, jSONObject, null);
                    return true;
                }
                return true;
            }
        }, new C12N0() { // from class: X.12LP
            @Override // X.C12N0
            public final Object LIZ(Object obj, Object obj2) {
                Long l = (Long) obj2;
                if (l == null) {
                    l = 0L;
                }
                return Long.valueOf(l.longValue() + 1);
            }
        });
    }

    @Override // X.C12MZ
    public final void LIZ(Request request, Exception exc) {
        this.LIZIZ.LIZ(1L);
    }

    @Override // X.C12MZ
    public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
        this.LIZIZ.LIZ(1L);
    }
}
