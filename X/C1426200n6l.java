package X;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* renamed from: X.0n6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426200n6l extends BaseStatelessMethod<JSONObject, JSONObject> {
    public InterfaceC1426560n7L a;

    public C1426200n6l() {
        BrowserServiceImpl.Companion.getClass();
        this.a = ((C1455140nrR) BrowserServiceImpl.diComponent).LIZ().LIZ.LIZJ.get();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        this.a.sendEventToAllJsBridges("H5_webcastNotification", jSONObject2);
        RxBus.LIZJ().LIZ(new C0B9R(jSONObject2));
        return null;
    }
}
