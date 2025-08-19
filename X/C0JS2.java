package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleModel;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.util.MimeTypeUtil;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.jsbridge.JsFileFromInfo;
import com.tt.miniapp.jsbridge.JsFileSourceHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JS2, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JS2 extends C0JS4 {
    public final BdpAppContext LIZIZ;
    public final List<AbstractC477520IhH> LIZJ;

    public C0JS2(final BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.LIZIZ = bdpAppContext;
        this.LIZJ = Arrays.asList(new AbstractC477520IhH(bdpAppContext) { // from class: X.0IhI
            public final BdpAppContext LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(bdpAppContext);
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
                this.LIZ = bdpAppContext;
            }

            @Override // X.AbstractC477520IhH
            public final boolean LIZ(String urlString) {
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                StringBuilder sb = StringBuilderCache.get();
                C483410Iqm.LIZ().getClass();
                sb.append("https://tmaservice.developer.toutiao.com");
                sb.append("/page-frame.html");
                return TextUtils.equals(urlString, StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC477520IhH
            public final WebResourceResponse LIZIZ(String urlString) {
                UnisusBaseBundleModel baseBundleModel;
                File file;
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logTimeDuration("AppbrandWebviewClient_intercept_templateHtml");
                BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
                String absolutePath = null;
                if (baseBundle != null && (baseBundleModel = baseBundle.getBaseBundleModel()) != null && (file = baseBundleModel.getFile("page-frame.html")) != null) {
                    absolutePath = file.getAbsolutePath();
                }
                byte[] bytes = IOUtils.readBytes(absolutePath);
                if (bytes == null) {
                    bytes = new byte[0];
                    ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logError("AppbrandWebviewClient_templatefile_null");
                    BdpAppContext bdpAppContext2 = this.LIZ;
                    C477550IhK c477550IhK = new C477550IhK();
                    ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 6002);
                    ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "templatefile_not_found_at_intercept");
                    C486640Ivz.LIZ(bdpAppContext2, null, "mp_start_error", c477550IhK.LIZ(), null, null);
                }
                AppBrandLogger.i("AppbrandWebviewClient", "preloadTemplate size", Integer.valueOf(bytes.length));
                return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(bytes));
            }
        }, new AbstractC477520IhH(bdpAppContext) { // from class: X.0IhA
            public final BdpAppContext LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(bdpAppContext);
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
                this.LIZ = bdpAppContext;
            }

            @Override // X.AbstractC477520IhH
            public final boolean LIZ(String urlString) {
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                return StringsKt__StringsJVMKt.startsWith$default(urlString, "ttjssdk://", false, 2, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x00cb  */
            @Override // X.AbstractC477520IhH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.webkit.WebResourceResponse LIZIZ(java.lang.String r13) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 255
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C477450IhA.LIZIZ(java.lang.String):android.webkit.WebResourceResponse");
            }
        }, new AbstractC477520IhH(bdpAppContext) { // from class: X.0Ih9
            public final BdpAppContext LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(bdpAppContext);
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
                this.LIZ = bdpAppContext;
            }

            @Override // X.AbstractC477520IhH
            public final boolean LIZ(String urlString) {
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                C483410Iqm.LIZ().getClass();
                if (!StringsKt__StringsJVMKt.startsWith$default(urlString, "https://tmaservice.developer.toutiao.com", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(urlString, "?from=ttjssdk", false, 2, null)) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC477520IhH
            public final WebResourceResponse LIZIZ(String urlString) {
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                C483410Iqm.LIZ().getClass();
                String strSubstring = urlString.substring(41);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
                JsFileSourceHelper jsFileSourceHelper = JsFileSourceHelper.INSTANCE;
                JsFileFromInfo pathFrom = jsFileSourceHelper.parsePathFrom(strSubstring);
                TimeLogger timeLogger = (TimeLogger) this.LIZ.getService(TimeLogger.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AppbrandWebviewClient_jssdkStartLoad2");
                sb.append(pathFrom.fileName);
                timeLogger.logTimeDuration(StringBuilderCache.release(sb));
                byte[] bytes = new byte[0];
                if (jsFileSourceHelper.isFromInBundleLib(pathFrom.from)) {
                    UnisusBaseBundleModel baseBundleModel = null;
                    if (jsFileSourceHelper.isFromInBizBundle(pathFrom.from)) {
                        if (baseBundle != null) {
                            String str = pathFrom.from;
                            Intrinsics.checkNotNull(str);
                            baseBundleModel = baseBundle.getBizBundleModel(str);
                        }
                    } else if (baseBundle != null) {
                        baseBundleModel = baseBundle.getBaseBundleModel();
                    }
                    if (baseBundleModel != null) {
                        File file = baseBundleModel.getFile(pathFrom.fileName);
                        if (file.exists()) {
                            bytes = IOUtils.readBytes(file.getAbsolutePath());
                            if (bytes == null) {
                                bytes = new byte[0];
                            }
                        } else {
                            ((TimeLogger) this.LIZ.getService(TimeLogger.class)).logError("AppbrandWebviewClient_ttjssdk_filenotfound2", pathFrom.fileName, file.getAbsolutePath());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Intercept file not exist2 : ");
                            sb2.append(file.getAbsolutePath());
                            AppBrandLogger.e("AppbrandWebviewClient", StringBuilderCache.release(sb2));
                        }
                    } else {
                        BdpLogger.e("AppbrandWebviewClient", "can not get baseBundle from jsc");
                    }
                }
                TimeLogger timeLogger2 = (TimeLogger) this.LIZ.getService(TimeLogger.class);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("length:");
                sb3.append(bytes.length);
                timeLogger2.logTimeDuration("AppbrandWebviewClient_jssdkStartLoad2", StringBuilderCache.release(sb3), pathFrom.fileName);
                return new WebResourceResponse(MimeTypeUtil.LIZ(pathFrom.fileName), "UTF-8", new ByteArrayInputStream(bytes));
            }
        }, new C477460IhB(bdpAppContext), new AbstractC477520IhH(bdpAppContext) { // from class: X.0IhG
            public final BdpAppContext LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(bdpAppContext);
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
                this.LIZ = bdpAppContext;
            }

            @Override // X.AbstractC477520IhH
            public final boolean LIZ(String urlString) {
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                return StringsKt__StringsJVMKt.startsWith$default(urlString, "ttfile", false, 2, null);
            }

            @Override // X.AbstractC477520IhH
            public final WebResourceResponse LIZIZ(String urlString) {
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                PathService pathService = (PathService) this.LIZ.getService(PathService.class);
                String realPath = pathService.toRealPath(urlString);
                File file = new File(realPath);
                if (file.exists() && file.isFile() && pathService.isReadable(file)) {
                    byte[] bytes = IOUtils.readBytes(file.getAbsolutePath());
                    HashMap map = new HashMap();
                    C483410Iqm.LIZ().getClass();
                    map.put("Access-Control-Allow-Origin", "https://tmaservice.developer.toutiao.com");
                    if (bytes == null) {
                        bytes = new byte[0];
                    }
                    return new WebResourceResponse(MimeTypeUtil.LIZ(realPath), "UTF-8", CameraPositionSearchWaitTime.DEFAULT, "ok", map, new ByteArrayInputStream(bytes));
                }
                return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
            }
        });
    }

    public final boolean LIZIZ(WebView webView, WebResourceRequest webResourceRequest) {
        AppBrandLogger.d("AppbrandWebviewClient", "shouldOverrideUrlLoading WebResourceRequest  ", webResourceRequest.getUrl().toString());
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        AppBrandLogger.d("AppbrandWebviewClient", "onPageFinished url ", str);
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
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
            CatcherTrace.reportThrowable(th, "c.mi.me.m.v.web8.app37", "com_minigame_merge_miniapp_view_webcore_AppbrandWebviewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final WebResourceResponse LIZ(WebView webView, WebResourceRequest webResourceRequest) {
        AppBrandLogger.i("AppbrandWebviewClient", "shouldInterceptRequest url ", webResourceRequest.getUrl().toString());
        String string = webResourceRequest.getUrl().toString();
        for (AbstractC477520IhH abstractC477520IhH : this.LIZJ) {
            if (abstractC477520IhH.LIZ(string)) {
                return abstractC477520IhH.LIZIZ(string);
            }
        }
        ((TimeLogger) this.LIZIZ.getService(TimeLogger.class)).logTimeDuration("AppbrandWebviewClient_intercept_filenotfound", string);
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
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
            return LIZIZ(webView, webResourceRequest);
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
        sb.append(getClass().getCanonicalName());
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
            return LIZIZ(webView, webResourceRequest);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        AppBrandLogger.d("AppbrandWebviewClient", "onPageStarted url ", str);
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
    }

    public static boolean LIZJ(C0JS2 c0js2, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            c0js2.getClass();
            AppBrandLogger.d("AppbrandWebviewClient", "shouldOverrideUrlLoading url ", str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        c0js2.getClass();
        AppBrandLogger.d("AppbrandWebviewClient", "shouldOverrideUrlLoading url ", str);
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public static boolean LIZLLL(C0JS2 c0js2, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return LIZJ(c0js2, webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0js2.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c0js2.hashCode());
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
        return LIZJ(c0js2, webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        AppBrandLogger.d("AppbrandWebviewClient", "onReceivedError WebResourceRequest  ", webResourceRequest.getUrl().toString(), " ", Boolean.valueOf(webResourceRequest.isForMainFrame()));
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (webResourceRequest.isForMainFrame()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", webResourceRequest.getUrl().toString());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.app37", "orec3er", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "AppbrandWebviewClient", e.getStackTrace());
            }
            try {
                jSONObject.put("code", webResourceError.getErrorCode());
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, webResourceError.getDescription());
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.v.web8.app37", "orec3er", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "AppbrandWebviewClient", e2.getStackTrace());
            }
            AppBrandLogger.d("AppbrandWebviewClient", "onReceivedError WebResourceRequest  ", webResourceRequest.getUrl().toString(), " ", webResourceError.getDescription(), " ", Integer.valueOf(webResourceError.getErrorCode()));
            BdpAppContext bdpAppContext = this.LIZIZ;
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 3000);
            C486640Ivz.LIZ(bdpAppContext, null, "mp_start_error", c477550IhK.LIZ(), null, jSONObject);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
        AppBrandLogger.d("AppbrandWebviewClient", "onReceivedHttpError WebResourceRequest  ", webResourceRequest.getUrl().toString(), " ", Integer.valueOf(webResourceResponse.getStatusCode()), " ", Boolean.valueOf(webResourceRequest.isForMainFrame()));
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", webResourceRequest.getUrl().toString());
                jSONObject.put("code", webResourceResponse.getStatusCode());
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, webResourceResponse.getEncoding());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.app37", "orec3hter", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "AppbrandWebviewClient", e.getStackTrace());
            }
            BdpAppContext bdpAppContext = this.LIZIZ;
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 3000);
            C486640Ivz.LIZ(bdpAppContext, null, "mp_start_error", c477550IhK.LIZ(), null, jSONObject);
        }
    }
}
