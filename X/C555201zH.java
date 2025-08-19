package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C555201zH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, boolean z) {
        String str2;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        try {
            jSONObject.put("success", str2);
            if (str == null) {
                str = "null";
            }
            jSONObject2.put("response", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.ui.vid45.vid173", "mocom17isurat", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ApmAgent.monitorEvent("video_cut_compliance_info_api_success_rate", jSONObject, null, jSONObject2);
    }
}
