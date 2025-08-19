package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0phH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525720phH extends WebViewClient {
    public final C1157070g6g LIZ;
    public final Context LIZIZ;
    public final InterfaceC1151850fyG LIZJ;
    public C1157710g7i LIZLLL;
    public String LJ;

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C1157710g7i c1157710g7i = this.LIZLLL;
        if (c1157710g7i != null) {
            c1157710g7i.LJIIJJI(str);
        }
        InterfaceC1151850fyG interfaceC1151850fyG = this.LIZJ;
        if (interfaceC1151850fyG != null) {
            interfaceC1151850fyG.Qq();
        }
    }

    public final WebResourceResponse LIZIZ(WebView webView, String str) throws JSONException {
        WebResourceResponse webResourceResponseShouldInterceptRequest;
        String str2;
        InterfaceC1156210g5I geckoClient;
        C1156280g5P c1156280g5P = C1156280g5P.b;
        String defaultGeckoKey = c1156280g5P.getDefaultGeckoKey();
        if (!TextUtils.isEmpty(defaultGeckoKey) && (geckoClient = c1156280g5P.getGeckoClient(defaultGeckoKey)) != null && (webResourceResponseShouldInterceptRequest = geckoClient.shouldInterceptRequest(webView, str)) != null) {
            str2 = "gecko";
        } else {
            webResourceResponseShouldInterceptRequest = LuckyCatConfigManager.getInstance().shouldInterceptRequest(webView, str);
            if (webResourceResponseShouldInterceptRequest != null) {
                str2 = "gecko_host";
            } else {
                webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, str);
                if (webResourceResponseShouldInterceptRequest != null) {
                    str2 = "cdn";
                } else {
                    str2 = "none";
                }
            }
        }
        C1157710g7i c1157710g7i = this.LIZLLL;
        if (c1157710g7i != null) {
            c1157710g7i.LJIJJ(str2, str, this.LJ);
        }
        return webResourceResponseShouldInterceptRequest;
    }

    @Override // android.webkit.WebViewClient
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
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.LuckyCatWebViewClient", "com_bytedance_ug_sdk_luckycat_impl_browser_webview_LuckyCatWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final WebResourceResponse LIZ(WebView webView, WebResourceRequest webResourceRequest) throws JSONException {
        String str;
        InterfaceC1156210g5I geckoClient;
        String string = webResourceRequest.getUrl().toString();
        C1156280g5P c1156280g5P = C1156280g5P.b;
        String defaultGeckoKey = c1156280g5P.getDefaultGeckoKey();
        WebResourceResponse webResourceResponseShouldInterceptRequest = null;
        if (!TextUtils.isEmpty(defaultGeckoKey) && (geckoClient = c1156280g5P.getGeckoClient(defaultGeckoKey)) != null) {
            webResourceResponseShouldInterceptRequest = geckoClient.shouldInterceptRequest(webView, string);
        }
        boolean z = true;
        if (webResourceResponseShouldInterceptRequest != null) {
            str = "gecko";
        } else {
            webResourceResponseShouldInterceptRequest = LuckyCatConfigManager.getInstance().shouldInterceptRequest(webView, webResourceRequest);
            if (webResourceResponseShouldInterceptRequest != null) {
                str = "gecko_host";
            } else {
                webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
                str = "";
                z = false;
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "cdn";
        }
        C1157710g7i c1157710g7i = this.LIZLLL;
        if (c1157710g7i != null && z) {
            c1157710g7i.LJIJJ(str, string, this.LJ);
        }
        return webResourceResponseShouldInterceptRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onRenderProcessGone(android.webkit.WebView r6, android.webkit.RenderProcessGoneDetail r7) {
        /*
            r5 = this;
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            int r4 = r0.getRenderProcessGoneMode()
            boolean r3 = com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK.isAppForeground()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "process gone mode : "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r0 = " is foreground : "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "LuckyCatWebViewClient"
            X.C1160410gC4.LIZJ(r0, r1)
            r2 = 1
            if (r4 == 0) goto L42
            if (r4 != r2) goto L33
            boolean r0 = com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK.isAppForeground()
            if (r0 == 0) goto L41
            goto L42
        L33:
            r0 = 2
            if (r4 == r0) goto L41
            r0 = 3
            if (r4 != r0) goto L42
            X.0fyG r0 = r5.LIZJ
            if (r0 == 0) goto L42
            r0.resetWebView()
            goto L42
        L41:
            r2 = 0
        L42:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5c
            r1.<init>()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "luckycat_mode"
            r1.put(r0, r4)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "luckycat_is_foreground"
            r1.put(r0, r3)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "luckycat_result"
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = "ug_sdk_luckycat_webview_on_received_terminate"
            X.C1156380g5Z.onAppLogEvent(r0, r1)     // Catch: java.lang.Throwable -> L5c
            goto L6b
        L5c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.lu.im.bro1.we.LuckyCatWebViewClient"
            java.lang.String r0 = "orenprgon"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r4.getMessage()
        L6b:
            boolean r0 = com.example.webviewclient_hook_library.WebViewClientUtils.insertActionInMethod(r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1525720phH.onRenderProcessGone(android.webkit.WebView, android.webkit.RenderProcessGoneDetail):boolean");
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

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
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
        sb.append(C1525720phH.class.getCanonicalName());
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
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        return true;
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

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ(WebView webView, String str) {
        boolean z;
        boolean zLIZ = true;
        if (LuckyCatConfigManager.getInstance().isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url : ");
            sb.append(str);
            sb.append("  is main thread : ");
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
        }
        C1157070g6g c1157070g6g = this.LIZ;
        if (c1157070g6g != null && !TextUtils.isEmpty(str) && c1157070g6g.LIZLLL != null) {
            Uri uri = Uri.parse(str);
            String lowerCase = uri.getScheme().toLowerCase();
            if (!"about".equals(lowerCase) && (("bytedance".equals(lowerCase) && "log_event_v3".equals(uri.getHost())) || ((!"http".equals(lowerCase) && !"https".equals(lowerCase)) || JsBridgeManager.INSTANCE.canHandleUrl(str)))) {
                C1157070g6g c1157070g6g2 = this.LIZ;
                Context context = this.LIZIZ;
                c1157070g6g2.getClass();
                if (!TextUtils.isEmpty(str) && c1157070g6g2.LIZLLL != null) {
                    Uri uri2 = Uri.parse(str);
                    String lowerCase2 = uri2.getScheme().toLowerCase();
                    if (!TextUtils.isEmpty(lowerCase2) && !"about".equals(lowerCase2)) {
                        if ("bytedance".equals(lowerCase2)) {
                            try {
                                if ("log_event_v3".equals(uri2.getHost())) {
                                    c1157070g6g2.LIZLLL.getClass();
                                    zLIZ = C1151490fxg.LIZ(str);
                                    return zLIZ;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatBridgeAdapter", "handleUrl", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        if (!"http".equals(lowerCase2) && !"https".equals(lowerCase2)) {
                            LuckyCatConfigManager.getInstance().openSchema(context, str, "jsb");
                            return zLIZ;
                        }
                        return JsBridgeManager.INSTANCE.delegateMessage(webView, str);
                    }
                    return false;
                }
                return false;
            }
        }
        if (webView instanceof InterfaceC1525820phR) {
            InterfaceC1525820phR interfaceC1525820phR = (InterfaceC1525820phR) webView;
            if (interfaceC1525820phR.LIZJ()) {
                interfaceC1525820phR.LIZIZ(str);
                return false;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public C1525720phH(FragmentActivity fragmentActivity, C1157070g6g c1157070g6g, InterfaceC1151850fyG interfaceC1151850fyG) {
        this.LIZ = c1157070g6g;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = interfaceC1151850fyG;
    }

    public static boolean LIZLLL(C1525720phH c1525720phH, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return c1525720phH.LIZJ(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return c1525720phH.LIZJ(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C1157710g7i c1157710g7i = this.LIZLLL;
        if (c1157710g7i != null) {
            c1157710g7i.LJIILJJIL(str);
        }
        InterfaceC1151850fyG interfaceC1151850fyG = this.LIZJ;
        if (interfaceC1151850fyG != null) {
            interfaceC1151850fyG.n6();
        }
        WeakReference weakReference = new WeakReference(this.LIZLLL);
        WeakReference weakReference2 = new WeakReference(webView);
        InterfaceC1157170g6q interfaceC1157170g6q = (InterfaceC1157170g6q) UgServiceMgr.get(InterfaceC1157170g6q.class);
        if (interfaceC1157170g6q != null) {
            interfaceC1157170g6q.injectDataIntoWebView(webView, str, new C1157230g6w(weakReference, webView, weakReference2));
        }
    }

    public static boolean LJ(C1525720phH c1525720phH, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZLLL(c1525720phH, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1525720phH.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c1525720phH.hashCode());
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
        return LIZLLL(c1525720phH, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) throws JSONException {
        int errorCode;
        String string;
        JSONObject jSONObject;
        C1157710g7i c1157710g7i = this.LIZLLL;
        if (c1157710g7i != null) {
            c1157710g7i.getClass();
            LuckyCatConfigManager.getInstance().onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceError != null) {
                errorCode = webResourceError.getErrorCode();
                string = webResourceError.getDescription().toString();
            } else {
                errorCode = -1;
                string = "empty";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug_sdk_luckycat_webview_on_received_error;error_code: ");
            sb.append(errorCode);
            sb.append(";error_msg:");
            sb.append(string);
            sb.append(";common_params:");
            sb.append(c1157710g7i.LJFF(c1157710g7i.c));
            C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
            try {
                jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1157710g7i.LJFF(c1157710g7i.c)));
            } catch (JSONException e) {
                e = e;
                jSONObject = null;
            }
            try {
                jSONObject.put("error_code", errorCode);
                jSONObject.put("error_msg", string);
            } catch (JSONException e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "orec3er", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_webview_on_received_error", jSONObject);
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_webview_on_received_error", jSONObject);
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
        Uri uri;
        int statusCode;
        JSONObject jSONObject;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        C1157710g7i c1157710g7i = this.LIZLLL;
        if (c1157710g7i != null) {
            c1157710g7i.getClass();
            LuckyCatConfigManager.getInstance().onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceResponse != null) {
                statusCode = webResourceResponse.getStatusCode();
            } else {
                statusCode = -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug_sdk_luckycat_webview_on_http_error_;error_code:");
            sb.append(statusCode);
            sb.append(";common_params:");
            sb.append(c1157710g7i.LJFF(c1157710g7i.c));
            C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
            try {
                jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1157710g7i.LJFF(c1157710g7i.c)));
            } catch (JSONException e) {
                e = e;
                jSONObject = null;
            }
            try {
                jSONObject.put("error_code", statusCode);
            } catch (JSONException e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "orec3hter", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_webview_on_http_error", jSONObject);
                if (webResourceRequest == null) {
                } else {
                    return;
                }
            }
            C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_webview_on_http_error", jSONObject);
        }
        if (webResourceRequest == null && webResourceResponse != null) {
            try {
                Uri url = webResourceRequest.getUrl();
                if (url != null && (uri = Uri.parse(this.LJ)) != null) {
                    String path = url.getPath();
                    String path2 = uri.getPath();
                    if (!TextUtils.isEmpty(path) && path.equals(path2)) {
                        int statusCode2 = webResourceResponse.getStatusCode();
                        InterfaceC1151850fyG interfaceC1151850fyG = this.LIZJ;
                        if (interfaceC1151850fyG != null) {
                            interfaceC1151850fyG.VR(webView, statusCode2, "http_error");
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.LuckyCatWebViewClient", "handleHttpError", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceivedSslError(android.webkit.WebView r7, android.webkit.SslErrorHandler r8, android.net.http.SslError r9) throws org.json.JSONException {
        /*
            r6 = this;
            X.0g7i r3 = r6.LIZLLL
            if (r3 == 0) goto L5f
            r3.getClass()
            if (r9 == 0) goto L37
            int r2 = r9.getPrimaryError()
        Ld:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ug_sdk_luckycat_webview_on_ssl_error_;error_code:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ";common_params:"
            r1.append(r0)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r3.c
            org.json.JSONObject r0 = r3.LJFF(r0)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "UG_SDK_LUCKYCAT_PAGE_HOOK_TAG"
            X.C1160410gC4.LIZJ(r0, r1)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r3.c
            org.json.JSONObject r0 = r3.LJFF(r0)
            goto L39
        L37:
            r2 = -1
            goto Ld
        L39:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L48
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> L48
            r5.<init>(r0)     // Catch: org.json.JSONException -> L48
            java.lang.String r0 = "error_code"
            r5.put(r0, r2)     // Catch: org.json.JSONException -> L4b
            goto L5a
        L48:
            r4 = move-exception
            r5 = 0
            goto L4c
        L4b:
            r4 = move-exception
        L4c:
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.lu.im.mo.LuckyCatEvent"
            java.lang.String r0 = "orec3ssler"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L5a:
            java.lang.String r0 = "ug_sdk_luckycat_webview_on_ssl_error"
            X.C1156380g5Z.onAppLogEvent(r0, r5)
        L5f:
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            int r1 = r0.getSSLErrorHandleMode()
            if (r1 != 0) goto L6d
            r8.proceed()
        L6c:
            return
        L6d:
            r0 = 1
            if (r1 != r0) goto L7c
            java.lang.String r0 = r6.LJ
            boolean r0 = com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils.LJFF(r0)
            if (r0 == 0) goto L83
            r8.proceed()
            return
        L7c:
            r0 = 2
            if (r1 != r0) goto L6c
            r8.cancel()
            return
        L83:
            r8.cancel()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1525720phH.onReceivedSslError(android.webkit.WebView, android.webkit.SslErrorHandler, android.net.http.SslError):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceivedError(android.webkit.WebView r7, int r8, java.lang.String r9, java.lang.String r10) throws org.json.JSONException {
        /*
            r6 = this;
            X.0g7i r2 = r6.LIZLLL
            if (r2 == 0) goto L6a
            r2.getClass()
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager r0 = com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager.getInstance()
            r0.onReceivedError(r7, r8, r9, r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ug_sdk_luckycat_webview_on_received_low_error_;error_code:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = "; error_msg:"
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ";common_params:"
            r1.append(r0)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r2.c
            org.json.JSONObject r0 = r2.LJFF(r0)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "UG_SDK_LUCKYCAT_PAGE_HOOK_TAG"
            X.C1160410gC4.LIZJ(r0, r1)
            com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo r0 = r2.c
            org.json.JSONObject r0 = r2.LJFF(r0)
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L53
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> L53
            r5.<init>(r0)     // Catch: org.json.JSONException -> L53
            java.lang.String r0 = "error_code"
            r5.put(r0, r8)     // Catch: org.json.JSONException -> L56
            java.lang.String r0 = "error_msg"
            r5.put(r0, r9)     // Catch: org.json.JSONException -> L56
            goto L65
        L53:
            r4 = move-exception
            r5 = 0
            goto L57
        L56:
            r4 = move-exception
        L57:
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.lu.im.mo.LuckyCatEvent"
            java.lang.String r0 = "onReceivedLowError"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L65:
            java.lang.String r0 = "ug_sdk_luckycat_webview_on_received_low_error"
            X.C1156380g5Z.onAppLogEvent(r0, r5)
        L6a:
            X.0fyG r0 = r6.LIZJ
            if (r0 == 0) goto L71
            r0.VR(r7, r8, r9)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1525720phH.onReceivedError(android.webkit.WebView, int, java.lang.String, java.lang.String):void");
    }
}
