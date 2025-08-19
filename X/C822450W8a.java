package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewStructure;
import android.webkit.WebChromeClient;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.WebXEnv;
import com.bytedance.webx.context.IContextItem;
import com.bytedance.webx.core.IExtendableControl;
import com.bytedance.webx.core.webview.IWebViewContainer;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0W8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C822450W8a extends WebView implements IExtendableControl, IWebViewContainer, IContextItem {
    public WebXEnv a;
    public final C0W8L b;
    public C0W8O c;
    public C1545750qDa d;

    public C1545750qDa getExtendableWebChromeClient() {
        return this.d;
    }

    public C0W8O getExtendableWebViewClient() {
        return this.c;
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebMessagePort[] createWebMessageChannel() {
        return super.createWebMessageChannel();
    }

    public WebChromeClient getWebChromeClientCompat() {
        return this.d.c;
    }

    public WebViewClient getWebViewClientCompat() {
        return this.c.c;
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebViewRenderProcess getWebViewRenderProcess() {
        return super.getWebViewRenderProcess();
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebViewRenderProcessClient getWebViewRenderProcessClient() {
        return super.getWebViewRenderProcessClient();
    }

    @Override // com.bytedance.webx.core.IExtendableControl
    public C0W92 getExtendableContext() {
        C0W8L c0w8l = this.b;
        if (c0w8l == null) {
            return null;
        }
        return c0w8l.LIZ;
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebChromeClient getWebChromeClient() {
        if (this.a == null) {
            return super.getWebChromeClient();
        }
        return this.d;
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public WebViewClient getWebViewClient() {
        if (this.a == null) {
            return super.getWebViewClient();
        }
        return this.c;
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

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public void onProvideVirtualStructure(ViewStructure viewStructure) {
        super.onProvideVirtualStructure(viewStructure);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebViewRenderProcessClient(WebViewRenderProcessClient webViewRenderProcessClient) {
        super.setWebViewRenderProcessClient(webViewRenderProcessClient);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void zoomBy(float f) {
        super.zoomBy(f);
    }

    public void setExtendableWebViewClient(C1545750qDa c1545750qDa) {
        this.d = c1545750qDa;
        super.setWebChromeClient(c1545750qDa);
    }

    public void setExtendableWebViewClient(C0W8O c0w8o) throws JSONException {
        this.c = c0w8o;
        LJII(this, c0w8o);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (this.a == null) {
            super.setWebChromeClient(webChromeClient);
        } else {
            this.d.c = webChromeClient;
        }
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebViewClient(WebViewClient webViewClient) {
        if (this.a == null) {
            LJII(this, webViewClient);
        } else {
            this.c.c = webViewClient;
        }
    }

    public C822450W8a(Context context) {
        super(context);
        this.b = new C0W8L();
    }

    @Override // com.bytedance.webx.core.IExtendableControl
    public final void init(WebXEnv webXEnv) {
        WebXEnv.LIZIZ();
        this.a = webXEnv;
        this.b.LIZ = new C0W92(this.a, this);
    }

    @Override // com.bytedance.webx.IContainer
    public final <T extends InterfaceC822460W8b> T castContainer(Class<T> cls) {
        Object obj;
        WeakReference<IContextItem> weakReference = this.b.LIZ.LIZLLL.get(cls);
        InterfaceC822470W8c interfaceC822470W8c = null;
        if (weakReference == null) {
            obj = null;
        } else {
            obj = (IContextItem) weakReference.get();
        }
        if (cls.isInstance(obj)) {
            interfaceC822470W8c = (InterfaceC822470W8c) obj;
        }
        return (T) interfaceC822470W8c;
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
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
                CatcherTrace.reportThrowable(e, "c.b.webx.co.we.inn1.WebViewContainerInner", "com_bytedance_webx_core_webview_inner_WebViewContainerInner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.WebView, android.view.View, com.bytedance.webx.core.webview.IWebViewContainer
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        super.onProvideAutofillVirtualStructure(viewStructure, i);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void postWebMessage(WebMessage webMessage, Uri uri) {
        super.postWebMessage(webMessage, uri);
    }

    @Override // android.webkit.WebView, com.bytedance.webx.core.webview.IWebViewContainer
    public void setWebViewRenderProcessClient(Executor executor, WebViewRenderProcessClient webViewRenderProcessClient) {
        super.setWebViewRenderProcessClient(executor, webViewRenderProcessClient);
    }

    public static void LJIIIIZZ(WebView webView, WebViewClient webViewClient) {
        if (!HeliosOptimize.shouldSkip(8400105, webView)) {
            Object[] objArr = {webViewClient};
            if (!HeliosOptimize.shouldSkip(8400105, webView, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/WebViewClient;)V");
                extraInfo.setHashTokenValue(-985238808);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400105, "android/webkit/WebView", "setWebViewClient", webView, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.setWebViewClient(webViewClient);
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
                        CatcherTrace.reportThrowable(e, "c.b.webx.co.we.inn1.WebViewContainerInner", "INVOKESPECIAL_com_bytedance_webx_core_webview_inner_WebViewContainerInner_com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                iMonitorReportService.report(new ReportInfo("bdx_web_null_webviewclient", null, "web", jSONObject, new JSONObject(), Boolean.FALSE, null, null));
                return;
            }
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIIIZZ(webView, webViewClient);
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
        LJIIIIZZ(webView, webViewClient);
    }

    public C822450W8a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new C0W8L();
    }
}
