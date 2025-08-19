package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519890pXs {
    static {
        new C1519910pXu() { // from class: X.0pXt
        };
    }

    public static void LIZ(WebView webView, String str) {
        if (webView != null) {
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.web.j.LoadUrlUtil$KitKatImpl", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.web.j.LoadUrlUtil$KitKatImpl", "lour", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
