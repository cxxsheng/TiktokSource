package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565520qjT extends AbstractC1565540qjV {
    public final InterfaceC1565530qjU LIZ;

    public C1565520qjT(InterfaceC1565530qjU callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    @Override // X.InterfaceC1565110qio
    public final void onRawSuccess(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                this.LIZ.onComplete(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_api.br.LokiBridgeReturn", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.InterfaceC1565110qio
    public final void onSuccess(Object obj) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("data", obj);
            this.LIZ.onComplete(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_api.br.LokiBridgeReturn", "osu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1565110qio
    public final void onFailed(int i, String str) {
        InterfaceC1565530qjU interfaceC1565530qjU = this.LIZ;
        if (str == null) {
            str = "";
        }
        interfaceC1565530qjU.onError(i, str);
    }

    @Override // X.AbstractC1565540qjV, X.InterfaceC1565110qio
    public final void onFailed(int i, String str, Object obj) {
        if (obj != null && (obj instanceof JSONObject)) {
            InterfaceC1565530qjU interfaceC1565530qjU = this.LIZ;
            if (str == null) {
                str = "";
            }
            interfaceC1565530qjU.onError(i, str, (JSONObject) obj);
            return;
        }
        InterfaceC1565530qjU interfaceC1565530qjU2 = this.LIZ;
        if (str == null) {
            str = "";
        }
        interfaceC1565530qjU2.onError(i, str);
    }

    @Override // X.InterfaceC1565110qio
    public final void onSuccess(Object obj, int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("msg", str);
            jSONObject.put("data", obj);
            this.LIZ.onComplete(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_api.br.LokiBridgeReturn", "osu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
