package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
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
import com.bytedance.webx.event.EventManager;

/* renamed from: X.0qDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1545760qDb extends AbstractC822490W8e<C1545750qDa> {
    public Bitmap LIZLLL() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getDefaultVideoPoster");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LIZLLL();
        }
        return LIZ().LIZ();
    }

    public final View LJ() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getVideoLoadingProgressView");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJ();
        }
        return LIZ().LIZIZ();
    }

    public final void LJIIJJI() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onGeolocationPermissionsHidePrompt");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIIJJI();
        } else {
            LIZ().LJIIIIZZ();
        }
    }

    public final void LJIILIIL() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onHideCustomView");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIILIIL();
        } else {
            LIZ().LJIIJ();
        }
    }

    public final boolean LJIJ() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onJsTimeout");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIJ();
        }
        return LIZ().LJIILL();
    }

    public final void LJFF(ValueCallback<String[]> valueCallback) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getVisitedHistory");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJFF(valueCallback);
        } else {
            LIZ().LIZJ(valueCallback);
        }
    }

    public final void LJI(WebView webView) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onCloseWindow");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJI(webView);
        } else {
            LIZ().LIZLLL(webView);
        }
    }

    public final boolean LJIIIIZZ(ConsoleMessage consoleMessage) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onConsoleMessage");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIIIIZZ(consoleMessage);
        }
        return LIZ().LJFF(consoleMessage);
    }

    public final void LJIJI(PermissionRequest permissionRequest) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onPermissionRequest");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIJI(permissionRequest);
        } else {
            LIZ().LJIILLIIL(permissionRequest);
        }
    }

    public final void LJIJJ(PermissionRequest permissionRequest) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onPermissionRequestCanceled");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIJJ(permissionRequest);
        } else {
            LIZ().LJIIZILJ(permissionRequest);
        }
    }

    public final void LJJIFFI(WebView webView) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onRequestFocus");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJJIFFI(webView);
        } else {
            LIZ().LJIL(webView);
        }
    }

    public final void LJIIL(String str, GeolocationPermissions.Callback callback) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onGeolocationPermissionsShowPrompt");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIIL(str, callback);
        } else {
            LIZ().LJIIIZ(str, callback);
        }
    }

    public void LJIJJLI(WebView webView, int i) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onProgressChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIJJLI(webView, i);
        } else {
            LIZ().LJIJ(webView, i);
        }
    }

    public final void LJIL(WebView webView, Bitmap bitmap) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedIcon");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIL(webView, bitmap);
        } else {
            LIZ().LJIJI(webView, bitmap);
        }
    }

    public final void LJJ(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedTitle");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJJ(webView, str);
        } else {
            LIZ().LJIJJ(webView, str);
        }
    }

    public final void LJJIII(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onShowCustomView");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJJIII(view, customViewCallback);
        } else {
            LIZ().LJJI(view, customViewCallback);
        }
    }

    public final void LJII(String str, int i, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onConsoleMessage");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJII(str, i, str2);
        } else {
            LIZ().LJ(i, str, str2);
        }
    }

    public final void LJJI(WebView webView, String str, boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedTouchIconUrl");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJJI(webView, str, z);
        } else {
            LIZ().LJIJJLI(webView, str, z);
        }
    }

    public final void LJJII(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onShowCustomView");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJJII(view, i, customViewCallback);
        } else {
            LIZ().LJJ(view, i, customViewCallback);
        }
    }

    public final boolean LJJIIJ(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onShowFileChooser");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJJIIJ(webView, valueCallback, fileChooserParams);
        }
        return LIZ().LJJIFFI(webView, valueCallback, fileChooserParams);
    }

    public final boolean LJIIIZ(WebView webView, boolean z, boolean z2, Message message) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onCreateWindow");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIIIZ(webView, z, z2, message);
        }
        return LIZ().LJI(webView, z, z2, message);
    }

    public final boolean LJIILJJIL(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onJsAlert");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIILJJIL(webView, str, str2, jsResult);
        }
        return LIZ().LJIIJJI(webView, str, str2, jsResult);
    }

    public final boolean LJIILL(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onJsBeforeUnload");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIILL(webView, str, str2, jsResult);
        }
        return LIZ().LJIIL(webView, str, str2, jsResult);
    }

    public final boolean LJIILLIIL(WebView webView, String str, String str2, JsResult jsResult) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onJsConfirm");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIILLIIL(webView, str, str2, jsResult);
        }
        return LIZ().LJIILIIL(webView, str, str2, jsResult);
    }

    public final boolean LJIIZILJ(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onJsPrompt");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            return ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIIZILJ(webView, str, str2, str3, jsPromptResult);
        }
        return LIZ().LJIILJJIL(webView, str, str2, str3, jsPromptResult);
    }

    public final void LJIIJ(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onExceededDatabaseQuota");
        if (abstractC822490W8eLIZ instanceof AbstractC1545760qDb) {
            ((AbstractC1545760qDb) abstractC822490W8eLIZ).LJIIJ(str, str2, j, j2, j3, quotaUpdater);
        } else {
            LIZ().LJII(str, str2, j, j2, j3, quotaUpdater);
        }
    }
}
