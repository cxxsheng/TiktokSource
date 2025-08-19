package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336111GPu implements InterfaceC1295420jhp {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ C1GV4 LIZIZ;
    public final /* synthetic */ C1GV2 LIZJ;

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        try {
            new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneManager$1", "ofai1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
        this.LIZJ.LJFF(this.LIZIZ, null);
    }

    public C2336111GPu(C1GV2 c1gv2, long j, C1GV4 c1gv4) {
        this.LIZJ = c1gv2;
        this.LIZ = j;
        this.LIZIZ = c1gv4;
    }
}
