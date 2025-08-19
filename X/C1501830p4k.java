package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0p4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501830p4k implements InterfaceC1501840p4l {
    public final /* synthetic */ IBridgeMethod.ICallback LIZ;

    public final void LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("data", "");
            this.LIZ.onComplete(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.ba.ECBaseBulletBridgeMethod$handle$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public C1501830p4k(IBridgeMethod.ICallback iCallback) {
        this.LIZ = iCallback;
    }

    @Override // X.InterfaceC1501840p4l
    public final void onRawSuccess(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                this.LIZ.onComplete(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.bul.ba.ECBaseBulletBridgeMethod$handle$1", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }
}
