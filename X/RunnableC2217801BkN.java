package X;

import Y.ACallableS433S0100000_47;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.ConsoleMessage;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor;
import com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1BkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2217801BkN implements Runnable {
    public CallbackRunnable _d_p;
    public String a;
    public final long b;
    public final String c;
    public final CountDownLatch d;
    public String e;
    public boolean f;
    public boolean g;
    public final C2217731BkG h;
    public final C1684810tps i;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Task.callInBackground(new ACallableS433S0100000_47(this, 4));
        Task.callInBackground(new ACallableS433S0100000_47(this, 5));
        WebView webViewLIZ = C2218121Bkt.LIZ();
        if (webViewLIZ != null) {
            TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webViewLIZ);
            if (tTWebViewExtension.enableFeature("ttmp", true)) {
                this.h.LJIIIIZZ = true;
                tTWebViewExtension.addPluginFactory(this.i);
            }
            SearchTranscodeWebViewJSB searchTranscodeWebViewJSB = new SearchTranscodeWebViewJSB(null, PageType.VIDEO, "11", this.h, true, null);
            searchTranscodeWebViewJSB.setCommonLogicProcessor(new TranscodeCommonLogicProcessor(searchTranscodeWebViewJSB));
            webViewLIZ.addJavascriptInterface(searchTranscodeWebViewJSB, "WebTranscodeJSBridge");
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webViewLIZ, new WebViewClient() { // from class: X.1Bkf
                @Override // android.webkit.WebViewClient
                public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
                }

                public final void LIZ(String str) {
                    C2218291BlA.LIZ.getClass();
                    if (!Intrinsics.areEqual(C2218291BlA.LJFF(str), C2218291BlA.LJFF(this.LIZ.a))) {
                        return;
                    }
                    RunnableC2217801BkN runnableC2217801BkN = this.LIZ;
                    if (!runnableC2217801BkN.g) {
                        runnableC2217801BkN.g = true;
                        runnableC2217801BkN.d.countDown();
                        C2218291BlA.LJIJJ(1, 1, this.LIZ.a, "原网页死链，转码失败");
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageCommitVisible(WebView webView, String str) {
                    super.onPageCommitVisible(webView, str);
                    RunnableC2217801BkN runnableC2217801BkN = this.LIZ;
                    if (!runnableC2217801BkN.f) {
                        runnableC2217801BkN.f = true;
                        runnableC2217801BkN.d.countDown();
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        String str2 = this.LIZ.a;
                        c2218291BlA.getClass();
                        C2218291BlA.LJJ(1, str2, "original_website_load", false);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    RunnableC2217801BkN runnableC2217801BkN = this.LIZ;
                    if (!runnableC2217801BkN.f) {
                        runnableC2217801BkN.f = true;
                        runnableC2217801BkN.d.countDown();
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        String str2 = this.LIZ.a;
                        c2218291BlA.getClass();
                        C2218291BlA.LJJ(1, str2, "original_website_load", false);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    String url;
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    if (sslError != null) {
                        url = sslError.getUrl();
                    } else {
                        url = null;
                    }
                    LIZ(url);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    String string;
                    Uri url;
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null) {
                        string = url.toString();
                    } else {
                        string = null;
                    }
                    LIZ(string);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    String string;
                    Uri url;
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null) {
                        string = url.toString();
                    } else {
                        string = null;
                    }
                    LIZ(string);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    String originalUrl;
                    super.onPageStarted(webView, str, bitmap);
                    String str2 = this.LIZ.a;
                    if (webView != null) {
                        originalUrl = webView.getOriginalUrl();
                    } else {
                        originalUrl = null;
                    }
                    if (Intrinsics.areEqual(str2, originalUrl) && !Intrinsics.areEqual(webView.getOriginalUrl(), webView.getUrl()) && webView.getUrl() != null) {
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        String str3 = this.LIZ.a;
                        String url = webView.getUrl();
                        Intrinsics.checkNotNull(url);
                        c2218291BlA.getClass();
                        C2218291BlA.LJJIIJ(1, str3, url);
                        RunnableC2217801BkN runnableC2217801BkN = this.LIZ;
                        String url2 = webView.getUrl();
                        Intrinsics.checkNotNull(url2);
                        runnableC2217801BkN.getClass();
                        Intrinsics.checkNotNullParameter(url2, "<set-?>");
                        runnableC2217801BkN.a = url2;
                    }
                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                    String str4 = this.LIZ.a;
                    c2218291BlA2.getClass();
                    C2218291BlA.LJJ(1, str4, "original_website_load", true);
                }
            });
            webViewLIZ.setWebChromeClient(new WebChromeClient() { // from class: X.0WFn
                @Override // android.webkit.WebChromeClient
                public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                    String strMessage;
                    String strSourceId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onConsoleMessage: message: ");
                    Integer numValueOf = null;
                    if (consoleMessage != null) {
                        strMessage = consoleMessage.message();
                    } else {
                        strMessage = null;
                    }
                    sb.append(strMessage);
                    sb.append(", source id: ");
                    if (consoleMessage != null) {
                        strSourceId = consoleMessage.sourceId();
                    } else {
                        strSourceId = null;
                    }
                    sb.append(strSourceId);
                    sb.append(", line number: ");
                    if (consoleMessage != null) {
                        numValueOf = Integer.valueOf(consoleMessage.lineNumber());
                    }
                    sb.append(numValueOf);
                    StringBuilderCache.release(sb);
                    return super.onConsoleMessage(consoleMessage);
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webViewLIZ, this.a);
        }
    }

    public RunnableC2217801BkN(String originUrl, long j, String mobParamsString) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(mobParamsString, "mobParamsString");
        this.a = originUrl;
        this.b = j;
        this.c = mobParamsString;
        this.d = new CountDownLatch(2);
        C2217731BkG c2217731BkG = new C2217731BkG();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c2217731BkG.LIZLLL = string;
        this.h = c2217731BkG;
        C1684810tps c1684810tps = new C1684810tps(null);
        c1684810tps.LIZJ = c2217731BkG;
        C1684790tpq c1684790tpq = c1684810tps.LIZIZ;
        if (c1684790tpq != null) {
            c1684790tpq.LIZJ = c2217731BkG;
        }
        this.i = c1684810tps;
    }
}
