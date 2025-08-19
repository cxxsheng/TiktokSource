package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19528511Ls implements IHttpCallback {
    public final /* synthetic */ JSONObject LIZ;
    public final /* synthetic */ JSONObject LIZIZ;
    public final /* synthetic */ C19529111Ly LIZJ;

    @Override // com.ss.android.download.api.config.IHttpCallback
    public final void onError(Throwable th) {
    }

    @Override // com.ss.android.download.api.config.IHttpCallback
    public final void onResponse(final String str) {
        this.LIZJ.LIZIZ.post(new Runnable() { // from class: X.11Lr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C19528511Ls c19528511Ls = this.b;
                    C19529111Ly c19529111Ly = c19528511Ls.LIZJ;
                    JSONObject jSONObject = c19528511Ls.LIZ;
                    JSONObject jSONObject2 = new JSONObject(str);
                    JSONObject jSONObject3 = this.b.LIZIZ;
                    InterfaceC19528811Lv interfaceC19528811Lv = (InterfaceC19528811Lv) ((HashMap) c19529111Ly.LIZ).get(jSONObject.optString("order_id"));
                    if (interfaceC19528811Lv != null && jSONObject2.optInt("code") == 0) {
                        interfaceC19528811Lv.S0(jSONObject3);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.GAppOrderManager$4$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public C19528511Ls(C19529111Ly c19529111Ly, JSONObject jSONObject, JSONObject jSONObject2) {
        this.LIZJ = c19529111Ly;
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
    }
}
