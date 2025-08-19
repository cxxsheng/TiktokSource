package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0qSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554890qSK {
    public static InterfaceC1554920qSN LIZ;

    public static void LIZ(final WebView webView, final InterceptorModel interceptorModel, final boolean z) {
        if (LIZ != null && webView != null && interceptorModel != null) {
            C2214831Bfa.LIZ().execute(new Runnable() { // from class: X.0qSI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    C1GXN c1gxnLJIILIIL;
                    C1GXO c1gxo;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (z) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        C1GVX.LJFF(jSONObject, "is_custom_interceptor", i);
                        C1GVX.LJIIIIZZ(jSONObject, "resource_url", interceptorModel.url);
                        C1GVX.LJIIIIZZ(jSONObject, "offline_rule", interceptorModel.offlineRule);
                        C1GVX.LJII(jSONObject, "offline_status", interceptorModel.offlineStatus);
                        C1GVX.LJII(jSONObject, "offline_duration", interceptorModel.offlineDuration);
                        C1GVX.LJIIIIZZ(jSONObject, "channel", interceptorModel.channel);
                        C1GVX.LJIIIIZZ(jSONObject, "mime_type", interceptorModel.mimeType);
                        C1GVX.LJIIIIZZ(jSONObject, "error_code", interceptorModel.errCode);
                        C1GVX.LJII(jSONObject, "package_version", interceptorModel.pkgVersion);
                        C1GVX.LJIIIIZZ(jSONObject, "ac", interceptorModel.ac);
                        C1GXE c1gxe = C1GXE.LJII;
                        WebView webView2 = webView;
                        String str = interceptorModel.pageUrl;
                        c1gxe.getClass();
                        try {
                            if (c1gxe.LJIJI() && c1gxe.LJIJJ(webView2) && (c1gxnLJIILIIL = c1gxe.LJIILIIL(webView2)) != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                                if (str != null) {
                                    c1gxo.LIZIZ(webView2, str, "falconPerf", jSONObject);
                                } else {
                                    c1gxo.LJIL(webView2, "falconPerf", jSONObject);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "sad", "java/lang/Exception", ProfileManager.VERSION);
                            C2337581GVl.LIZ();
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.webx.mon.falconx.FalconXMonitor$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            });
        }
    }
}
