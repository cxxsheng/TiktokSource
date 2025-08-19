package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IRenderProcessGoneDetail;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W89, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W89 extends C0W87 {
    public final List<BulletWebViewClient> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0W89(List<? extends BulletWebViewClient> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.b = delegates;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
    public final void LIZIZ(IWebKitViewService iWebKitViewService) {
        this.a = iWebKitViewService;
        for (BulletWebViewClient bulletWebViewClient : this.b) {
            if (bulletWebViewClient != null) {
                bulletWebViewClient.LIZIZ(iWebKitViewService);
            }
        }
    }

    @Override // X.C0W87
    public final void LIZJ(String str) {
        C0W87 c0w87;
        for (BulletWebViewClient bulletWebViewClient : this.b) {
            try {
                Unit unit = null;
                if ((bulletWebViewClient instanceof C0W87) && (c0w87 = (C0W87) bulletWebViewClient) != null) {
                    c0w87.LIZJ(str);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "ourintwappins2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Unit unit;
        for (WebViewClient webViewClient : this.b) {
            if (webViewClient == null) {
                unit = null;
            } else {
                try {
                    webViewClient.onLoadResource(webView, str);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "olores2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Unit unit;
        for (WebViewClient webViewClient : this.b) {
            if (webViewClient == null) {
                unit = null;
            } else {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(webViewClient, webView, str);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "opagfin2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LJII(this, webView, str);
        }
        if (LJII(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "com_ss_android_ugc_aweme_ad_hybrid_impl_wrapper_WebViewClientDelegateWrapper_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final WebResourceResponse LIZLLL(WebView webView, WebResourceRequest webResourceRequest) {
        Object objShouldInterceptRequest;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            Object obj = null;
            if (webViewClientDelegate == null) {
                objShouldInterceptRequest = null;
            } else {
                try {
                    objShouldInterceptRequest = webViewClientDelegate.shouldInterceptRequest(webView, webResourceRequest);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "com_ss_android_ugc_aweme_ad_hybrid_impl_wrapper_WebViewClientDelegateWrapper__shouldInterceptRequest$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    objShouldInterceptRequest = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objShouldInterceptRequest);
                }
            }
            Result.m1866constructorimpl(objShouldInterceptRequest);
            if (!Result.m1872isFailureimpl(objShouldInterceptRequest)) {
                obj = objShouldInterceptRequest;
            }
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            if (webResourceResponse != null) {
                return webResourceResponse;
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public final WebResourceResponse LJ(WebView webView, String str) {
        Object objShouldInterceptRequest;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            Object obj = null;
            if (webViewClientDelegate == null) {
                objShouldInterceptRequest = null;
            } else {
                try {
                    objShouldInterceptRequest = webViewClientDelegate.shouldInterceptRequest(webView, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "com_ss_android_ugc_aweme_ad_hybrid_impl_wrapper_WebViewClientDelegateWrapper__shouldInterceptRequest$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    objShouldInterceptRequest = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objShouldInterceptRequest);
                }
            }
            Result.m1866constructorimpl(objShouldInterceptRequest);
            if (!Result.m1872isFailureimpl(objShouldInterceptRequest)) {
                obj = objShouldInterceptRequest;
            }
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            if (webResourceResponse != null) {
                return webResourceResponse;
            }
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public final boolean LJFF(WebView webView, WebResourceRequest webResourceRequest) {
        boolean zShouldOverrideUrlLoading;
        Object objCreateFailure;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                zShouldOverrideUrlLoading = false;
            } else {
                try {
                    zShouldOverrideUrlLoading = webViewClientDelegate.shouldOverrideUrlLoading(webView, webResourceRequest);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "com_ss_android_ugc_aweme_ad_hybrid_impl_wrapper_WebViewClientDelegateWrapper__shouldOverrideUrlLoading$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            objCreateFailure = Boolean.valueOf(zShouldOverrideUrlLoading);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    public final boolean LJI(WebView webView, String str) {
        boolean zShouldOverrideUrlLoading;
        Object objCreateFailure;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                zShouldOverrideUrlLoading = false;
            } else {
                try {
                    zShouldOverrideUrlLoading = webViewClientDelegate.shouldOverrideUrlLoading(webView, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "com_ss_android_ugc_aweme_ad_hybrid_impl_wrapper_WebViewClientDelegateWrapper__shouldOverrideUrlLoading$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            objCreateFailure = Boolean.valueOf(zShouldOverrideUrlLoading);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final boolean onRenderProcessGone(WebView webView, IRenderProcessGoneDetail iRenderProcessGoneDetail) {
        boolean zOnRenderProcessGone;
        Object objCreateFailure;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                zOnRenderProcessGone = false;
            } else {
                try {
                    zOnRenderProcessGone = webViewClientDelegate.onRenderProcessGone(webView, iRenderProcessGoneDetail);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orenprgon", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            objCreateFailure = Boolean.valueOf(zOnRenderProcessGone);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return super.onRenderProcessGone(webView, iRenderProcessGoneDetail);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LIZLLL(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return LIZLLL(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        boolean zShouldOverrideKeyEvent;
        Object objCreateFailure;
        for (WebViewClient webViewClient : this.b) {
            if (webViewClient == null) {
                zShouldOverrideKeyEvent = false;
            } else {
                try {
                    zShouldOverrideKeyEvent = webViewClient.shouldOverrideKeyEvent(webView, keyEvent);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "shoovke", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            objCreateFailure = Boolean.valueOf(zShouldOverrideKeyEvent);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LJFF(webView, webResourceRequest);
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
        sb.append(C0W89.class.getCanonicalName());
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
            return LJFF(webView, webResourceRequest);
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean zOnRenderProcessGone;
        Object objCreateFailure;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                zOnRenderProcessGone = false;
            } else {
                try {
                    zOnRenderProcessGone = webViewClientDelegate.onRenderProcessGone(webView, renderProcessGoneDetail);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orenprgon", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            objCreateFailure = Boolean.valueOf(zOnRenderProcessGone);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LJ(webView, str);
        }
        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
            return interceptContextOnShouldInterceptRequestUrl.getResponse();
        }
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
            throw interceptContextOnShouldInterceptRequestUrl.getException();
        }
        return LJ(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
        boolean zShouldOverrideUrlLoading;
        Object objCreateFailure;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                zShouldOverrideUrlLoading = false;
            } else {
                try {
                    zShouldOverrideUrlLoading = webViewClientDelegate.shouldOverrideUrlLoading(webView, iWebResourceRequest);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "shoovurloa", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            objCreateFailure = Boolean.valueOf(zShouldOverrideUrlLoading);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, iWebResourceRequest);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
        Object objShouldInterceptRequest;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            Object obj = null;
            if (webViewClientDelegate == null) {
                objShouldInterceptRequest = null;
            } else {
                try {
                    objShouldInterceptRequest = webViewClientDelegate.shouldInterceptRequest(webView, iWebResourceRequest);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "shointre", "java/lang/Throwable", ProfileManager.VERSION);
                    objShouldInterceptRequest = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objShouldInterceptRequest);
                }
            }
            Result.m1866constructorimpl(objShouldInterceptRequest);
            if (!Result.m1872isFailureimpl(objShouldInterceptRequest)) {
                obj = objShouldInterceptRequest;
            }
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            if (webResourceResponse != null) {
                return webResourceResponse;
            }
        }
        return super.shouldInterceptRequest(webView, iWebResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Unit unit;
        for (WebViewClient webViewClient : this.b) {
            if (webViewClient == null) {
                unit = null;
            } else {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(webViewClient, webView, str, bitmap);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "opagsta7", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Unit unit;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                unit = null;
            } else {
                try {
                    webViewClientDelegate.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orec3hter", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Unit unit;
        for (WebViewClient webViewClient : this.b) {
            if (webViewClient == null) {
                unit = null;
            } else {
                try {
                    webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orec3ssler", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    public static boolean LJII(C0W89 c0w89, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return c0w89.LJI(webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0w89.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c0w89.hashCode());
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
        return c0w89.LJI(webView, str);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
        Unit unit;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                unit = null;
            } else {
                try {
                    webViewClientDelegate.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
        Unit unit;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                unit = null;
            } else {
                try {
                    webViewClientDelegate.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orec3hter", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Unit unit;
        for (WebViewClientDelegate webViewClientDelegate : this.b) {
            if (webViewClientDelegate == null) {
                unit = null;
            } else {
                try {
                    webViewClientDelegate.onReceivedError(webView, webResourceRequest, webResourceError);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        Unit unit;
        for (WebViewClient webViewClient : this.b) {
            if (webViewClient == null) {
                unit = null;
            } else {
                try {
                    webViewClient.onReceivedError(webView, i, str, str2);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        Unit unit;
        for (WebViewClient webViewClient : this.b) {
            if (webViewClient == null) {
                unit = null;
            } else {
                try {
                    webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.web6", "orec3htaut1re", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }
}
