package X;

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
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

/* renamed from: X.0W73, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W73 extends WebView {
    public boolean a;

    public void setWebViewUrlFilter(C0W75 c0w75) {
    }

    @Override // android.webkit.WebView
    public final boolean canGoForward() {
        try {
            return super.canGoForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "canGoForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final void clearFormData() {
        try {
            super.clearFormData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "clearFormData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        try {
            super.clearHistory();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "clearHistory", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void computeScroll() {
        try {
            super.computeScroll();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "com8scr1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public int getContentHeight() {
        try {
            return super.getContentHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "getContentHeight", "java/lang/Exception", ProfileManager.VERSION);
            return 1;
        }
    }

    @Override // android.webkit.WebView
    public String getOriginalUrl() {
        try {
            return super.getOriginalUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "getOriginalUrl", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.webkit.WebView
    public int getProgress() {
        try {
            return super.getProgress();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "getProgress", "java/lang/Exception", ProfileManager.VERSION);
            return 100;
        }
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        try {
            return super.getUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "gur", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.webkit.WebView
    public final void goBack() {
        try {
            LJII(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "gobac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void goForward() {
        try {
            super.goForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "goForward", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.webkit.WebView
    public final void reload() {
        try {
            super.reload();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "rel2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        try {
            super.stopLoading();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "stopLoading", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final boolean canGoBack() {
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
                return LIZ(this);
            }
            boolean zLIZ = LIZ(this);
            if (zLIZ) {
                return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(this);
            }
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "cangobac", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final boolean canGoBackOrForward(int i) {
        try {
            return super.canGoBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "canGoBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final void clearCache(boolean z) {
        try {
            super.clearCache(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "cleca", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void goBackOrForward(int i) {
        try {
            super.goBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "goBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void setBackgroundColor(int i) {
        try {
            super.setBackgroundColor(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "setBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            super.setDownloadListener(downloadListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "setDownloadListener", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setNetworkAvailable(boolean z) {
        try {
            super.setNetworkAvailable(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "setNetworkAvailable", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        boolean z;
        try {
            super.setWebChromeClient(webChromeClient);
            if (webChromeClient != null) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "setWebChromeClient", "java/lang/Exception", ProfileManager.VERSION);
            this.a = false;
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            LJ(this, webViewClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "sewevcli", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LIZ(WebView webView) {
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

    public static void LIZIZ(WebView webView) {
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

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                LJIIIIZZ(this, str);
                return;
            }
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, str);
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
            LJIIIIZZ(this, str);
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callLoadWebViewUrl(str, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "lour", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJII(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LIZIZ(webView);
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
        LIZIZ(webView);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        try {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.web.j.IESWebView", "com_bytedance_ies_web_jsbridge_IESWebView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "com_bytedance_ies_web_jsbridge_IESWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZJ(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            LJIIJJI(webView, str);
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
        LJIIJJI(webView, str);
    }

    public static void LJFF(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            LIZJ(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LIZJ(webView, str);
    }

    public static void LJIIIIZZ(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LJFF(webView, str);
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
        LJFF(webView, str);
    }

    @Override // android.webkit.WebView
    public final void postUrl(String str, byte[] bArr) {
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                super.postUrl(str, bArr);
                return;
            }
            String strOnPostUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onPostUrl(this, str);
            if (!TextUtils.isEmpty(strOnPostUrl)) {
                str = strOnPostUrl;
            }
            super.postUrl(str, bArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "postUrl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIJJI(WebView webView, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, webView)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(-1125510035);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    public static void LJIIL(WebView webView, WebViewClient webViewClient) {
        if (!HeliosOptimize.shouldSkip(8400105, webView)) {
            Object[] objArr = {webViewClient};
            if (!HeliosOptimize.shouldSkip(8400105, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
                extraInfo.setHashTokenValue(-929682625);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400105, "android/webkit/WebView", "setWebViewClient", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.setWebViewClient(webViewClient);
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map<String, String> map) {
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                LJIIIZ(this, str, map);
                return;
            }
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, str);
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
            LJIIIZ(this, str, map);
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callLoadWebViewUrl(str, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "lour", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJ(WebView webView, WebViewClient webViewClient) throws JSONException {
        if ((webView instanceof SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "INVOKESPECIAL_com_bytedance_ies_web_jsbridge_IESWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIL(webView, webViewClient);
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
        LJIIL(webView, webViewClient);
    }

    @Override // android.webkit.WebView
    public final void loadData(String str, String str2, String str3) {
        try {
            super.loadData(str, str2, str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "lod", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            LJIIJ(webView, str, map);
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
        LJIIJ(webView, str, map);
    }

    public static void LJI(WebView webView, String str, Map map) {
        H5UrlCheckLancet.safeCheckUrl(str);
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            LIZLLL(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LIZLLL(webView, str, map);
    }

    public static void LJIIIZ(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LJI(webView, str, map);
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
        LJI(webView, str, map);
    }

    public static void LJIIJ(WebView webView, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, webView)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(1956040173);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str, map);
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        try {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.web.j.IESWebView", "loadDataWithBaseURL", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
