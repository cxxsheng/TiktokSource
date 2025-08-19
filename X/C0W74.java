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
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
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

/* renamed from: X.0W74, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0W74 extends WebView {
    @Override // android.webkit.WebView
    public final boolean canGoForward() {
        try {
            return super.canGoForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "canGoForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final void clearFormData() {
        try {
            super.clearFormData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "clearFormData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void clearHistory() {
        try {
            super.clearHistory();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "clearHistory", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void computeScroll() {
        try {
            super.computeScroll();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "com8scr1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public int getContentHeight() {
        try {
            return super.getContentHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "getContentHeight", "java/lang/Exception", ProfileManager.VERSION);
            return 1;
        }
    }

    @Override // android.webkit.WebView
    public int getProgress() {
        try {
            return super.getProgress();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "getProgress", "java/lang/Exception", ProfileManager.VERSION);
            return 100;
        }
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        try {
            return super.getUrl();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "gur", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        try {
            LJIIJJI(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "gobac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void goForward() {
        try {
            super.goForward();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "goForward", "java/lang/Exception", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "rel2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        try {
            super.stopLoading();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "stopLoading", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public boolean canGoBack() {
        try {
            if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
                return LIZLLL(this);
            }
            boolean zLIZLLL = LIZLLL(this);
            if (zLIZLLL) {
                return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(this);
            }
            return zLIZLLL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "cangobac", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public String getOriginalUrl() {
        String url;
        try {
            String originalUrl = super.getOriginalUrl();
            if (originalUrl != null && originalUrl.startsWith("data:text/html") && (url = super.getUrl()) != null) {
                if (url.startsWith("file://")) {
                    return url;
                }
            }
            return originalUrl;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "getOriginalUrl", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C0W74(Context context) {
        super(context);
    }

    public final String LJIIZILJ(String str) {
        Context context = getContext();
        if (context != null && C1155470g46.LJIIIZ(str)) {
            return LuckyCatConfigManager.getInstance().filterUrlOnUIThread(context, str);
        }
        return str;
    }

    @Override // android.webkit.WebView
    public final boolean canGoBackOrForward(int i) {
        try {
            return super.canGoBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "canGoBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // android.webkit.WebView
    public final void clearCache(boolean z) {
        try {
            super.clearCache(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "cleca", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public final void goBackOrForward(int i) {
        try {
            super.goBackOrForward(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "goBackOrForward", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void setBackgroundColor(int i) {
        try {
            super.setBackgroundColor(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "setBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            super.setDownloadListener(downloadListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "setDownloadListener", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setNetworkAvailable(boolean z) {
        try {
            super.setNetworkAvailable(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "setNetworkAvailable", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            super.setWebChromeClient(webChromeClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "setWebChromeClient", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            LJII(this, webViewClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "sewevcli", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LIZLLL(WebView webView) {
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

    public static void LJ(WebView webView) {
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
    public void loadUrl(String str) {
        try {
            String strLJIIZILJ = LJIIZILJ(str);
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                LJIIL(this, strLJIIZILJ);
                return;
            }
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, strLJIIZILJ);
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                strLJIIZILJ = strOnLoadUrl;
            }
            LJIIL(this, strLJIIZILJ);
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callLoadWebViewUrl(strLJIIZILJ, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "lour", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIJJI(WebView webView) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LJ(webView);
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
        LJ(webView);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        try {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.ssw1", "com_bytedance_ug_sdk_luckycat_impl_browser_webview_SSWebView__onTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "com_bytedance_ug_sdk_luckycat_impl_browser_webview_SSWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LJFF(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            LJIILL(webView, str);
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
        LJIILL(webView, str);
    }

    public static void LJIIIIZZ(WebView webView, String str) {
        H5UrlCheckLancet.safeCheckUrl(str);
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            LJFF(webView, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJFF(webView, str);
    }

    public static void LJIIL(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LJIIIIZZ(webView, str);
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
        LJIIIIZZ(webView, str);
    }

    @Override // android.webkit.WebView
    public final void postUrl(String str, byte[] bArr) {
        try {
            String strLJIIZILJ = LJIIZILJ(str);
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                super.postUrl(strLJIIZILJ, bArr);
                return;
            }
            String strOnPostUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onPostUrl(this, strLJIIZILJ);
            if (!TextUtils.isEmpty(strOnPostUrl)) {
                strLJIIZILJ = strOnPostUrl;
            }
            super.postUrl(strLJIIZILJ, bArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "postUrl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIILL(WebView webView, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, webView)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(-1316762207);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "android/webkit/WebView", "loadUrl", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    public static void LJIILLIIL(WebView webView, WebViewClient webViewClient) {
        if (!HeliosOptimize.shouldSkip(8400105, webView)) {
            Object[] objArr = {webViewClient};
            if (!HeliosOptimize.shouldSkip(8400105, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
                extraInfo.setHashTokenValue(-1120934797);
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
            String strLJIIZILJ = LJIIZILJ(str);
            if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
                LJIILIIL(this, strLJIIZILJ, map);
                return;
            }
            String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(this, strLJIIZILJ);
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                strLJIIZILJ = strOnLoadUrl;
            }
            LJIILIIL(this, strLJIIZILJ, map);
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callLoadWebViewUrl(strLJIIZILJ, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "lour", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJII(WebView webView, WebViewClient webViewClient) throws JSONException {
        if ((webView instanceof SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "INVOKESPECIAL_com_bytedance_ug_sdk_luckycat_impl_browser_webview_SSWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIILLIIL(webView, webViewClient);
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
        LJIILLIIL(webView, webViewClient);
    }

    @Override // android.webkit.WebView
    public final void loadData(String str, String str2, String str3) {
        try {
            super.loadData(str, str2, str3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "lod", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJI(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            LJIILJJIL(webView, str, map);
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
        LJIILJJIL(webView, str, map);
    }

    public static void LJIIIZ(WebView webView, String str, Map map) {
        H5UrlCheckLancet.safeCheckUrl(str);
        if (C0WN4.LIZIZ(webView, HostLancetType.SecWebViewLancet)) {
            LJI(webView, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(webView, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJI(webView, str, map);
    }

    public static void LJIILIIL(WebView webView, String str, Map map) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            LJIIIZ(webView, str, map);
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
        LJIIIZ(webView, str, map);
    }

    public static void LJIILJJIL(WebView webView, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, webView)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(1764788001);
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
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ssw1", "loadDataWithBaseURL", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
