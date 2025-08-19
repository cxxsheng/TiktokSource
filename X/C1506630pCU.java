package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pCU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506630pCU implements InterfaceC1506690pCa {
    public final /* synthetic */ IBridgeMethod.ICallback LIZ;

    public C1506630pCU(IBridgeMethod.ICallback iCallback) {
        this.LIZ = iCallback;
    }

    @Override // X.InterfaceC1506690pCa
    public final void onRawSuccess(JSONObject jSONObject) {
        try {
            this.LIZ.onComplete(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.ba.SifBaseBridgeMethod$handle$iReturn$1", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1506690pCa
    public final void onSuccess(Object obj) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("data", obj);
            this.LIZ.onComplete(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.ba.SifBaseBridgeMethod$handle$iReturn$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1506690pCa
    public final void onFailed(int i, String str) {
        IBridgeMethod.ICallback iCallback = this.LIZ;
        if (str == null) {
            str = "";
        }
        iCallback.onError(i, str);
    }
}
