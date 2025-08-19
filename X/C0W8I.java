package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.utils.YieldError;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0W8I, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W8I extends WebViewClient {
    public final Set<String> LIZ = new LinkedHashSet();
    public final CopyOnWriteArrayList<WebViewClient> LIZIZ = new CopyOnWriteArrayList<>();

    public final WebResourceResponse LIZ(WebView webView, WebResourceRequest webResourceRequest) {
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().shouldInterceptRequest(webView, webResourceRequest);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "com_bytedance_ies_android_loki_web_webview_WebViewClientDispatcher__shouldInterceptRequest$___twin___", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public final WebResourceResponse LIZIZ(WebView webView, String str) {
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().shouldInterceptRequest(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "com_bytedance_ies_android_loki_web_webview_WebViewClientDispatcher__shouldInterceptRequest$___twin___", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldInterceptRequest(webView, str);
    }

    public final boolean LIZJ(WebView webView, WebResourceRequest webResourceRequest) {
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().shouldOverrideUrlLoading(webView, webResourceRequest);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "com_bytedance_ies_android_loki_web_webview_WebViewClientDispatcher__shouldOverrideUrlLoading$___twin___", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    public final boolean LIZLLL(WebView webView, String str) {
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                return it.next().shouldOverrideUrlLoading(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "com_bytedance_ies_android_loki_web_webview_WebViewClientDispatcher__shouldOverrideUrlLoading$___twin___", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLoadResource(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "olores2", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        String url;
        super.onPageFinished(webView, str);
        if (webView != null && (url = webView.getUrl()) != null) {
            this.LIZ.add(url);
        }
        if (str != null) {
            this.LIZ.add(str);
        }
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onPageFinished(webView, str);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "opagfin2", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onRenderProcessGone(webView, renderProcessGoneDetail);
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "orenprgon", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LJFF(this, webView, str);
        }
        if (LJFF(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_web.we.web9", "com_bytedance_ies_android_loki_web_webview_WebViewClientDispatcher_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LIZ(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return LIZ(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZJ(webView, webResourceRequest);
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
        sb.append(C0W8I.class.getCanonicalName());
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
            return LIZJ(webView, webResourceRequest);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LIZIZ(webView, str);
        }
        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
            return interceptContextOnShouldInterceptRequestUrl.getResponse();
        }
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
            throw interceptContextOnShouldInterceptRequestUrl.getException();
        }
        return LIZIZ(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
    }

    public static boolean LJ(C0W8I c0w8i, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return c0w8i.LIZLLL(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return c0w8i.LIZLLL(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedError(webView, webResourceRequest, webResourceError);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "orec3er", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "orec3hter", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedSslError(webView, sslErrorHandler, sslError);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "orec3ssler", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
    }

    public static boolean LJFF(C0W8I c0w8i, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LJ(c0w8i, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0w8i.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c0w8i.hashCode());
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
        return LJ(c0w8i, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        String url;
        super.onPageStarted(webView, str, bitmap);
        Set<String> set = this.LIZ;
        if (set != null) {
            TypeIntrinsics.asMutableCollection(set).remove(str);
            Set<String> set2 = this.LIZ;
            if (webView != null) {
                url = webView.getUrl();
            } else {
                url = null;
            }
            if (set2 != null) {
                TypeIntrinsics.asMutableCollection(set2).remove(url);
                Iterator<WebViewClient> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onPageStarted(webView, str, bitmap);
                    } catch (YieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "opagsta7", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
                    }
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "orec3htaut1re", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        Iterator<WebViewClient> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onReceivedError(webView, i, str, str2);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web9", "orec3er", "com/bytedance/ies/android/loki_base/utils/YieldError", ProfileManager.VERSION);
            }
        }
    }
}
