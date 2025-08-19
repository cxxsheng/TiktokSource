package X;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IRenderProcessGoneDetail;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.Iterator;

/* renamed from: X.0W80, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W80 extends BulletWebViewClient {
    public final /* synthetic */ C1567380qmT b;

    public C0W80(C1567380qmT c1567380qmT) {
        this.b = c1567380qmT;
    }

    public final WebResourceResponse LIZJ(WebView webView, String str) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            WebResourceResponse webResourceResponseShouldInterceptRequest = it.next().shouldInterceptRequest(webView, str);
            if (webResourceResponseShouldInterceptRequest != null) {
                return webResourceResponseShouldInterceptRequest;
            }
        }
        return null;
    }

    public final boolean LIZLLL(WebView webView, String str) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(it.next(), webView, str);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final boolean onRenderProcessGone(WebView webView, IRenderProcessGoneDetail iRenderProcessGoneDetail) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().onRenderProcessGone(webView, iRenderProcessGoneDetail)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            WebResourceResponse webResourceResponseShouldInterceptRequest = it.next().shouldInterceptRequest(webView, iWebResourceRequest);
            if (webResourceResponseShouldInterceptRequest != null) {
                return webResourceResponseShouldInterceptRequest;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().shouldOverrideUrlLoading(webView, iWebResourceRequest)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LJ(this, webView, str);
        }
        if (LJ(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bot2.BottomSheetPageBuilder$createWebViewClientDelegateList$1", "com_ss_android_ugc_aweme_bottomsheet_BottomSheetPageBuilder$createWebViewClientDelegateList$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LIZJ(webView, str);
        }
        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
            return interceptContextOnShouldInterceptRequestUrl.getResponse();
        }
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
            throw interceptContextOnShouldInterceptRequestUrl.getException();
        }
        return LIZJ(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(it.next(), webView, str, bitmap);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceivedError(webView, iWebResourceRequest, iWebResourceError);
        }
    }

    public static boolean LJ(C0W80 c0w80, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return c0w80.LIZLLL(webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0w80.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c0w80.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" url: ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        return c0w80.LIZLLL(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        Iterator<BulletWebViewClient> it = this.b.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }
}
