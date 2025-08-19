package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import org.json.JSONObject;

/* renamed from: X.0x6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1810530x6e extends BdpIpcHostMethod {
    public final /* synthetic */ C120R LIZ;

    public abstract boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1810530x6e(C120R c120r, String str) {
        super(str);
        this.LIZ = c120r;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpIpcHostMethod
    public final void callAsync(JSONObject jSONObject, BdpHostMethodCallback bdpHostMethodCallback) {
        if (this.LIZ.a == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null && !"gsdk.getSdkInfo".equals(getMethodName())) {
            return;
        }
        GameCenterServiceImpl.LJ(this.LIZ.a);
        if (jSONObjectOptJSONObject != null) {
            try {
                jSONObjectOptJSONObject.put("g_jsb_method_name", getMethodName());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam150", "calas", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        if (LIZ(jSONObjectOptJSONObject, jSONObject2)) {
            jSONObject2.put("code", 1);
            bdpHostMethodCallback.onResponse(buildOk(jSONObject2));
        } else {
            jSONObject2.put("code", -1);
            bdpHostMethodCallback.onResponse(buildFail("some params are null", jSONObject2));
        }
    }
}
