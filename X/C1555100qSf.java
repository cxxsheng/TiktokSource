package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555100qSf {
    public ITTLiveWebViewMonitor LIZ = new TTLiveWebViewMonitorDefault();

    public static void LIZ(final C2338241GXz c2338241GXz) throws JSONException {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            C2214831Bfa.LIZ().submit(new Runnable() { // from class: X.0qSg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C1GXR.LIZIZ(c2338241GXz);
                }
            });
        } else {
            C1GXR.LIZIZ(c2338241GXz);
        }
    }

    public static void LIZIZ(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z, ITTLiveWebViewMonitor iTTLiveWebViewMonitor) {
        C1GXQ c1gxq = new C1GXQ(str3);
        c1gxq.LIZ = str;
        c1gxq.LIZIZ = str2;
        c1gxq.LIZLLL = jSONObject;
        c1gxq.LJ = jSONObject2;
        c1gxq.LJFF = jSONObject3;
        c1gxq.LJII = jSONObject4;
        c1gxq.LJIIIZ = z;
        c1gxq.LJIIJ = iTTLiveWebViewMonitor;
        LIZ(c1gxq.LIZ());
    }
}
