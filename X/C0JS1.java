package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.minigame.merge.miniapp.util.WebviewSchemaUtil;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JS1, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JS1 extends C0JS4 {
    public C0JQ0 LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final /* synthetic */ C495790JPq LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JS1(C495790JPq c495790JPq, C484670Iso c484670Iso) {
        super(c484670Iso);
        this.LJFF = c495790JPq;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LIZJ(this, webView, str);
        }
        if (LIZJ(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.com3.na.nat15", "com_minigame_merge_miniapp_component_nativeview_NativeWebView$ComponentWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LIZ(WebView webView, String str) {
        C495810JPs c495810JPs;
        AppBrandLogger.d("tmg_NativeWebView", "shouldOverrideUrlLoading ", str);
        C495790JPq c495790JPq = this.LJFF;
        c495790JPq.getClass();
        if (C495790JPq.LIZ(str) || (c495810JPs = c495790JPq.j) == null || !c495810JPs.LIZ(str, false)) {
            C495790JPq c495790JPq2 = this.LJFF;
            Context context = webView.getContext();
            c495790JPq2.getClass();
            if (!((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).interceptOpenWebUrl(context, str)) {
                if (C495790JPq.LIZIZ(str) || TextUtils.isEmpty(str)) {
                    return false;
                }
                this.LJFF.k.getService(WebviewSchemaUtil.class);
                if ("about".equals(WebviewSchemaUtil.getSchema(str))) {
                    return false;
                }
                "about:blank".equals(str);
                return false;
            }
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return super.shouldInterceptRequest(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) throws JSONException, IOException {
        C0JQ0 c0jq0;
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
        if (str != null && !str.startsWith("file:///android_asset/err-page.html") && webView.getProgress() == 100 && (c0jq0 = this.LIZIZ) != null) {
            C495820JPt c495820JPt = (C495820JPt) c0jq0;
            c495820JPt.LIZ.getClass();
            if (!C495790JPq.LIZ(str)) {
                c495820JPt.LIZ(str, "onWebViewFinishLoad");
            }
            CookieManager.getInstance().flush();
        }
        this.LIZLLL = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "javascript: window.__ttjsenv__='microapp';console.log(__ttjsenv__);");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.isRenderInBrowser=");
        sb.append(false);
        sb.append(";");
        webView.evaluateJavascript(StringBuilderCache.release(sb), null);
        if (this.LJFF.j != null && !C495790JPq.LIZ(str)) {
            C495810JPs c495810JPs = this.LJFF.j;
            if (c495810JPs.LIZIZ()) {
                if (C495810JPs.LJFF == null) {
                    AppBrandLogger.i("WebViewDomainInterceptor", "check script is null load from assets");
                    c495810JPs.LIZIZ.getContext().getApplicationContext();
                    String str2 = "";
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(ResUtils.getResources().getAssets().open("check-i-frame.js")));
                        String str3 = "";
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            str3 = str3 + line;
                        }
                        str2 = str3;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.ass11", "gfass", "java/lang/Exception", ProfileManager.VERSION);
                        AppBrandLogger.stacktrace(6, "AssetsIoUtil", e.getStackTrace());
                    }
                    C495810JPs.LJFF = str2;
                }
                String str4 = C495810JPs.LJFF;
                if (str4 != null) {
                    c495810JPs.LIZIZ.evaluateJavascript(str4, new ValueCallback() { // from class: X.0JRw
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("eval check iFrame script result:");
                            sb2.append((String) obj);
                            AppBrandLogger.i("WebViewDomainInterceptor", StringBuilderCache.release(sb2));
                        }
                    });
                }
            }
        }
        AppBrandLogger.d("tmg_NativeWebView", "onPageFinished url ", str);
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        AppBrandLogger.d("tmg_NativeWebView", "doUpdateVisitedHistory ", str);
        super.doUpdateVisitedHistory(webView, str, z);
        if (this.LJ) {
            webView.clearHistory();
            this.LJ = false;
        }
    }

    public static boolean LIZIZ(C0JS1 c0js1, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return c0js1.LIZ(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return c0js1.LIZ(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) throws JSONException, IOException {
        C0JQ0 c0jq0;
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
        AppBrandLogger.d("tmg_NativeWebView", "onPageStarted url ", str);
        if (str != null && !str.startsWith("file:///android_asset/err-page.html") && (c0jq0 = this.LIZIZ) != null) {
            ((C495820JPt) c0jq0).LIZ(str, "onWebViewStartLoad");
        }
    }

    public static boolean LIZJ(C0JS1 c0js1, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZIZ(c0js1, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0js1.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c0js1.hashCode());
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
        return LIZIZ(c0js1, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
        AppBrandLogger.d("tmg_NativeWebView", "onReceivedHttpError WebResourceRequest  ", webResourceRequest.getUrl().toString(), " ", Integer.valueOf(webResourceResponse.getStatusCode()), " ", Boolean.valueOf(webResourceRequest.isForMainFrame()));
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            BdpAppContext bdpAppContext = this.LJFF.k;
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 3000);
            JSONObject jSONObjectLIZ = c477550IhK.LIZ();
            C477550IhK c477550IhK2 = new C477550IhK();
            ((ArrayMap) c477550IhK2.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, webResourceResponse.getEncoding());
            ((ArrayMap) c477550IhK2.LIZIZ).put("url", webResourceRequest.getUrl().toString());
            ((ArrayMap) c477550IhK2.LIZIZ).put("code", Integer.valueOf(webResourceResponse.getStatusCode()));
            C486640Ivz.LIZ(bdpAppContext, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException, IOException {
        C0JQ0 c0jq0;
        if (str2 != null && !str2.startsWith("file:///android_asset/err-page.html") && (c0jq0 = this.LIZIZ) != null) {
            ((C495820JPt) c0jq0).LIZ(str2, "onWebViewError");
        }
        if (!this.LIZLLL) {
            this.LIZJ = str2;
            webView.stopLoading();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file:///android_asset/err-page.html?language=");
            sb.append(DevicesUtil.getLanguage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat15", "orec3er", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "tmg_NativeWebView", e.getStackTrace());
            }
            try {
                jSONObject.put("code", i);
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.com3.na.nat15", "orec3er", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "tmg_NativeWebView", e2.getStackTrace());
            }
            AppBrandLogger.d("tmg_NativeWebView", "onReceivedError WebResourceRequest  ", str2, " ", str, " ", Integer.valueOf(i));
            BdpAppContext bdpAppContext = this.LJFF.k;
            C477550IhK c477550IhK = new C477550IhK(jSONObject);
            ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 3000);
            C486640Ivz.LIZ(bdpAppContext, null, "mp_start_error", c477550IhK.LIZ(), null, null);
        }
    }
}
