package com.bytedance.android.live.browser.webview;

import X.C0WN4;
import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.ISafeWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class SSWebView extends WebView implements ISafeWebView {
    public static void com_bytedance_android_live_browser_webview_SSWebView_1359064171_android_webkit_WebView_setWebViewClient_super(WebView webView, WebViewClient webViewClient) {
        if (HeliosOptimize.shouldSkip(8400105, webView)) {
            super.setWebViewClient(webViewClient);
            return;
        }
        Object[] objArr = {webViewClient};
        if (HeliosOptimize.shouldSkip(8400105, webView, objArr)) {
            super.setWebViewClient(webViewClient);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
        extraInfo.setHashTokenValue(1359064171);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(8400105, "android/webkit/WebView", "setWebViewClient", webView, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.setWebViewClient(webViewClient);
    }

    public void com_bytedance_android_live_browser_webview_SSWebView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_android_live_browser_webview_SSWebView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.web.jsbridge2.ISafeWebView
    public String getSafeUrl() {
        return "";
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_android_live_browser_webview_SSWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(this);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_browser_webview_SSWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static void com_bytedance_android_live_browser_webview_SSWebView_com_ss_android_ugc_aweme_security_web_WebviewLancet_onDetachedFromWindow(SSWebView sSWebView) {
        if (C0WN4.LIZIZ(sSWebView, HostLancetType.WebViewLancet)) {
            sSWebView.com_bytedance_android_live_browser_webview_SSWebView__onDetachedFromWindow$___twin___();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(sSWebView);
            sSWebView.com_bytedance_android_live_browser_webview_SSWebView__onDetachedFromWindow$___twin___();
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            INVOKESPECIAL_com_bytedance_android_live_browser_webview_SSWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient(this, webViewClient);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.we.ssw1", "sewevcli", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public SSWebView(Context context) {
        super(context);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }

    public SSWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_android_live_browser_webview_SSWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SSWebView sSWebView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(sSWebView.com_bytedance_android_live_browser_webview_SSWebView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, sSWebView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.we.ssw1", "com_bytedance_android_live_browser_webview_SSWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_browser_webview_SSWebView_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(WebView webView, WebViewClient webViewClient) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_browser_webview_SSWebView_1359064171_android_webkit_WebView_setWebViewClient_super(webView, webViewClient);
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
        com_bytedance_android_live_browser_webview_SSWebView_1359064171_android_webkit_WebView_setWebViewClient_super(webView, webViewClient);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_browser_webview_SSWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient(WebView webView, WebViewClient webViewClient) throws JSONException {
        if ((webView instanceof com.bytedance.ies.bullet.kit.web.SSWebView) && webViewClient == null) {
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                JSONObject jSONObject = new JSONObject();
                String stackTraceString = Log.getStackTraceString(new Throwable());
                if (!TextUtils.isEmpty(stackTraceString)) {
                    try {
                        jSONObject.put("stackTrace", stackTraceString);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.we.ssw1", "INVOKESPECIAL_com_bytedance_android_live_browser_webview_SSWebView_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        INVOKESPECIAL_com_bytedance_android_live_browser_webview_SSWebView_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, webViewClient);
    }

    public SSWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }
}
