package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.compliance.ComplianceResultCache;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WU {
    public static void LIZIZ(String str, long j) {
        C11XF c11xf;
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF != null && (c11xf = c11xaLJFF.LIZIZ) != null) {
            c11xf.LJIIJJI = str;
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIIJJI(null, "lp_app_dialog_click", null, c11xaLJFF);
        }
    }

    public static void LIZJ(int i, long j) throws JSONException {
        JSONObject jSONObjectLIZ = LIZ(j, i);
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIIJJI(null, "lp_compliance_error", jSONObjectLIZ, c11xaLJFF);
    }

    public static void LIZLLL(int i, long j) throws JSONException {
        AdEventHandler adEventHandler = C19531211Mt.LIZ;
        JSONObject jSONObjectLIZ = LIZ(j, i);
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        adEventHandler.getClass();
        AdEventHandler.LJIILJJIL(0, c11xaLJFF, "lp_dialog_unity", jSONObjectLIZ);
    }

    public static JSONObject LIZ(long j, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
            jSONObject.putOpt("web_url", c11xaLJFF.LIZJ());
            C19557811Wz complianceResult = ComplianceResultCache.getInstance().getComplianceResult(c11xaLJFF.LIZ.LJIIJ);
            if (complianceResult != null) {
                jSONObject = C11UP.LIZLLL(jSONObject, complianceResult.LIZ());
            }
            jSONObject.putOpt("error_code", Integer.valueOf(i));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.EventSender", "generateErrorInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
