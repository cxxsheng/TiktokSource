package X;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WBV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WBV {
    public WebView LIZ;
    public TransmitHandler LIZIZ;

    public final void LIZIZ() {
        if (this.LIZ == null) {
            return;
        }
        this.LIZIZ.post(new Runnable(this) { // from class: X.0WBT
            public CallbackRunnable _d_p;
            public final WebView a;

            @Override // java.lang.Runnable
            public final void run() {
                WebView webView = this.a;
                if (webView != null) {
                    webView.stopLoading();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(this.a, "about:blank");
                    this.a.clearCache(true);
                    this.a.clearHistory();
                    ViewParent parent = this.a.getParent();
                    if (parent != null && (parent instanceof ViewGroup)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
                    }
                    this.a.destroy();
                }
            }

            {
                this.a = this.LIZ;
            }
        });
        this.LIZIZ = null;
        this.LIZ = null;
    }

    public final void LIZ(final String str) {
        TransmitHandler transmitHandler;
        if (str != null && this.LIZ != null && (transmitHandler = this.LIZIZ) != null) {
            transmitHandler.post(new Runnable(this) { // from class: X.0WBU
                public CallbackRunnable _d_p;
                public final WebView a;

                @Override // java.lang.Runnable
                public final void run() {
                    WebView webView = this.a;
                    if (webView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("javascript:window.Native2JSBridge._handleMessageFromApp(");
                        sb.append(str);
                        sb.append(")");
                        webView.evaluateJavascript(StringBuilderCache.release(sb), null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("callJsCode ====== ");
                        sb2.append(str);
                        StringBuilderCache.release(sb2);
                    }
                }

                {
                    this.a = this.LIZ;
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callJsCode ====== ");
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public C0WBV(InterfaceC823360WBn interfaceC823360WBn, WebView webView) {
        this.LIZ = webView;
        if (webView == null) {
            return;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        this.LIZ.addJavascriptInterface(new C823320WBj(this, interfaceC823360WBn), "androidJsBridge");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "JsBridgeModule_<init>_mUiHandler");
        this.LIZIZ = transmitHandler;
    }
}
