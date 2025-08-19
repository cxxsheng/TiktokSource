package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Kvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C537480Kvn extends AbstractC530610Kki {
    public final /* synthetic */ C537430Kvi g;

    @Override // X.InterfaceC523420KXx
    public final void LIZIZ(final JSONArray jSONArray) {
        Activity activityLIZ = C537890KwS.LIZ(this.g.d);
        if (activityLIZ == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0Kvj
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a = 0;
            public final /* synthetic */ String b = "uploadFailedImageExceedMaxSize";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C537430Kvi c537430Kvi = this.d.g;
                int i = this.a;
                String str = this.b;
                JSONArray jSONArray2 = jSONArray;
                c537430Kvi.a.LIZJ();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", i);
                    jSONObject.put("msg", str);
                    jSONObject.put("data", jSONArray2);
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5f", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    @Override // X.InterfaceC523420KXx
    public final void onSuccess(final JSONArray jSONArray) {
        Activity activityLIZ = C537890KwS.LIZ(this.g.d);
        if (activityLIZ == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0Kvl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C537430Kvi c537430Kvi = this.b.g;
                JSONArray jSONArray2 = jSONArray;
                c537430Kvi.a.LIZJ();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 1);
                    jSONObject.put("msg", "uploadSuccess");
                    jSONObject.put("data", jSONArray2);
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5f", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, null);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C537480Kvn(C537430Kvi c537430Kvi, WeakReference weakReference) {
        super(weakReference);
        this.g = c537430Kvi;
    }

    @Override // X.InterfaceC523420KXx
    public final void onFailed(final int i, final String str) {
        Activity activityLIZ = C537890KwS.LIZ(this.g.d);
        if (activityLIZ == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0Kvk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C537430Kvi c537430Kvi = this.c.g;
                int i2 = i;
                String str2 = str;
                c537430Kvi.a.LIZJ();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", i2);
                    jSONObject.put("msg", str2);
                    jSONObject.put("data", new JSONArray());
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5f", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, null);
                }
            }
        });
    }

    @Override // X.InterfaceC523420KXx
    public final void LIZ(final int i, final String str, final JSONObject jSONObject) {
        Activity activityLIZ = C537890KwS.LIZ(this.g.d);
        if (activityLIZ == null) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0Kvm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C537430Kvi c537430Kvi = this.d.g;
                int i2 = i;
                String str2 = str;
                JSONObject jSONObject2 = jSONObject;
                c537430Kvi.a.LIZJ();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("code", i2);
                    jSONObject3.put("msg", str2);
                    jSONObject3.put("data", jSONObject2);
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, jSONObject3);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5f", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                    c537430Kvi.b.invokeJsCallback(c537430Kvi.c, null);
                }
            }
        });
    }
}
