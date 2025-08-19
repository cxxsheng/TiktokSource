package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.language.RegionHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l8G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350250l8G implements IJavaMethod {
    public final IESJsBridge a;

    public C1350250l8G(IESJsBridge iESJsBridge) {
        this.a = iESJsBridge;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        int i;
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject2.put("isTeenagersModel", i);
            jSONObject2.put("language", RegionHelper.LIZIZ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.und6", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IESJsBridge iESJsBridge = this.a;
        if (iESJsBridge != null) {
            iESJsBridge.invokeJsCallback(jsMsg.callback_id, jSONObject2);
        }
    }
}
