package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.webx.event.EventManager;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import org.json.JSONException;

/* renamed from: X.0qDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545750qDa extends C1545740qDZ {
    public final void LJIIIIZZ() {
        super.onGeolocationPermissionsHidePrompt();
    }

    public final void LJIIJ() {
        super.onHideCustomView();
    }

    public final Bitmap LIZ() {
        return super.getDefaultVideoPoster();
    }

    public final View LIZIZ() {
        return super.getVideoLoadingProgressView();
    }

    public final boolean LJIILL() {
        return super.onJsTimeout();
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getDefaultVideoPoster");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            Bitmap bitmapLIZLLL = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LIZLLL();
            c0wb1.get().LIZ();
            return bitmapLIZLLL;
        }
        return super.getDefaultVideoPoster();
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getVideoLoadingProgressView");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            View viewLJ = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJ();
            c0wb1.get().LIZ();
            return viewLJ;
        }
        return super.getVideoLoadingProgressView();
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onGeolocationPermissionsHidePrompt");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIIJJI();
            c0wb1.get().LIZ();
            return;
        }
        super.onGeolocationPermissionsHidePrompt();
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onHideCustomView() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onHideCustomView");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIILIIL();
            c0wb1.get().LIZ();
            return;
        }
        super.onHideCustomView();
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onJsTimeout() {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onJsTimeout");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIJ = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIJ();
            c0wb1.get().LIZ();
            return zLJIJ;
        }
        return super.onJsTimeout();
    }

    public final void LIZJ(ValueCallback<String[]> valueCallback) {
        super.getVisitedHistory(valueCallback);
    }

    public final void LIZLLL(WebView webView) {
        super.onCloseWindow(webView);
    }

    public final void LJIILLIIL(PermissionRequest permissionRequest) {
        super.onPermissionRequest(permissionRequest);
    }

    public final void LJIIZILJ(PermissionRequest permissionRequest) {
        super.onPermissionRequestCanceled(permissionRequest);
    }

    public final void LJIL(WebView webView) {
        super.onRequestFocus(webView);
    }

    public final boolean LJFF(ConsoleMessage consoleMessage) {
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "getVisitedHistory");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJFF(valueCallback);
            c0wb1.get().LIZ();
            return;
        }
        super.getVisitedHistory(valueCallback);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onCloseWindow");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJI(webView);
            c0wb1.get().LIZ();
            return;
        }
        super.onCloseWindow(webView);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onConsoleMessage");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIIIIZZ = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIIIIZZ(consoleMessage);
            c0wb1.get().LIZ();
            return zLJIIIIZZ;
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onPermissionRequestCanceled");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIJJ(permissionRequest);
            c0wb1.get().LIZ();
            return;
        }
        super.onPermissionRequestCanceled(permissionRequest);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onRequestFocus(WebView webView) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onRequestFocus");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJJIFFI(webView);
            c0wb1.get().LIZ();
            return;
        }
        super.onRequestFocus(webView);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        Object[] objArr = {permissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
            extraInfo.setHashTokenValue(-1983918009);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/bytedance/webx/core/webview/client/WebChromeContainerClient", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onPermissionRequest");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIJI(permissionRequest);
            c0wb1.get().LIZ();
            return;
        }
        super.onPermissionRequest(permissionRequest);
    }

    public final void LJIIIZ(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    public final void LJIJ(WebView webView, int i) {
        super.onProgressChanged(webView, i);
    }

    public final void LJIJI(WebView webView, Bitmap bitmap) {
        super.onReceivedIcon(webView, bitmap);
    }

    public final void LJIJJ(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
    }

    public final void LJJI(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    public final void LJJII(String str, GeolocationPermissions.Callback callback) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onGeolocationPermissionsShowPrompt");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIIL(str, callback);
            c0wb1.get().LIZ();
            return;
        }
        super.onGeolocationPermissionsShowPrompt(str, callback);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onProgressChanged");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIJJLI(webView, i);
            c0wb1.get().LIZ();
            return;
        }
        super.onProgressChanged(webView, i);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedIcon");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIL(webView, bitmap);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedTitle");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJJ(webView, str);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedTitle(webView, str);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onShowCustomView");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJJIII(view, customViewCallback);
            c0wb1.get().LIZ();
            return;
        }
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(-985899613);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/bytedance/webx/core/webview/client/WebChromeContainerClient", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            LJJII(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            LJJII(str, callback);
        }
    }

    public final void LJ(int i, String str, String str2) {
        super.onConsoleMessage(str, i, str2);
    }

    public final void LJIJJLI(WebView webView, String str, boolean z) {
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    public final void LJJ(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, i, customViewCallback);
    }

    public final boolean LJJIFFI(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    public final boolean LJJIII(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onShowFileChooser");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJJIIJ = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJJIIJ(webView, valueCallback, fileChooserParams);
            c0wb1.get().LIZ();
            return zLJJIIJ;
        }
        return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onReceivedTouchIconUrl");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJJI(webView, str, z);
            c0wb1.get().LIZ();
            return;
        }
        super.onReceivedTouchIconUrl(webView, str, z);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onConsoleMessage");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJII(str, i, str2);
            c0wb1.get().LIZ();
            return;
        }
        super.onConsoleMessage(str, i, str2);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onShowCustomView");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJJII(view, i, customViewCallback);
            c0wb1.get().LIZ();
            return;
        }
        super.onShowCustomView(view, i, customViewCallback);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        boolean zLJJIII;
        String url = webView.getUrl();
        String name = C1545750qDa.class.getName();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
        }
        try {
            try {
                zLJJIII = LJJIII(webView, valueCallback, fileChooserParams);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.webx.co.we.cli.WebChromeContainerClient", "com_bytedance_webx_core_webview_client_WebChromeContainerClient_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(url)) {
                    zLJJIII = false;
                } else {
                    return false;
                }
            }
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            return zLJJIII;
        } catch (Throwable th) {
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.removeJSBInfo();
            }
            throw th;
        }
    }

    public final boolean LJI(WebView webView, boolean z, boolean z2, Message message) {
        return super.onCreateWindow(webView, z, z2, message);
    }

    public final boolean LJIIJJI(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    public final boolean LJIIL(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    public final boolean LJIILIIL(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onCreateWindow");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIIIZ = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIIIZ(webView, z, z2, message);
            c0wb1.get().LIZ();
            return zLJIIIZ;
        }
        return super.onCreateWindow(webView, z, z2, message);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onJsAlert");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIILJJIL = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIILJJIL(webView, str, str2, jsResult);
            c0wb1.get().LIZ();
            return zLJIILJJIL;
        }
        return super.onJsAlert(webView, str, str2, jsResult);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onJsBeforeUnload");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIILL = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIILL(webView, str, str2, jsResult);
            c0wb1.get().LIZ();
            return zLJIILL;
        }
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onJsConfirm");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIILLIIL = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIILLIIL(webView, str, str2, jsResult);
            c0wb1.get().LIZ();
            return zLJIILLIIL;
        }
        return super.onJsConfirm(webView, str, str2, jsResult);
    }

    public final boolean LJIILJJIL(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onJsPrompt");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            boolean zLJIIZILJ = ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIIZILJ(webView, str, str2, str3, jsPromptResult);
            c0wb1.get().LIZ();
            return zLJIIZILJ;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    public final void LJII(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
    }

    @Override // X.C1545740qDZ, android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        AbstractC822490W8e abstractC822490W8eLIZIZ = EventManager.LIZIZ(getExtendableContext(), "onExceededDatabaseQuota");
        if (abstractC822490W8eLIZIZ instanceof AbstractC1545760qDb) {
            C0WB1 c0wb1 = C0WB2.LIZIZ;
            c0wb1.get().LIZIZ();
            ((AbstractC1545760qDb) abstractC822490W8eLIZIZ).LJIIJ(str, str2, j, j2, j3, quotaUpdater);
            c0wb1.get().LIZ();
            return;
        }
        super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
    }
}
