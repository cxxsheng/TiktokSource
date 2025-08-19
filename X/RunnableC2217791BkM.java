package X;

import Y.ACallableS433S0100000_47;
import android.app.Activity;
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
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BkM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2217791BkM implements Runnable {
    public CallbackRunnable _d_p;
    public String a;
    public final long b;
    public final String c;
    public final CountDownLatch d;
    public String e;
    public String f;
    public Task<TranscodingResponse> g;
    public JSONObject h;
    public boolean i;
    public boolean j;
    public final C2217771BkK k;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        FragmentActivity fragmentActivity;
        Lazy lazy = TranscodeLog.LIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        TranscodeLog.LIZIZ(fragmentActivity, "开始进行预转码", new C19840112dA());
        Task.callInBackground(new ACallableS433S0100000_47(this, 7));
        Task.callInBackground(new ACallableS433S0100000_47(this, 8));
        Task.callInBackground(new ACallableS433S0100000_47(this, 9));
        Task.callInBackground(new ACallableS433S0100000_47(this, 10));
        WebView webViewLIZ = C2218121Bkt.LIZ();
        if (webViewLIZ != null) {
            SearchTranscodeWebViewJSB searchTranscodeWebViewJSB = new SearchTranscodeWebViewJSB(null, PageType.NOVEL, ProfileManager.VERSION, this.k, true, new C2217651Bk8() { // from class: X.1BkJ
                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                public final void LIZIZ(FragmentActivity fragmentActivity2) {
                    super.LIZIZ(fragmentActivity2);
                    this.LIZ.k.LIZ.countDown();
                }

                @Override // X.C2217651Bk8, X.InterfaceC2217671BkA
                public final void LIZJ(NovelTranscodeResult novelTranscodeResult) {
                    boolean z;
                    super.LIZJ(novelTranscodeResult);
                    if (novelTranscodeResult != null) {
                        RunnableC2217791BkM runnableC2217791BkM = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("NovelPreTranscodeHelper.kt UrlLoadingTask onSetTranscodeResult: save hasExtra=");
                        if (runnableC2217791BkM.k.LIZJ != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        C2218321BlD.LIZ(StringBuilderCache.release(sb), null);
                        C2217751BkI.LIZ.put(runnableC2217791BkM.a, new C2217811BkO(novelTranscodeResult, runnableC2217791BkM.b, System.currentTimeMillis(), runnableC2217791BkM.k.LIZJ));
                    }
                    this.LIZ.k.LIZJ = null;
                    this.LIZ.k.LIZIZ = true;
                    this.LIZ.k.LIZ.countDown();
                }
            });
            searchTranscodeWebViewJSB.setCommonLogicProcessor(new TranscodeCommonLogicProcessor(searchTranscodeWebViewJSB));
            webViewLIZ.addJavascriptInterface(searchTranscodeWebViewJSB, "WebTranscodeJSBridge");
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webViewLIZ, new WebViewClient() { // from class: X.1Bke
                @Override // android.webkit.WebViewClient
                public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
                }

                public final void LIZ(String str) {
                    C2218291BlA.LIZ.getClass();
                    if (!Intrinsics.areEqual(C2218291BlA.LJFF(str), C2218291BlA.LJFF(this.LIZ.a))) {
                        return;
                    }
                    RunnableC2217791BkM runnableC2217791BkM = this.LIZ;
                    if (!runnableC2217791BkM.j) {
                        runnableC2217791BkM.j = true;
                        runnableC2217791BkM.d.countDown();
                        C2218291BlA.LJIJJ(1, 1, this.LIZ.a, "原网页死链，转码失败");
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageCommitVisible(WebView webView, String str) {
                    super.onPageCommitVisible(webView, str);
                    RunnableC2217791BkM runnableC2217791BkM = this.LIZ;
                    if (!runnableC2217791BkM.i) {
                        runnableC2217791BkM.i = true;
                        runnableC2217791BkM.d.countDown();
                        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                        String str2 = this.LIZ.a;
                        c2218291BlA.getClass();
                        C2218291BlA.LJJ(1, str2, "original_website_load", false);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    RunnableC2217791BkM runnableC2217791BkM = this.LIZ;
                    if (!runnableC2217791BkM.i) {
                        runnableC2217791BkM.i = true;
                        runnableC2217791BkM.d.countDown();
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
                        RunnableC2217791BkM runnableC2217791BkM = this.LIZ;
                        String url2 = webView.getUrl();
                        Intrinsics.checkNotNull(url2);
                        runnableC2217791BkM.getClass();
                        Intrinsics.checkNotNullParameter(url2, "<set-?>");
                        runnableC2217791BkM.a = url2;
                    }
                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                    String str4 = this.LIZ.a;
                    c2218291BlA2.getClass();
                    C2218291BlA.LJJ(1, str4, "original_website_load", true);
                }
            });
            webViewLIZ.setWebChromeClient(new WebChromeClient() { // from class: X.0WFo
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

    public RunnableC2217791BkM(String originUrl, long j, String mobParamsString) {
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(mobParamsString, "mobParamsString");
        this.a = originUrl;
        this.b = j;
        this.c = mobParamsString;
        this.d = new CountDownLatch(4);
        this.k = new C2217771BkK();
    }
}
