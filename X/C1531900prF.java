package X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.network.CookieMonitor;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.net.URISyntaxException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0prF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531900prF extends BulletWebViewClient {
    public final ContextProviderFactory b;
    public final BulletWebViewClient c;
    public final C19577511bu d;
    public C1531940prJ e;

    public final String LJFF() {
        Object string;
        BaseBundle baseBundle = (BaseBundle) this.b.provideInstance(Bundle.class);
        Object obj = null;
        if (baseBundle == null) {
            string = null;
        } else {
            try {
                string = baseBundle.getString("sqr_id");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.def4", "gsec1bizmar", "java/lang/Throwable", ProfileManager.VERSION);
                string = ResultKt.createFailure(th);
                Result.m1866constructorimpl(string);
            }
        }
        Result.m1866constructorimpl(string);
        if (!Result.m1872isFailureimpl(string)) {
            obj = string;
        }
        return (String) obj;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
    public final void LIZIZ(IWebKitViewService iWebKitViewService) {
        Uri currentUri;
        this.a = iWebKitViewService;
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            bulletWebViewClient.LIZIZ(iWebKitViewService);
        }
        IWebKitViewService iWebKitViewService2 = this.a;
        if (iWebKitViewService2 != null && (currentUri = iWebKitViewService2.getCurrentUri()) != null) {
            String string = currentUri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (NetworkUtils.LIZJ(string)) {
                this.e = new C1531940prJ(string);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(bulletWebViewClient, webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        CookieMonitor.checkCookie(str);
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            bulletWebViewClient.onLoadResource(webView, str);
        }
    }

    public C1531900prF(ContextProviderFactory providerFactory, BulletWebViewClient bulletWebViewClient) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.b = providerFactory;
        this.c = bulletWebViewClient;
        this.d = new C19577511bu();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            try {
                return bulletWebViewClient.shouldInterceptRequest(webView, iWebResourceRequest);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def4", "shointre", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldInterceptRequest(webView, iWebResourceRequest);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            try {
                return bulletWebViewClient.shouldOverrideUrlLoading(webView, iWebResourceRequest);
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def4", "shoovurloa", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        return super.shouldOverrideUrlLoading(webView, iWebResourceRequest);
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.def4", "com_ss_android_ugc_aweme_bullet_initialize_DefaultBulletWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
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

    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[EDGE_INSN: B:22:0x0065->B:23:0x0066 BREAK  A[LOOP:1: B:47:0x0125->B:159:?]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse LIZJ(android.webkit.WebView r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1531900prF.LIZJ(android.webkit.WebView, java.lang.String):android.webkit.WebResourceResponse");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0387 A[Catch: Exception -> 0x0393, TryCatch #11 {Exception -> 0x0393, blocks: (B:157:0x0375, B:159:0x0379, B:161:0x037f, B:164:0x0387, B:165:0x038b, B:156:0x0369), top: B:194:0x0369 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017d A[Catch: Exception -> 0x02d3, TRY_LEAVE, TryCatch #10 {Exception -> 0x02d3, blocks: (B:64:0x0173, B:67:0x017d), top: B:192:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c5 A[Catch: Exception -> 0x02cf, TryCatch #1 {Exception -> 0x02cf, blocks: (B:83:0x01ae, B:85:0x01c5, B:82:0x01a9, B:86:0x01f7), top: B:174:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f7 A[Catch: Exception -> 0x02cf, TryCatch #1 {Exception -> 0x02cf, blocks: (B:83:0x01ae, B:85:0x01c5, B:82:0x01a9, B:86:0x01f7), top: B:174:0x01a9 }] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.Context] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.webkit.WebView r40, java.lang.String r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1531900prF.LIZLLL(android.webkit.WebView, java.lang.String):boolean");
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            bulletWebViewClient.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            bulletWebViewClient.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            bulletWebViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(bulletWebViewClient, webView, str, bitmap);
        }
        String str2 = C1531920prH.LIZ;
        if (str2 != null) {
            C1531920prH.LIZ = null;
            if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && webView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("javascript:(function() { window.searchBoundingClientRectOfEnterElement = ");
                sb.append(str2);
                sb.append("; })();");
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb));
            }
        }
    }

    public static boolean LJ(C1531900prF c1531900prF, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return c1531900prF.LIZLLL(webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1531900prF.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c1531900prF.hashCode());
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
        return c1531900prF.LIZLLL(webView, str);
    }

    public final boolean LJII(WebView webView, String str, String str2) throws URISyntaxException {
        Intent uri;
        Uri data;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !Intrinsics.areEqual("intent", str2)) {
            return false;
        }
        String stringExtra = null;
        try {
            uri = Intent.parseUri(str, 1);
        } catch (URISyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def4", "honejuwint2", "java/net/URISyntaxException", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printLog("rawUrl " + str + " parse exception: " + e, LogLevel.W, "DefaultBulletWebViewClient");
            uri = null;
        }
        if (uri == null) {
            data = null;
        } else {
            data = uri.getData();
        }
        if (LJI(webView, data, false)) {
            return true;
        }
        if (uri != null) {
            stringExtra = uri.getStringExtra("browser_fallback_url");
        }
        if (TextUtils.isEmpty(stringExtra) || !LJI(webView, Uri.parse(stringExtra), true)) {
            return false;
        }
        return true;
    }

    public final boolean LJI(WebView webView, Uri uri, boolean z) {
        if (uri != null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!NetworkUtils.LIZJ(string)) {
                Context context = webView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!ToolUtils.isInstalledApp(context, new Intent("android.intent.action.VIEW", uri))) {
                    return false;
                }
                try {
                    AppBaseUtils.LIZLLL(webView.getContext(), string, webView.getUrl(), LJFF());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ini1.def4", "hint2ur", "java/lang/Exception", ProfileManager.VERSION);
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("action view ");
                    sb.append(string);
                    sb.append(" exception: ");
                    sb.append(e);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.W, "DefaultBulletWebViewClient");
                }
                BulletLogger.INSTANCE.printLog("filterUrl = " + string + " open scheme final", LogLevel.D, "DefaultBulletWebViewClient");
                return true;
            }
            if (z && NetworkUtils.LIZJ(string)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, string);
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            bulletWebViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        BulletWebViewClient bulletWebViewClient = this.c;
        if (bulletWebViewClient != null) {
            bulletWebViewClient.onReceivedError(webView, i, str, str2);
        }
    }
}
