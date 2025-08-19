package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IRenderProcessGoneDetail;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ptf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1533400ptf extends BulletWebViewClient {
    public final IBulletBusiness b;

    public void LJ(JSONObject data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
    }

    public final SSWebView LIZLLL(WebView webView) {
        try {
            Intrinsics.checkNotNull(webView, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
            return (SSWebView) webView;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.com165", "gwev", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final boolean onRenderProcessGone(WebView webView, IRenderProcessGoneDetail iRenderProcessGoneDetail) {
        CrashlyticsWrapper.log("onRenderProcessGone");
        return true;
    }

    public C1533400ptf(ContextProviderFactory ctx, IBulletBusiness bulletBusiness) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.b = bulletBusiness;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        LJFF("", 0, str, true);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LIZJ(this, webView, str);
        }
        if (LIZJ(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.mod.ba.com165", "com_ss_android_ugc_aweme_bullet_module_base_CommonBizWebViewClientDelegate_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
            if (interfaceC1549190qJ8LIZ != null) {
                interfaceC1549190qJ8LIZ.onSsoUrlEvent(str);
            }
            return super.shouldInterceptRequest(webView, str);
        }
        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
            return interceptContextOnShouldInterceptRequestUrl.getResponse();
        }
        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
            throw interceptContextOnShouldInterceptRequestUrl.getException();
        }
        WebView webView2 = interceptContextOnShouldInterceptRequestUrl.getWebView();
        String request = interceptContextOnShouldInterceptRequestUrl.getRequest();
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ2 = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ2 != null) {
            interfaceC1549190qJ8LIZ2.onSsoUrlEvent(request);
        }
        return super.shouldInterceptRequest(webView2, request);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            interfaceC1549190qJ8LIZ.LJIILIIL(this, str);
        }
    }

    public final void LJI(String key, Object obj, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(key) && obj != null) {
            try {
                jSONObject.put(key, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.com165", "safpujkv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean LIZJ(C1533400ptf c1533400ptf, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            Activity activity = c1533400ptf.b.getActivity();
            C1549510qJe c1549510qJe = C1033090csi.LIZ;
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = c1549510qJe.LIZ();
            if (interfaceC1549190qJ8LIZ != null && interfaceC1549190qJ8LIZ.LJJJI(activity, str)) {
                return true;
            }
            IWebKitViewService iWebKitViewService = c1533400ptf.a;
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ2 = c1549510qJe.LIZ();
            if (interfaceC1549190qJ8LIZ2 != null) {
                interfaceC1549190qJ8LIZ2.LJIIZILJ(str);
            }
            if (iWebKitViewService != null && iWebKitViewService.invokeJavaMethod(str)) {
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1533400ptf.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c1533400ptf.hashCode());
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
        Activity activity2 = c1533400ptf.b.getActivity();
        C1549510qJe c1549510qJe2 = C1033090csi.LIZ;
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ3 = c1549510qJe2.LIZ();
        if (interfaceC1549190qJ8LIZ3 != null && interfaceC1549190qJ8LIZ3.LJJJI(activity2, str)) {
            return true;
        }
        IWebKitViewService iWebKitViewService2 = c1533400ptf.a;
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ4 = c1549510qJe2.LIZ();
        if (interfaceC1549190qJ8LIZ4 != null) {
            interfaceC1549190qJ8LIZ4.LJIIZILJ(str);
        }
        if (iWebKitViewService2 != null && iWebKitViewService2.invokeJavaMethod(str)) {
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ec  */
    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceivedError(android.webkit.WebView r11, com.bytedance.ies.bullet.service.base.web.IWebResourceRequest r12, com.bytedance.ies.bullet.service.base.web.IWebResourceError r13) {
        /*
            r10 = this;
            r6 = 1
            r5 = 0
            if (r12 == 0) goto Lf9
            boolean r0 = r12.isForMainFrame()
            if (r0 != r6) goto Lf9
            r0 = 1
        Lb:
            r4 = 0
            r3 = 2
            java.lang.String r2 = "favicon.ico"
            if (r0 != 0) goto L25
            if (r12 == 0) goto L89
            android.net.Uri r0 = r12.getUrl()
            if (r0 == 0) goto L71
            java.lang.String r0 = r0.getPath()
            if (r0 == 0) goto L71
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r0, r2, r5, r3, r4)
            if (r0 != 0) goto L71
        L25:
            android.net.Uri r0 = r12.getUrl()
            if (r0 == 0) goto L31
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L33
        L31:
            java.lang.String r1 = "null"
        L33:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "m.mwee.cn"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r5, r3, r4)
            if (r0 != r6) goto L71
            java.lang.String r0 = "dyBook"
            boolean r9 = kotlin.text.StringsKt.contains$default(r1, r0, r5, r3, r4)
            java.lang.String r0 = "dyQueue"
            boolean r8 = kotlin.text.StringsKt.contains$default(r1, r0, r5, r3, r4)
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r7 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()
            java.lang.String r1 = "service"
            java.lang.String r0 = "poi_service"
            r7.addValuePair(r1, r0)
            java.lang.String r1 = "provider_name"
            java.lang.String r0 = "meiwei"
            r7.addValuePair(r1, r0)
            if (r9 == 0) goto Lef
            java.lang.String r1 = "reserve"
        L63:
            java.lang.String r0 = "page_type"
            r7.addValuePair(r0, r1)
            org.json.JSONObject r1 = r7.build()
            java.lang.String r0 = "service_monitor"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorCommonLog(r0, r1)
        L71:
            boolean r0 = r12.isForMainFrame()
            if (r0 != 0) goto L89
            android.net.Uri r0 = r12.getUrl()
            if (r0 == 0) goto Lab
            java.lang.String r0 = r0.getPath()
            if (r0 == 0) goto Lab
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r0, r2, r5, r3, r4)
            if (r0 != r6) goto Lab
        L89:
            if (r13 == 0) goto Lec
        L8b:
            int r0 = r13.getErrorCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.CharSequence r0 = r13.getDescription()
            if (r0 == 0) goto Led
            java.lang.String r1 = r0.toString()
        L9d:
            if (r12 == 0) goto La3
            android.net.Uri r4 = r12.getUrl()
        La3:
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r10.LJFF(r1, r2, r0, r5)
            return
        Lab:
            if (r13 == 0) goto Lec
            int r6 = r13.getErrorCode()
            android.net.Uri r0 = r12.getUrl()
            if (r0 == 0) goto Lea
            java.lang.String r3 = r0.getHost()
        Lbb:
            android.net.Uri r0 = r12.getUrl()
            if (r0 == 0) goto Le8
            java.lang.String r1 = r0.getPath()
        Lc5:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "host"
            r10.LJI(r0, r3, r2)
            java.lang.String r0 = "path"
            r10.LJI(r0, r1, r2)
            java.lang.String r0 = "statusCode"
            r10.LJI(r0, r4, r2)
            java.lang.String r1 = "errorCode"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r10.LJI(r1, r0, r2)
            java.lang.String r0 = "aweme_webview_assets_error"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r0, r5, r2)
            goto L8b
        Le8:
            r1 = r4
            goto Lc5
        Lea:
            r3 = r4
            goto Lbb
        Lec:
            r2 = r4
        Led:
            r1 = r4
            goto L9d
        Lef:
            if (r8 == 0) goto Lf5
            java.lang.String r1 = "queue"
            goto L63
        Lf5:
            java.lang.String r1 = ""
            goto L63
        Lf9:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1533400ptf.onReceivedError(android.webkit.WebView, com.bytedance.ies.bullet.service.base.web.IWebResourceRequest, com.bytedance.ies.bullet.service.base.web.IWebResourceError):void");
    }

    public final void LJFF(String str, Integer num, String str2, boolean z) {
        JSONObject jSONObject = new JSONObject();
        LJI("errorCode", num, jSONObject);
        if (!TextUtils.isEmpty(str)) {
            LJI("errorDesc", str, jSONObject);
        }
        if (!TextUtils.isEmpty(str2)) {
            Uri uri = Uri.parse(str2);
            LJI("url", str2, jSONObject);
            LJI("host", uri.getHost(), jSONObject);
            LJI(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath(), jSONObject);
        }
        LJI("container_type", "bullet", jSONObject);
        LJ(jSONObject, z);
        TerminalMonitor.monitorStatusRate("aweme_webview_open_error_rate", !z ? 1 : 0, jSONObject);
    }
}
