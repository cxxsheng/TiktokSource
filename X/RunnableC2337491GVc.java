package X;

import android.text.TextUtils;
import com.bytedance.android.monitor.webview.WebViewMonitorJsBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.1GVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class RunnableC2337491GVc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ WebViewMonitorJsBridge b;

    @Override // java.lang.Runnable
    public final void run() {
        C1GXE c1gxe = C1GXE.LJIIIIZZ;
        if (!c1gxe.LJIJJ(this.b.mWebViewRef.get())) {
            return;
        }
        final JSONObject jSONObjectLJIIIZ = C1GVX.LJIIIZ(this.a);
        String strLJ = C1GVX.LJ(jSONObjectLJIIIZ, "performance");
        String strLJ2 = C1GVX.LJ(C1GVX.LJIIIZ(strLJ), "serviceType");
        String strLJ3 = C1GVX.LJ(jSONObjectLJIIIZ, "resource");
        String strLJ4 = C1GVX.LJ(C1GVX.LJIIIZ(strLJ3), "serviceType");
        final String strLJ5 = C1GVX.LJ(jSONObjectLJIIIZ, "url");
        c1gxe.LJIIIIZZ(this.b.mWebViewRef.get(), strLJ5, strLJ2, strLJ);
        c1gxe.LJJII(this.b.mWebViewRef.get(), strLJ4, strLJ3);
        this.b.mainHandler.post(new Runnable(strLJ5, jSONObjectLJIIIZ) { // from class: X.1GVd
            public CallbackRunnable _d_p;
            public final /* synthetic */ JSONObject a;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1553440qPz.LIZ("TTLiveWebViewMonitorJsBridge");
                    String strLJ6 = C1GVX.LJ(this.a, "needReport");
                    if (!TextUtils.isEmpty(strLJ6) && strLJ6.equals("true")) {
                        C1GXE.LJII.LIZJ(this.b.b.mWebViewRef.get());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon.we.WebViewMonitorJsBridge$6$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }

            {
                this.a = jSONObjectLJIIIZ;
            }
        });
    }

    public RunnableC2337491GVc(WebViewMonitorJsBridge webViewMonitorJsBridge, String str) {
        this.b = webViewMonitorJsBridge;
        this.a = str;
    }
}
