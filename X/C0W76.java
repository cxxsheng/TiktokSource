package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.ISafeWebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthUrlSourceType;
import com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lancet.H5UrlCheckLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0W76, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0W76 extends WebView implements ISafeWebView, InterfaceC822820W9l, ISafeAuthWebView {
    public String a;
    public boolean b;
    public String c;
    public String d;
    public AuthUrlSourceType e;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView
    public AuthUrlSourceType getAuthUrlSourceType() {
        return this.e;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView
    public final boolean isEnableSafeAuth() {
        return this.b;
    }

    @Override // com.bytedance.ies.web.jsbridge2.ISafeWebView
    public String getSafeUrl() {
        if (this.b) {
            return getXSafeUrl();
        }
        this.e = AuthUrlSourceType.DisableSafeAuthInXBridge2;
        return this.a;
    }

    @Override // android.webkit.WebView
    public final boolean canGoForward() {
        try {
            return super.canGoForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "canGoForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final void clearFormData() {
        try {
            super.clearFormData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "clearFormData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        try {
            super.clearHistory();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "clearHistory", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void computeScroll() {
        try {
            super.computeScroll();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "com8scr1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public int getContentHeight() {
        try {
            return super.getContentHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "getContentHeight", "java/lang/Exception", ProfileManager.VERSION);
            return 1;
        }
    }

    @Override // android.webkit.WebView
    public String getOriginalUrl() {
        try {
            return super.getOriginalUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "getOriginalUrl", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.webkit.WebView
    public int getProgress() {
        try {
            return super.getProgress();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "getProgress", "java/lang/Exception", ProfileManager.VERSION);
            return 100;
        }
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        try {
            return super.getUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "gur", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        try {
            LJIIIZ(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "gobac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void goForward() {
        try {
            super.goForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "goForward", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
        try {
            super.reload();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "rel2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        try {
            super.stopLoading();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "stopLoading", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public boolean canGoBack() {
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
                return LIZJ(this);
            }
            boolean zLIZJ = LIZJ(this);
            if (zLIZJ) {
                return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(this);
            }
            return zLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "cangobac", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.ISafeAuthWebView
    public String getXSafeUrl() {
        String url;
        if (!TextUtils.isEmpty(this.d)) {
            this.e = AuthUrlSourceType.PageCommitVisibleUrl;
            url = this.d;
        } else if (!TextUtils.isEmpty(this.c)) {
            this.e = AuthUrlSourceType.PageStartedUrl;
            url = this.c;
        } else if (!TextUtils.isEmpty(getUrl())) {
            this.e = AuthUrlSourceType.WebViewUrl;
            url = getUrl();
        } else {
            this.e = AuthUrlSourceType.AbnormalUrl;
            url = null;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetXSafeUrl: return ");
        sb.append(url);
        sb.append(", type is ");
        sb.append(this.e);
        hybridLogger.i("SSWebView", StringBuilderCache.release(sb), null, null);
        return url;
    }

    public final void setPageCommitVisibleUrl(String str) {
        this.d = str;
    }

    public final void setPageStartUrl(String str) {
        this.c = str;
    }

    @Override // X.InterfaceC822820W9l
    public void setSafeUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = url;
    }

    public final void setEnableSafeAuth(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.b = zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W76(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.e = AuthUrlSourceType.Unset;
    }

    @Override // android.webkit.WebView
    public final boolean canGoBackOrForward(int i) {
        try {
            return super.canGoBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "canGoBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final void clearCache(boolean z) {
        try {
            super.clearCache(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "cleca", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void goBackOrForward(int i) {
        try {
            super.goBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "goBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void setBackgroundColor(int i) {
        try {
            super.setBackgroundColor(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "setBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            super.setDownloadListener(downloadListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "setDownloadListener", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setNetworkAvailable(boolean z) {
        try {
            super.setNetworkAvailable(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "setNetworkAvailable", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            super.setWebChromeClient(webChromeClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "setWebChromeClient", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        try {
            LJI(this, client);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "sewevcli", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LIZJ(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return super.canGoBack();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack(webView);
            System.nanoTime();
            if (super.canGoBack() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return super.canGoBack();
    }

    public static void LIZLLL(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            super.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(webView);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        super.goBack();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "com_bytedance_android_annie_card_web_view_SSWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LJIIIZ(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LIZLLL(webView);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(webView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webView.getClass().getCanonicalName());
        sb.append("@");
        sb.append(webView.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb2.append(!zGoBack);
        StringBuilderCache.release(sb2);
        if (zGoBack) {
            return;
        }
        LIZLLL(webView);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                LJIIJ(this, url);
                return;
            }
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, url);
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                url = strOnLoadUrl;
            }
            LJIIJ(this, url);
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callLoadWebViewUrl(url, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "lour", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJ(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            LJIILIIL(webView, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJIILIIL(webView, str);
    }

    public static void LJII(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            LJ(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJ(webView, str);
    }

    public static void LJIIJ(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LJII(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LJII(webView, str);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url, Map<String, String> additionalHttpHeaders) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(additionalHttpHeaders, "additionalHttpHeaders");
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            LJIIJJI(this, url, additionalHttpHeaders);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, url);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            url = strOnLoadUrl;
        }
        LJIIJJI(this, url, additionalHttpHeaders);
        if (!EnableUIActionAddFeMsgSetting.enable) {
            return;
        }
        UIActionUtil.INSTANCE.callLoadWebViewUrl(url, this);
    }

    @Override // android.webkit.WebView
    public final void postUrl(String url, byte[] postData) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(postData, "postData");
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                super.postUrl(url, postData);
                return;
            }
            String strOnPostUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onPostUrl(this, url);
            if (!TextUtils.isEmpty(strOnPostUrl)) {
                url = strOnPostUrl;
            }
            super.postUrl(url, postData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "postUrl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIILIIL(WebView webView, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, webView)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(1998767897);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    public static void LJIILJJIL(WebView webView, WebViewClient webViewClient) {
        if (!HeliosOptimize.shouldSkip(8400105, webView)) {
            Object[] objArr = {webViewClient};
            if (!HeliosOptimize.shouldSkip(8400105, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
                extraInfo.setHashTokenValue(-2100371990);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400105, "android/webkit/WebView", "setWebViewClient", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.setWebViewClient(webViewClient);
    }

    public static void LJI(WebView webView, WebViewClient webViewClient) throws JSONException {
        if ((webView instanceof SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ssw1", "INVOKESPECIAL_com_bytedance_android_annie_card_web_view_SSWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIILJJIL(webView, webViewClient);
            return;
        }
        if (WebViewCSRFSettings.INSTANCE.get() && webViewClient != null) {
            WebSettings settings = webView.getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                settings.setUserAgentString(sb.toString());
            }
        }
        LJIILJJIL(webView, webViewClient);
    }

    public static void LJFF(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            LJIIL(webView, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(webView, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJIIL(webView, str, map);
    }

    public static void LJIIIIZZ(WebView webView, String str, Map map) {
        H5UrlCheckLancet.safeCheckUrl(str);
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            LJFF(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJFF(webView, str, map);
    }

    public static void LJIIJJI(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LJIIIIZZ(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LJIIIIZZ(webView, str, map);
    }

    public static void LJIIL(WebView webView, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, webView)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(785350809);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str, map);
    }
}
