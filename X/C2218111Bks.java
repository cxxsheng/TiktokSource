package X;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Bks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218111Bks implements C1CCV {
    public final Context LIZ;
    public InterfaceC2218101Bkr LIZIZ;
    public WebView LIZJ;

    @Override // X.C1CCV
    public final void setParams() {
    }

    @Override // X.C1CCV
    public final WebView getWebView() {
        return this.LIZJ;
    }

    @Override // X.C1CCV
    public final void reload() {
        WebView webView = this.LIZJ;
        if (webView != null) {
            webView.reload();
        }
    }

    @Override // X.C1CCV
    public final void destroy() {
        WebView webView = this.LIZJ;
        if (webView != null) {
            webView.destroy();
        }
        this.LIZJ = null;
    }

    @Override // X.C1CCV
    public final void LIZ() throws JSONException {
        WebSettings settings;
        WebSettings settings2;
        WebView webView = new WebView(this.LIZ);
        this.LIZJ = webView;
        WebSettings settings3 = webView.getSettings();
        if (settings3 != null) {
            settings3.setJavaScriptEnabled(true);
        }
        WebView webView2 = this.LIZJ;
        WebSettings settings4 = null;
        if (webView2 != null) {
            settings4 = webView2.getSettings();
        }
        if (settings4 != null) {
            settings4.setAllowFileAccess(false);
        }
        WebView webView3 = this.LIZJ;
        if (webView3 != null && (settings2 = webView3.getSettings()) != null) {
            settings2.setAllowContentAccess(false);
        }
        WebView webView4 = this.LIZJ;
        if (webView4 != null && (settings = webView4.getSettings()) != null) {
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
        }
        WebView webView5 = this.LIZJ;
        if (webView5 != null) {
            webView5.addJavascriptInterface(this, "LynxWebViewBridge");
        }
        WebView webView6 = this.LIZJ;
        Intrinsics.checkNotNull(webView6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView6, new WebViewClient() { // from class: X.1Bkq
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView7, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView7, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView7, String str) {
                super.onPageFinished(webView7, str);
                InterfaceC2218101Bkr interfaceC2218101Bkr = this.LIZ.LIZIZ;
                if (interfaceC2218101Bkr != null) {
                    interfaceC2218101Bkr.LIZ();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView7, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView7, webResourceRequest, webResourceError);
                InterfaceC2218101Bkr interfaceC2218101Bkr = this.LIZ.LIZIZ;
                if (interfaceC2218101Bkr != null) {
                    interfaceC2218101Bkr.LIZJ(webResourceError);
                }
            }
        });
    }

    @Override // X.C1CCV
    public final void LIZJ(C1CCS callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = callback;
    }

    public C2218111Bks(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.C1CCV
    public final void LIZIZ(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        WebView webView = this.LIZJ;
        if (webView != null) {
            webView.evaluateJavascript(script, null);
        }
    }

    @Override // X.C1CCV
    public final void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        WebView webView = this.LIZJ;
        if (webView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, url);
        }
    }

    @JavascriptInterface
    public final void onMessageReceived(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InterfaceC2218101Bkr interfaceC2218101Bkr = this.LIZIZ;
        if (interfaceC2218101Bkr != null) {
            interfaceC2218101Bkr.LIZIZ(message);
        }
    }
}
