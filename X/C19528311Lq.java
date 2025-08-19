package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19528311Lq implements IHttpCallback {
    public final /* synthetic */ InterfaceC19528811Lv LIZ;
    public final /* synthetic */ C19529111Ly LIZIZ;

    @Override // com.ss.android.download.api.config.IHttpCallback
    public final void onError(Throwable th) {
    }

    @Override // com.ss.android.download.api.config.IHttpCallback
    public final void onResponse(final String str) {
        this.LIZIZ.LIZIZ.post(new Runnable() { // from class: X.11Lp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.b.LIZIZ.getClass();
                    if (jSONObject.optInt("code", -1) == 0 && jSONObject.optInt("status") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("enable_feature");
                    if (z) {
                        this.b.LIZ.Q0(jSONObjectOptJSONObject);
                    } else {
                        this.b.LIZ.S0(jSONObjectOptJSONObject);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.GAppOrderManager$1$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public C19528311Lq(C19529111Ly c19529111Ly, InterfaceC19528811Lv interfaceC19528811Lv) {
        this.LIZIZ = c19529111Ly;
        this.LIZ = interfaceC19528811Lv;
    }
}
