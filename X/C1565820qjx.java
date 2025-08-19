package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565820qjx extends AbstractC1565840qjz {
    public final /* synthetic */ IBridgeMethod.ICallback LIZ;

    public C1565820qjx(IBridgeMethod.ICallback iCallback) {
        this.LIZ = iCallback;
    }

    @Override // X.InterfaceC1565850qk0
    public final void onRawSuccess(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                this.LIZ.onComplete(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.BaseBridgeMethod$handle$1", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("data", obj);
            this.LIZ.onComplete(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.BaseBridgeMethod$handle$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1565850qk0
    public final void onFailed(int i, String str) {
        IBridgeMethod.ICallback iCallback = this.LIZ;
        if (str == null) {
            str = "";
        }
        iCallback.onError(i, str);
    }
}
