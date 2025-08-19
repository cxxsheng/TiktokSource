package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1150170fvY implements InterfaceC1150230fve {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ InterfaceC1150150fvW LIZIZ;
    public final /* synthetic */ C1150140fvV LIZJ;

    public final void LIZ(int i, String str) throws JSONException {
        this.LIZJ.LJI = false;
        InterfaceC1150150fvW interfaceC1150150fvW = this.LIZIZ;
        if (interfaceC1150150fvW != null) {
            interfaceC1150150fvW.onFailed();
        }
        C1156380g5Z.LJIILJJIL(i, false);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("recognize_type", "cutting");
            jSONObject.put("is_succ", "fail");
            jSONObject.put("error_code", i);
            jSONObject.put("error_msg", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendUploadInviteFailEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_invite_code_submit", jSONObject);
    }

    public C1150170fvY(C1150140fvV c1150140fvV, boolean z, InterfaceC1150150fvW interfaceC1150150fvW) {
        this.LIZJ = c1150140fvV;
        this.LIZ = z;
        this.LIZIZ = interfaceC1150150fvW;
    }
}
