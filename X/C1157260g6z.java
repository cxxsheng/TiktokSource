package X;

import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* renamed from: X.0g6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157260g6z {
    static {
        new C1157270g70();
    }

    public static void LIZ(WebView webView, String str) {
        if (webView != null) {
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.loa15", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            try {
                HashMap mapLIZ = C1157270g70.LIZ();
                if (mapLIZ == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str, mapLIZ);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.ut.loa15", "lour", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
