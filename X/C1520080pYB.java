package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520080pYB implements InterfaceC1522090pbQ {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ InterfaceC1520100pYD LIZIZ;
    public final /* synthetic */ Js2JavaCall LIZJ;

    @Override // X.InterfaceC1522090pbQ
    public final String getUrl() {
        return this.LIZ;
    }

    public final void LIZIZ() {
        InterfaceC1520100pYD interfaceC1520100pYD = this.LIZIZ;
        ((C1520070pYA) interfaceC1520100pYD).LIZ.LJIIIIZZ(this.LIZJ, false);
    }

    public final void LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", -100);
            jSONObject.put("msg", "openplatform: no permission");
            jSONObject.put("data", (Object) null);
            InterfaceC1520100pYD interfaceC1520100pYD = this.LIZIZ;
            ((C1520070pYA) interfaceC1520100pYD).LIZ.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), this.LIZJ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lau1.con1.jsb2.JsBridge2GlobalInterceptor$1", "callbackFailed", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1522090pbQ
    public final void sendEvent(String str, JSONObject jSONObject) {
        ((C1520070pYA) this.LIZIZ).LIZ.LJIIZILJ(str, jSONObject);
    }

    public C1520080pYB(String str, C1520070pYA c1520070pYA, Js2JavaCall js2JavaCall) {
        this.LIZ = str;
        this.LIZIZ = c1520070pYA;
        this.LIZJ = js2JavaCall;
    }
}
