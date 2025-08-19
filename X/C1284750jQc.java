package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.MonitorCoreExceptionManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284750jQc {
    public final /* synthetic */ int[] LIZ;
    public final /* synthetic */ InterfaceC1286490jTQ LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ long LIZLLL;

    public C1284750jQc(int[] iArr, InterfaceC1286490jTQ interfaceC1286490jTQ, long j, long j2) {
        this.LIZ = iArr;
        this.LIZIZ = interfaceC1286490jTQ;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }

    public final void LIZ(boolean z, int i, Exception exc, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectLIZ = C0HNI.LIZ(z, i, exc, jSONObject);
        C0HNI.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
        int[] iArr = this.LIZ;
        int i2 = iArr[0] + 1;
        iArr[0] = i2;
        if (!z && i2 < 2) {
            return;
        }
        if (this.LIZIZ != null) {
            try {
                jSONObjectLIZ.put("zip_cost", this.LIZJ - this.LIZLLL);
                jSONObjectLIZ.put("upload_cost", System.currentTimeMillis() - this.LIZJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.alo.AlogActiveUploadManager$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZIZ.LIZ(jSONObjectLIZ, z);
        }
        if (!z) {
            ApmAgent.monitorStatusRate("apm_event_stats_alog_fail", i, jSONObjectLIZ);
        }
        if (exc != null) {
            MonitorCoreExceptionManager.getInstance().ensureNotReachHere(exc, "apm_event_stats_alog_fail");
        }
    }
}
