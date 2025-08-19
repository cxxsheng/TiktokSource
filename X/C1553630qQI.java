package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.util.LollipopV21Compat;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553630qQI {
    public C0WAY LIZ;
    public volatile boolean LIZIZ;
    public C1553670qQM LIZJ;
    public final C0W8I LIZLLL;
    public final C1544730qBw LJ;
    public final C1553710qQQ LJFF;
    public String LJI;
    public final C1553680qQN LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        int i;
        String userAgentString;
        String appName;
        String updateVersion;
        String channel;
        String appName2;
        Integer numValueOf;
        String versionName;
        Drawable background;
        if (this.LIZ == null) {
            Lazy lazy = LokiLogger.LIZ;
            LokiLogger.LIZIZ("LokiWebViewDelegate", "webview is NULL, should init webview firstly", null);
            return;
        }
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        C0WAY c0way = this.LIZ;
        if (c0way != null) {
            c0way.setBackgroundColor(0);
        }
        C0WAY c0way2 = this.LIZ;
        if (c0way2 != null && (background = c0way2.getBackground()) != null) {
            background.setAlpha(0);
        }
        C0WAY c0way3 = this.LIZ;
        if (c0way3 != null) {
            Lazy lazy2 = LokiLogger.LIZ;
            LokiLogger.LIZIZ("LokiWebViewDelegate", "set webview settings", null);
            C1553660qQL c1553660qQL = this.LJII.LIZJ;
            WebSettings settings = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings, "settings");
            settings.setAllowFileAccess(c1553660qQL.LJFF);
            WebSettings settings2 = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings2, "settings");
            if (!c1553660qQL.LIZ) {
                i = -1;
            } else {
                i = 2;
            }
            settings2.setCacheMode(i);
            LollipopV21Compat.setMixedContentMode(c0way3.getSettings(), 0);
            LollipopV21Compat.setAcceptThirdPartyCookies(c0way3, true);
            WebSettings settings3 = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings3, "settings");
            settings3.setJavaScriptEnabled(c1553660qQL.LIZLLL);
            c0way3.getSettings().setSupportZoom(c1553660qQL.LJ);
            WebSettings settings4 = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings4, "settings");
            settings4.setLoadWithOverviewMode(true);
            WebSettings settings5 = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings5, "settings");
            settings5.setBuiltInZoomControls(false);
            WebSettings settings6 = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings6, "settings");
            settings6.setUseWideViewPort(true);
            WebSettings settings7 = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings7, "settings");
            settings7.setDomStorageEnabled(true);
            WebSettings settings8 = c0way3.getSettings();
            Intrinsics.checkNotNullExpressionValue(settings8, "settings");
            settings8.setBlockNetworkImage(c1553660qQL.LJI);
            c0way3.getSettings().setGeolocationEnabled(c1553660qQL.LIZJ);
            if (c1553660qQL.LIZIZ) {
                c0way3.setLayerType(1, null);
            }
            if (!c1553660qQL.LJII) {
                WebSettings settings9 = c0way3.getSettings();
                Intrinsics.checkNotNullExpressionValue(settings9, "settings");
                C1553710qQQ c1553710qQQ = this.LJFF;
                Context context = c0way3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                c1553710qQQ.getClass();
                WebSettings settings10 = c0way3.getSettings();
                if (settings10 != null) {
                    userAgentString = settings10.getUserAgentString();
                } else {
                    userAgentString = null;
                }
                if (!StringUtils.isEmpty(userAgentString)) {
                    C1553710qQQ.LIZ = userAgentString;
                } else if (!StringUtils.isEmpty(C1553710qQQ.LIZ)) {
                    userAgentString = C1553710qQQ.LIZ;
                } else {
                    String webViewDefaultUserAgent = JellyBeanMR1V17Compat.getWebViewDefaultUserAgent(context);
                    C1553710qQQ.LIZ = webViewDefaultUserAgent;
                    if (!StringUtils.isEmpty(webViewDefaultUserAgent)) {
                        userAgentString = C1553710qQQ.LIZ;
                    } else {
                        userAgentString = C1553710qQQ.LIZ;
                    }
                }
                if (userAgentString == null) {
                    userAgentString = "";
                }
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend == null || (appName = iHostContextDepend.getAppName()) == null) {
                    appName = "aweme";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(userAgentString);
                sb.append(' ');
                sb.append(appName);
                sb.append('_');
                if (iHostContextDepend != null) {
                    updateVersion = iHostContextDepend.getUpdateVersion();
                } else {
                    updateVersion = null;
                }
                sb.append(updateVersion);
                sb.append(" JsSdk/1.0");
                sb.append(" Channel/");
                if (iHostContextDepend != null) {
                    channel = iHostContextDepend.getChannel();
                } else {
                    channel = null;
                }
                sb.append(channel);
                sb.append(" AppName/");
                if (iHostContextDepend != null) {
                    appName2 = iHostContextDepend.getAppName();
                } else {
                    appName2 = null;
                }
                sb.append(appName2);
                sb.append(" AppId/");
                if (iHostContextDepend != null) {
                    numValueOf = Integer.valueOf(iHostContextDepend.getAppId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" app_version/");
                if (iHostContextDepend != null) {
                    versionName = iHostContextDepend.getVersionName();
                } else {
                    versionName = null;
                }
                sb.append(versionName);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" Loki/1");
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("webview user agent: ");
                sb3.append(strRelease2);
                LokiLogger.LIZ("DefaultWebGlobalConfig", StringBuilderCache.release(sb3));
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings9, strRelease2);
            }
        }
        C0WAY c0way4 = this.LIZ;
        if (c0way4 != null) {
            Lazy lazy3 = LokiLogger.LIZ;
            LokiLogger.LIZIZ("LokiWebViewDelegate", "set webview js method", null);
            this.LIZJ = new C1553670qQM(c0way4, this.LJII.LIZIZ);
            C1519230pWo.LIZ(16, "web_component_process", "初始化Web_Jsb模块", this.LJII.LIZIZ.LJ.LJI(), null, null);
            C1553670qQM c1553670qQM = this.LIZJ;
            if (c1553670qQM != null) {
                WebBridgeProtocol[] webBridgeProtocolArr = {new C1519100pWb(), new WebBridgeProtocol() { // from class: X.0pWc
                    @JavascriptInterface
                    public final void invokeMethod(String str) {
                        LJII(str);
                    }

                    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
                    public final void LJIIJ(WebView view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        view.addJavascriptInterface(this, "ToutiaoJSBridge");
                    }

                    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
                    public final C1519120pWd LIZ(String msg, LokiComponentContextHolder contextHolder) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
                        JSONObject jSONObject = new JSONObject(msg);
                        String bridgeName = jSONObject.optString("func");
                        String strLJFF = LJFF();
                        if (strLJFF == null) {
                            strLJFF = "";
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        Intrinsics.checkNotNullExpressionValue(bridgeName, "bridgeName");
                        C1519120pWd c1519120pWd = new C1519120pWd(bridgeName, jSONObjectOptJSONObject, contextHolder);
                        c1519120pWd.LIZ = strLJFF;
                        String strOptString = jSONObject.optString("__callback_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "request.optString(\"__callback_id\")");
                        c1519120pWd.LIZIZ = strOptString;
                        String strOptString2 = jSONObject.optString("__msg_type");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "request.optString(\"__msg_type\")");
                        c1519120pWd.LIZJ = strOptString2;
                        c1519120pWd.LIZLLL = jSONObject.optLong("__timestamp", System.currentTimeMillis());
                        String strOptString3 = jSONObject.optString("JSSDK");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "request.optString(\"JSSDK\")");
                        c1519120pWd.LJ = strOptString3;
                        String strOptString4 = jSONObject.optString("namespace", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "request.optString(\"namespace\", \"\")");
                        c1519120pWd.LJFF = strOptString4;
                        String strOptString5 = jSONObject.optString("__iframe_url");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "request.optString(\"__iframe_url\")");
                        c1519120pWd.LJI = strOptString5;
                        c1519120pWd.LJII = jSONObject.optInt("appID", -1);
                        return c1519120pWd;
                    }

                    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
                    public final String LIZIZ(C1519120pWd call, JSONObject data) throws JSONException {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(data, "data");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("__callback_id", call.LIZIZ);
                        jSONObject.put("__params", data);
                        jSONObject.put("__msg_type", "callback");
                        if (!TextUtils.isEmpty(call.LJI)) {
                            String str = call.LJI;
                            Charset charset = Charsets.UTF_8;
                            if (str != null) {
                                byte[] bytes = str.getBytes(charset);
                                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                                String strEncodeToString = Base64.encodeToString(bytes, 2);
                                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "Base64.encodeToString(iF…eArray(), Base64.NO_WRAP)");
                                String str2 = String.format("iframe[src=\"%s\"", Arrays.copyOf(new Object[]{str}, 1));
                                Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                                byte[] bytes2 = str2.getBytes(charset);
                                Intrinsics.checkNotNullExpressionValue(bytes2, "(this as java.lang.String).getBytes(charset)");
                                String strEncodeToString2 = Base64.encodeToString(bytes2, 2);
                                Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "Base64.encodeToString(\n …e64.NO_WRAP\n            )");
                                String str3 = String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Arrays.copyOf(new Object[]{strEncodeToString2, jSONObject, strEncodeToString}, 3));
                                Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
                                return str3;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("javascript:ToutiaoJSBridge._handleMessageFromToutiao(");
                        sb4.append(jSONObject);
                        sb4.append(')');
                        return StringBuilderCache.release(sb4);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
                    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
                    @Override // com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJIILIIL(java.lang.String r24, org.json.JSONObject r25) {
                        /*
                            r23 = this;
                            r1 = r25
                            java.lang.String r4 = "Thread.currentThread().name"
                            java.lang.String r5 = "Thread.currentThread()"
                            java.lang.String r2 = "event"
                            r13 = r24
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r2)
                            long r10 = java.lang.System.currentTimeMillis()
                            org.json.JSONObject r3 = new org.json.JSONObject
                            r3.<init>()
                            r6 = 0
                            r7 = r23
                            java.lang.String r0 = "__msg_type"
                            r3.put(r0, r2)     // Catch: java.lang.Throwable -> L65
                            java.lang.String r0 = "__event_id"
                            r3.put(r0, r13)     // Catch: java.lang.Throwable -> L65
                            java.lang.String r0 = "__params"
                            r3.put(r0, r1)     // Catch: java.lang.Throwable -> L65
                            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L65
                            java.lang.String r0 = "javascript:window.ToutiaoJSBridge && ToutiaoJSBridge._handleMessageFromToutiao && ToutiaoJSBridge._handleMessageFromToutiao("
                            r2.append(r0)     // Catch: java.lang.Throwable -> L65
                            r2.append(r3)     // Catch: java.lang.Throwable -> L65
                            r0 = 41
                            r2.append(r0)     // Catch: java.lang.Throwable -> L65
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L65
                            r7.LIZJ(r6, r0)     // Catch: java.lang.Throwable -> L65
                            com.bytedance.ies.android.loki_base.LokiComponentContextHolder r9 = r7.LJ()     // Catch: java.lang.Throwable -> L65
                            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()     // Catch: java.lang.Throwable -> L65
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)     // Catch: java.lang.Throwable -> L65
                            java.lang.String r12 = r0.getName()     // Catch: java.lang.Throwable -> L65
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)     // Catch: java.lang.Throwable -> L65
                            if (r1 == 0) goto L56
                            r14 = r1
                            goto L57
                        L56:
                            r14 = r3
                        L57:
                            r15 = 0
                            com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS r16 = com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS.SUCCESS     // Catch: java.lang.Throwable -> L65
                            com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE r17 = com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE.EVENT     // Catch: java.lang.Throwable -> L65
                            com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol.LJIIJJI(r9, r10, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L67
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L67
                            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L67
                            goto L7a
                        L65:
                            r9 = move-exception
                            goto L68
                        L67:
                            r9 = move-exception
                        L68:
                            java.lang.String r8 = "c.b.ie.a.loki_web.pro12.jsb28"
                            java.lang.String r6 = "senjse"
                            java.lang.String r2 = "java/lang/Throwable"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r8, r6, r2, r0)
                            java.lang.Object r0 = kotlin.ResultKt.createFailure(r9)
                            kotlin.Result.m1866constructorimpl(r0)
                        L7a:
                            java.lang.Throwable r6 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                            if (r6 == 0) goto Lc5
                            kotlin.Lazy r0 = com.bytedance.ies.android.loki_base.LokiLogger.LIZ
                            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "send event failed, reason = "
                            r2.append(r0)
                            java.lang.String r0 = r6.getMessage()
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            r2.append(r0)
                            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                            java.lang.String r2 = "JSB2Impl_sendJsEvent"
                            r0 = 0
                            com.bytedance.ies.android.loki_base.LokiLogger.LIZIZ(r2, r6, r0)
                            com.bytedance.ies.android.loki_base.LokiComponentContextHolder r14 = r7.LJ()
                            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
                            java.lang.String r0 = r0.getName()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
                            if (r1 != 0) goto Lb5
                            r1 = r3
                        Lb5:
                            r20 = 0
                            com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS r21 = com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS.FAIL
                            com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE r22 = com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE.EVENT
                            r15 = r10
                            r17 = r0
                            r18 = r13
                            r19 = r1
                            com.bytedance.ies.android.loki_web.protocol.WebBridgeProtocol.LJIIJJI(r14, r15, r17, r18, r19, r20, r21, r22)
                        Lc5:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1519110pWc.LJIILIIL(java.lang.String, org.json.JSONObject):void");
                    }
                }};
                c1553670qQM.LIZ.clear();
                CollectionsKt__MutableCollectionsKt.addAll(c1553670qQM.LIZ, webBridgeProtocolArr);
                int i2 = 0;
                do {
                    WebBridgeProtocol webBridgeProtocol = webBridgeProtocolArr[i2];
                    WebView view = c1553670qQM.LIZIZ;
                    LokiComponentContextHolder contextHolder = c1553670qQM.LIZJ;
                    webBridgeProtocol.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
                    webBridgeProtocol.LIZIZ = view;
                    webBridgeProtocol.LIZJ = contextHolder;
                    webBridgeProtocol.LJIIJ(view);
                    i2++;
                } while (i2 < 2);
            }
        }
        C0WAY c0way5 = this.LIZ;
        if (c0way5 != null) {
            Lazy lazy4 = LokiLogger.LIZ;
            LokiLogger.LIZIZ("LokiWebViewDelegate", "bind webview callbacks", null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(c0way5, this.LIZLLL);
            c0way5.setWebChromeClient(this.LJ);
            C0W8I c0w8i = this.LIZLLL;
            WebViewClient webViewClient = new WebViewClient() { // from class: X.0qQK
                @Override // android.webkit.WebViewClient
                public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
                }

                public final boolean LIZ(WebView webView, WebResourceRequest webResourceRequest) {
                    String string;
                    Uri url;
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("重定向, surl = ");
                    sb4.append(this.LIZ.LJI);
                    sb4.append(", url = ");
                    if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null) {
                        string = url.toString();
                    } else {
                        string = null;
                    }
                    sb4.append(string);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                        return LIZLLL(this, webView, str);
                    }
                    if (LIZLLL(this, webView, str)) {
                        return true;
                    }
                    try {
                        return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_web.we.LokiWebViewDelegate$addCoreWebViewClientInner$1", "com_bytedance_ies_android_loki_web_webview_LokiWebViewDelegate$addCoreWebViewClientInner$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }

                public final boolean LIZIZ(WebView webView, String str) {
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("重定向, surl = ");
                    sb4.append(this.LIZ.LJI);
                    sb4.append(", url = ");
                    sb4.append(str);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    C1553670qQM c1553670qQM2 = this.LIZ.LIZJ;
                    if (c1553670qQM2 != null) {
                        Iterator<WebBridgeProtocol> it = c1553670qQM2.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LJIILJJIL(str);
                        }
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }

                @Override // android.webkit.WebViewClient
                public final void onLoadResource(WebView webView, String str) {
                    C1553670qQM c1553670qQM2;
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onLoadResource, surl = ");
                    sb4.append(this.LIZ.LJI);
                    sb4.append(", url = ");
                    sb4.append(str);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    super.onLoadResource(webView, str);
                    if (str != null && (c1553670qQM2 = this.LIZ.LIZJ) != null) {
                        Iterator<WebBridgeProtocol> it = c1553670qQM2.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LJIIIZ(str);
                        }
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    InterfaceC21510018zv interfaceC21510018zv;
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onPageFinished, url = ");
                    sb4.append(str);
                    sb4.append(", surl = ");
                    sb4.append(this.LIZ.LJI);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJII.LIZIZ.getComponentMonitorSession();
                    if (componentMonitorSession != null) {
                        componentMonitorSession.LJIILLIIL = System.currentTimeMillis() - componentMonitorSession.LJI;
                        C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "load_web_page_finish", componentMonitorSession.LJJII);
                        c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIILLIIL), "load_web_duration");
                        c1519420pX7LIZ.LIZJ();
                        componentMonitorSession.LJIIL.add("load_web_page_finish");
                    }
                    C1519400pX5 c1519400pX5 = this.LIZ.LJII.LIZIZ.LIZ;
                    if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
                        this.LIZ.LJII.LIZIZ.LJ.LJIIIIZZ().onRenderSuccess(interfaceC21510018zv);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                    String string;
                    if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                        return LIZ(webView, webResourceRequest);
                    }
                    IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
                    Uri url = webResourceRequest.getUrl();
                    if (url != null) {
                        string = url.toString();
                    } else {
                        string = null;
                    }
                    boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView, string);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(C1553650qQK.class.getCanonicalName());
                    sb4.append("@");
                    sb4.append(hashCode());
                    StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb5.append(!zShouldOverrideUrlLoading);
                    sb5.append(" originUrl: ");
                    sb5.append(url);
                    StringBuilderCache.release(sb5);
                    if (!zShouldOverrideUrlLoading) {
                        if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
                            return true;
                        }
                        return LIZ(webView, webResourceRequest);
                    }
                    return true;
                }

                public static boolean LIZJ(C1553650qQK c1553650qQK, WebView webView, String str) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                        return c1553650qQK.LIZIZ(webView, str);
                    }
                    if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                        System.nanoTime();
                        boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                        System.nanoTime();
                        if (zShouldOverrideUrlLoading) {
                            return true;
                        }
                    }
                    return c1553650qQK.LIZIZ(webView, str);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onReceivedSslError, surl = ");
                    sb4.append(this.LIZ.LJI);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    C1553630qQI c1553630qQI = this.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("url=");
                    sb5.append(this.LIZ.LJI);
                    c1553630qQI.LIZIZ(-103, StringBuilderCache.release(sb5));
                }

                public static boolean LIZLLL(C1553650qQK c1553650qQK, WebView webView, String str) {
                    if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                        return LIZJ(c1553650qQK, webView, str);
                    }
                    boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(c1553650qQK.getClass().getCanonicalName());
                    sb4.append("@");
                    sb4.append(c1553650qQK.hashCode());
                    StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb5.append(!zShouldOverrideUrlLoading);
                    sb5.append(" url: ");
                    sb5.append(str);
                    StringBuilderCache.release(sb5);
                    if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                        return true;
                    }
                    return LIZJ(c1553650qQK, webView, str);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onPageStarted, url = ");
                    sb4.append(str);
                    sb4.append(", surl = ");
                    sb4.append(this.LIZ.LJI);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJII.LIZIZ.getComponentMonitorSession();
                    if (componentMonitorSession != null) {
                        componentMonitorSession.LJI = System.currentTimeMillis();
                        componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "load_web_page_start", componentMonitorSession.LJJII).LIZJ();
                        componentMonitorSession.LJIIL.add("start_load_web_page");
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    Integer numValueOf2;
                    String strRelease3;
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onReceivedHttpError, surl = ");
                    sb4.append(this.LIZ.LJI);
                    sb4.append(", ");
                    sb4.append("errorCode = ");
                    String reasonPhrase = null;
                    if (webResourceResponse != null) {
                        numValueOf2 = Integer.valueOf(webResourceResponse.getStatusCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb4.append(numValueOf2);
                    sb4.append(", errorMsg = ");
                    if (webResourceResponse != null) {
                        reasonPhrase = webResourceResponse.getReasonPhrase();
                    }
                    sb4.append(reasonPhrase);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    C1553630qQI c1553630qQI = this.LIZ;
                    if (webResourceResponse == null || (strRelease3 = webResourceResponse.getReasonPhrase()) == null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("url=");
                        sb5.append(this.LIZ.LJI);
                        strRelease3 = StringBuilderCache.release(sb5);
                    }
                    c1553630qQI.LIZIZ(-104, strRelease3);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    Integer numValueOf2;
                    String strRelease3;
                    CharSequence description;
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onReceivedError, surl = ");
                    sb4.append(this.LIZ.LJI);
                    sb4.append(", ");
                    sb4.append("errorCode = ");
                    CharSequence description2 = null;
                    if (webResourceError != null) {
                        numValueOf2 = Integer.valueOf(webResourceError.getErrorCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb4.append(numValueOf2);
                    sb4.append(", errorMsg = ");
                    if (webResourceError != null) {
                        description2 = webResourceError.getDescription();
                    }
                    sb4.append(description2);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    C1553630qQI c1553630qQI = this.LIZ;
                    if (webResourceError == null || (description = webResourceError.getDescription()) == null || (strRelease3 = description.toString()) == null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("url=");
                        sb5.append(this.LIZ.LJI);
                        strRelease3 = StringBuilderCache.release(sb5);
                    }
                    c1553630qQI.LIZIZ(-102, strRelease3);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i3, String str, String str2) {
                    Lazy lazy5 = LokiLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onReceivedError, surl = ");
                    sb4.append(this.LIZ.LJI);
                    sb4.append(", ");
                    sb4.append("errorCode = ");
                    sb4.append(i3);
                    sb4.append(", errorMsg =  ");
                    sb4.append(str);
                    LokiLogger.LIZ("LokiWebViewDelegate", StringBuilderCache.release(sb4));
                    C1553630qQI c1553630qQI = this.LIZ;
                    if (str == null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("url=");
                        sb5.append(this.LIZ.LJI);
                        str = StringBuilderCache.release(sb5);
                    }
                    c1553630qQI.LIZIZ(-102, str);
                }
            };
            c0w8i.getClass();
            c0w8i.LIZIZ.add(0, webViewClient);
        }
        C1553700qQP c1553700qQP = this.LJII.LIZ;
        if (c1553700qQP != null) {
            c1553700qQP.getClass();
            c1553700qQP.getClass();
            List<WebChromeClient> list = c1553700qQP.LIZ;
            if (list != null) {
                for (Object callback : list) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    C1544730qBw c1544730qBw = this.LJ;
                    c1544730qBw.getClass();
                    c1544730qBw.LIZ.add(callback);
                }
            }
            List<WebViewClient> list2 = c1553700qQP.LIZIZ;
            if (list2 != null) {
                for (Object callback2 : list2) {
                    Intrinsics.checkNotNullParameter(callback2, "callback");
                    C0W8I c0w8i2 = this.LIZLLL;
                    c0w8i2.getClass();
                    c0w8i2.LIZIZ.add(callback2);
                }
            }
        }
    }

    public C1553630qQI(C1553680qQN initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LJII = initParams;
        this.LIZLLL = new C0W8I();
        this.LJ = new C1544730qBw();
        this.LJFF = new C1553710qQQ();
        this.LJI = "";
    }

    public final void LIZIZ(int i, String str) {
        C1553790qQY c1553790qQYLIZLLL = this.LJII.LIZIZ.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null) {
            c1553790qQYLIZLLL.LIZIZ(i, this.LJII.LIZLLL.getComponentType(), str, this.LJII.LIZLLL.getComponentId());
        }
    }
}
