package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571180qsb implements IJavaMethod {
    public final IESJsBridge a;

    public C1571180qsb(IESJsBridge iESJsBridge) {
        this.a = iESJsBridge;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(final JsMsg jsMsg, JSONObject jSONObject) {
        jsMsg.needCallback = false;
        InterfaceC1571210qse interfaceC1571210qseCreateSelectCityPopWindow = C19512111Fk.LIZIZ.createSelectCityPopWindow(AppMonitor.INSTANCE.getCurrentActivity());
        interfaceC1571210qseCreateSelectCityPopWindow.show();
        interfaceC1571210qseCreateSelectCityPopWindow.LIZ(new InterfaceC433380GsH() { // from class: X.0qsa
            @Override // X.InterfaceC433380GsH
            public final void LIZ(String str, boolean z) throws JSONException {
                C1571180qsb c1571180qsb = this.LIZ;
                JsMsg jsMsg2 = jsMsg;
                c1571180qsb.getClass();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (z) {
                        jSONObject2.put("code", 1);
                        jSONObject2.put("location", str);
                    } else {
                        jSONObject2.put("code", 0);
                    }
                    c1571180qsb.a.invokeJsCallback(jsMsg2.callback_id, jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.sel26", "lam124", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
    }
}
