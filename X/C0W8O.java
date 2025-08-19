package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.event.EventManager;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;

/* renamed from: X.0W8O, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W8O extends C0W8K {
    public final void LJI(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    public final void LJII(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
    }

    public final void LJIIIIZZ(WebView webView, ClientCertRequest clientCertRequest) {
        super.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    public final void LJIJI(WebView webView, KeyEvent keyEvent) {
        super.onUnhandledKeyEvent(webView, keyEvent);
    }

    public final boolean LJIILL(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public final WebResourceResponse LJIJJ(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public final WebResourceResponse LJIJJLI(WebView webView, String str) {
        return super.shouldInterceptRequest(webView, str);
    }

    public final boolean LJIL(WebView webView, KeyEvent keyEvent) {
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    public final boolean LJJ(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    public final boolean LJJI(WebView webView, String str) {
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public final WebResourceResponse LJJIFFI(WebView webView, WebResourceRequest webResourceRequest) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "shouldInterceptRequest");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebResourceResponse webResourceResponseLJIJJ = ((C0W8P) abstractC822490W8eLIZIZ).LJIJJ(webView, webResourceRequest);
            c0wb1.get().LIZ();
            return webResourceResponseLJIJJ;
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public final WebResourceResponse LJJII(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "shouldInterceptRequest");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            WebResourceResponse webResourceResponseLJIJJLI = ((C0W8P) abstractC822490W8eLIZIZ).LJIJJLI(webView, str);
            c0wb1.get().LIZ();
            return webResourceResponseLJIJJLI;
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public final boolean LJJIII(WebView webView, WebResourceRequest webResourceRequest) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "shouldOverrideUrlLoading");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJJ = ((C0W8P) abstractC822490W8eLIZIZ).LJJ(webView, webResourceRequest);
            c0wb1.get().LIZ();
            return zLJJ;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    public final boolean LJJIIJ(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "shouldOverrideUrlLoading");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJJI = ((C0W8P) abstractC822490W8eLIZIZ).LJJI(webView, str);
            c0wb1.get().LIZ();
            return zLJJI;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onLoadResource");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJFF(webView, str);
            c0wb1.get().LIZ();
            return;
        }
        super.onLoadResource(webView, str);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onPageCommitVisible");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJI(webView, str);
            c0wb1.get().LIZ();
            return;
        }
        super.onPageCommitVisible(webView, str);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onPageFinished");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJII(webView, str);
            c0wb1.get().LIZ();
            return;
        }
        LIZJ(this, webView, str);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedClientCertRequest");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIIIZ(webView, clientCertRequest);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onRenderProcessGone");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIILLIIL(webView, renderProcessGoneDetail);
            c0wb1.get().LIZ();
            return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient, X.C0W8M
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onUnhandledKeyEvent");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).onUnhandledKeyEvent(webView, keyEvent);
            c0wb1.get().LIZ();
            return;
        }
        super.onUnhandledKeyEvent(webView, keyEvent);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "shouldOverrideKeyEvent");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIL = ((C0W8P) abstractC822490W8eLIZIZ).LJIL(webView, keyEvent);
            c0wb1.get().LIZ();
            return zLJIL;
        }
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LJJIIZ(this, webView, str);
        }
        if (LJJIIZ(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.webx.co.we.cli.WebViewContainerClient", "com_bytedance_webx_core_webview_client_WebViewContainerClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LJJIFFI(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return LJJIFFI(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LJJIII(webView, webResourceRequest);
        }
        IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
        Uri url = webResourceRequest.getUrl();
        if (url != null) {
            string = url.toString();
        } else {
            string = null;
        }
        boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView, string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0W8O.class.getCanonicalName());
        sb.append("@");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" originUrl: ");
        sb2.append(url);
        StringBuilderCache.release(sb2);
        if (!zShouldOverrideUrlLoading) {
            if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
                return true;
            }
            return LJJIII(webView, webResourceRequest);
        }
        return true;
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LJJII(webView, str);
        }
        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
            return interceptContextOnShouldInterceptRequestUrl.getResponse();
        }
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
            throw interceptContextOnShouldInterceptRequestUrl.getException();
        }
        return LJJII(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
    }

    public final void LJ(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
    }

    public final void LJFF(WebView webView, Message message, Message message2) {
        super.onFormResubmission(webView, message, message2);
    }

    public final void LJIIJ(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    public final void LJIIL(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    public final void LJIILJJIL(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    public final void LJIIZILJ(WebView webView, float f, float f2) {
        super.onScaleChanged(webView, f, f2);
    }

    public final void LJIJ(WebView webView, Message message, Message message2) {
        super.onTooManyRedirects(webView, message, message2);
    }

    public static void LIZJ(C0W8K c0w8k, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
    }

    public static boolean LJJIIJZLJL(C0W8O c0w8o, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return c0w8o.LJJIIJ(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return c0w8o.LJJIIJ(webView, str);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "doUpdateVisitedHistory");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LIZLLL(webView, str, z);
            c0wb1.get().LIZ();
            return;
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onFormResubmission(WebView webView, Message message, Message message2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onFormResubmission");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJ(webView, message, message2);
            c0wb1.get().LIZ();
            return;
        }
        super.onFormResubmission(webView, message, message2);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onPageStarted");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIIIIZZ(webView, str, bitmap);
            c0wb1.get().LIZ();
            return;
        }
        LIZLLL(this, webView, str, bitmap);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedHttpError");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIILIIL(webView, webResourceRequest, webResourceResponse);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedSslError");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIILL(webView, sslErrorHandler, sslError);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onScaleChanged(WebView webView, float f, float f2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onScaleChanged");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIJ(webView, f, f2);
            c0wb1.get().LIZ();
            return;
        }
        super.onScaleChanged(webView, f, f2);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onTooManyRedirects");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIJI(webView, message, message2);
            c0wb1.get().LIZ();
            return;
        }
        super.onTooManyRedirects(webView, message, message2);
    }

    public static boolean LJJIIZ(C0W8O c0w8o, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LJJIIJZLJL(c0w8o, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0w8o.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c0w8o.hashCode());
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
        return LJJIIJZLJL(c0w8o, webView, str);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedError");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIIJJI(webView, webResourceRequest, webResourceError);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    public final void LJIIIZ(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }

    public final void LJIIJJI(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    public final void LJIILIIL(WebView webView, String str, String str2, String str3) {
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }

    public final void LJIILLIIL(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }

    public static void LIZLLL(C0W8K c0w8k, WebView webView, String str, Bitmap bitmap) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedError");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIIJ(webView, i, str, str2);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedHttpAuthRequest");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIIL(webView, httpAuthHandler, str, str2);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedLoginRequest");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIILJJIL(webView, str, str2, str3);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // X.C0W8K, android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onSafeBrowsingHit");
        if (abstractC822490W8eLIZIZ instanceof C0W8P) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((C0W8P) abstractC822490W8eLIZIZ).LJIIZILJ(webView, webResourceRequest, i, safeBrowsingResponse);
            c0wb1.get().LIZ();
            return;
        }
        super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }
}
