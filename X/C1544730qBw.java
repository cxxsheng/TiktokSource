package X;

import android.text.TextUtils;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* renamed from: X.0qBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544730qBw extends WebChromeClient {
    public final CopyOnWriteArrayList<WebChromeClient> LIZ = new CopyOnWriteArrayList<>();

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        if (it.hasNext()) {
            return it.next().getVideoLoadingProgressView();
        }
        return super.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        super.onGeolocationPermissionsHidePrompt();
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onGeolocationPermissionsHidePrompt();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        super.onHideCustomView();
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onHideCustomView();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        Object[] objArr = {permissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
            extraInfo.setHashTokenValue(1829335437);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/bytedance/ies/android/loki_web/webview/WebChromeClientDispatcher", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onPermissionRequest(permissionRequest);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onProgressChanged(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onReceivedTitle(webView, str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onShowCustomView(view, customViewCallback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(-1467613463);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/bytedance/ies/android/loki_web/webview/WebChromeClientDispatcher", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            super.onGeolocationPermissionsShowPrompt(str, callback);
            Iterator<WebChromeClient> it = this.LIZ.iterator();
            while (it.hasNext()) {
                it.next().onGeolocationPermissionsShowPrompt(str, callback);
            }
            return;
        }
        WebLancet.reportMonitor(str);
        super.onGeolocationPermissionsShowPrompt(str, callback);
        Iterator<WebChromeClient> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().onGeolocationPermissionsShowPrompt(str, callback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        super.onConsoleMessage(str, i, str2);
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onConsoleMessage(str, i, str2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, i, customViewCallback);
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onShowCustomView(view, i, customViewCallback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean zOnShowFileChooser;
        String url = webView.getUrl();
        String name = C1544730qBw.class.getName();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
        }
        try {
            try {
                Iterator<WebChromeClient> it = this.LIZ.iterator();
                if (it.hasNext()) {
                    zOnShowFileChooser = it.next().onShowFileChooser(webView, valueCallback, fileChooserParams);
                } else {
                    zOnShowFileChooser = super.onShowFileChooser(webView, valueCallback, fileChooserParams);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_web.we.web7", "com_bytedance_ies_android_loki_web_webview_WebChromeClientDispatcher_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(url)) {
                    zOnShowFileChooser = false;
                } else {
                    return false;
                }
            }
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            return zOnShowFileChooser;
        } catch (Throwable th) {
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            throw th;
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        if (it.hasNext()) {
            return it.next().onJsAlert(webView, str, str2, jsResult);
        }
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        if (it.hasNext()) {
            return it.next().onJsBeforeUnload(webView, str, str2, jsResult);
        }
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        if (it.hasNext()) {
            return it.next().onJsConfirm(webView, str, str2, jsResult);
        }
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        Iterator<WebChromeClient> it = this.LIZ.iterator();
        if (it.hasNext()) {
            return it.next().onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }
}
