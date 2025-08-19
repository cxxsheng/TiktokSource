package X;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStructure;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.bytedance.webx.core.webview.IWebViewContainer;
import com.bytedance.webx.core.webview.WebViewContainer;
import com.bytedance.webx.event.EventManager;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* renamed from: X.1Ish, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public abstract class AbstractC2401321Ish extends AbstractC822490W8e<WebViewContainer> implements IWebViewContainer {
    public final void LJ() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onAttachedToWindow");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJ();
        } else {
            LIZ().LJJJJIZL();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean canGoForward() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "canGoForward");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).canGoForward();
        }
        return LIZ().LJJI();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebMessagePort[] createWebMessageChannel() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "createWebMessageChannel");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).createWebMessageChannel();
        }
        return LIZ().LJJIFFI();
    }

    public void destroy() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "destroy");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).destroy();
        } else {
            LIZ().LJJII();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final SslCertificate getCertificate() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getCertificate");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).getCertificate();
        }
        return LIZ().LJJIJIIJIL();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebSettings getSettings() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getSettings");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).getSettings();
        }
        return LIZ().LJJIJL();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebChromeClient getWebChromeClient() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getWebChromeClient");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).getWebChromeClient();
        }
        return LIZ().LJJIJLIJ();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebViewClient getWebViewClient() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getWebViewClient");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).getWebViewClient();
        }
        return LIZ().LJJIL();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebViewRenderProcess getWebViewRenderProcess() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getWebViewRenderProcess");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).getWebViewRenderProcess();
        }
        return LIZ().LJJIZ();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebViewRenderProcessClient getWebViewRenderProcessClient() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getWebViewRenderProcessClient");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).getWebViewRenderProcessClient();
        }
        return LIZ().LJJJ();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void goForward() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "goForward");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).goForward();
        } else {
            LIZ().LJJJIL();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onCheckIsTextEditor() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onCheckIsTextEditor");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onCheckIsTextEditor();
        }
        return LIZ().LJJJJJ();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void onFinishTemporaryDetach() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onFinishTemporaryDetach");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).onFinishTemporaryDetach();
        } else {
            LIZ().LJJJJZ();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void onPause() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onPause");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).onPause();
        } else {
            LIZ().LJJLIIIJILLIZJL();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void onResume() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onResume");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).onResume();
        } else {
            LIZ().LJJLIIIJL();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void onStartTemporaryDetach() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onStartTemporaryDetach");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).onStartTemporaryDetach();
        } else {
            LIZ().LJJLIIJ();
        }
    }

    public void reload() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "reload");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).reload();
        } else {
            LIZ().LJLIIIL();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void stopLoading() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "stopLoading");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).stopLoading();
        } else {
            LIZ().LJLLL();
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean zoomIn() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "zoomIn");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).zoomIn();
        }
        return LIZ().LJLLLLLL();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean zoomOut() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "zoomOut");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).zoomOut();
        }
        return LIZ().LJLZ();
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean canGoBack() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "canGoBack");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).canGoBack();
        }
        WebViewContainer webViewContainerLIZ = LIZ();
        webViewContainerLIZ.getClass();
        return WebViewContainer.LJIILLIIL(webViewContainerLIZ);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void goBack() {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "goBack");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).goBack();
            return;
        }
        WebViewContainer webViewContainerLIZ = LIZ();
        webViewContainerLIZ.getClass();
        WebViewContainer.LJIIZILJ(webViewContainerLIZ);
    }

    @Override // com.bytedance.webx.IContainer
    public final <T extends InterfaceC822460W8b> T castContainer(Class<T> cls) {
        return (T) LIZ().castContainer(cls);
    }

    public final void LIZLLL(Canvas canvas) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "dispatchDraw");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LIZLLL(canvas);
        } else {
            LIZ().LJJIII(canvas);
        }
    }

    public final void LJFF(Configuration configuration) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onConfigurationChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJFF(configuration);
        } else {
            LIZ().LJJJJJL(configuration);
        }
    }

    public final void LJI(Canvas canvas) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onDraw");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJI(canvas);
        } else {
            LIZ().LJJJJLL(canvas);
        }
    }

    public final void LJIILIIL(int i) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onWindowVisibilityChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJIILIIL(i);
        } else {
            LIZ().LJJZ(i);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean canGoBackOrForward(int i) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "canGoBackOrForward");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).canGoBackOrForward(i);
        }
        return LIZ().LJJ(i);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "dispatchKeyEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).dispatchKeyEvent(keyEvent);
        }
        return LIZ().LJJIIJ(keyEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "dispatchTouchEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).dispatchTouchEvent(motionEvent);
        }
        return LIZ().LJJIIJZLJL(motionEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void documentHasImages(Message message) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "documentHasImages");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).documentHasImages(message);
        } else {
            LIZ().LJJIIZ(message);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void draw(Canvas canvas) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "draw");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).draw(canvas);
        } else {
            LIZ().LJJIIZI(canvas);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void goBackOrForward(int i) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "goBackOrForward");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).goBackOrForward(i);
        } else {
            LIZ().LJJJI(i);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onCreateInputConnection");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onCreateInputConnection(editorInfo);
        }
        return LIZ().LJJJJL(editorInfo);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onDragEvent(DragEvent dragEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onDragEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onDragEvent(dragEvent);
        }
        return LIZ().LJJJJLI(dragEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onGenericMotionEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onGenericMotionEvent(motionEvent);
        }
        return LIZ().LJJJLIIL(motionEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onHoverEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onHoverEvent(motionEvent);
        }
        return LIZ().LJJJLL(motionEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onInterceptTouchEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onInterceptTouchEvent(motionEvent);
        }
        return LIZ().LJJJLZIJ(motionEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer, android.view.View
    public final void onProvideVirtualStructure(ViewStructure viewStructure) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onProvideVirtualStructure");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).onProvideVirtualStructure(viewStructure);
        } else {
            LIZ().LJJLIIIJJIZ(viewStructure);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onTouchEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onTouchEvent(motionEvent);
        }
        return LIZ().LJJLIL(motionEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onTrackballEvent");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onTrackballEvent(motionEvent);
        }
        return LIZ().LJJLJ(motionEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void onWindowFocusChanged(boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onWindowFocusChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).onWindowFocusChanged(z);
        } else {
            LIZ().LJJLL(z);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean pageDown(boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "pageDown");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).pageDown(z);
        }
        return LIZ().LJJZZIII(z);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean pageUp(boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "pageUp");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).pageUp(z);
        }
        return LIZ().LJL(z);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void removeJavascriptInterface(String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "removeJavascriptInterface");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).removeJavascriptInterface(str);
        } else {
            LIZ().LJLIIL(str);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebBackForwardList restoreState(Bundle bundle) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "restoreState");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).restoreState(bundle);
        }
        return LIZ().LJLILLLLZI(bundle);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final WebBackForwardList saveState(Bundle bundle) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "saveState");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).saveState(bundle);
        }
        return LIZ().LJLJJI(bundle);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void saveWebArchive(String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "saveWebArchive");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).saveWebArchive(str);
        } else {
            LIZ().LJLJJL(str);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setCertificate(SslCertificate sslCertificate) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setCertificate");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setCertificate(sslCertificate);
        } else {
            LIZ().LJLJL(sslCertificate);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setDownloadListener(DownloadListener downloadListener) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setDownloadListener");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setDownloadListener(downloadListener);
        } else {
            LIZ().LJLJLJ(downloadListener);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setFindListener(WebView.FindListener findListener) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setFindListener");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setFindListener(findListener);
        } else {
            LIZ().LJLJLLL(findListener);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setWebChromeClient");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setWebChromeClient(webChromeClient);
        } else {
            LIZ().LJLLI(webChromeClient);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setWebViewRenderProcessClient(WebViewRenderProcessClient webViewRenderProcessClient) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setWebViewRenderProcessClient");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setWebViewRenderProcessClient(webViewRenderProcessClient);
        } else {
            LIZ().LJLLILLLL(webViewRenderProcessClient);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void zoomBy(float f) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "zoomBy");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).zoomBy(f);
        } else {
            LIZ().LJLLLL(f);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setWebViewClient(WebViewClient webViewClient) throws JSONException {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setWebViewClient");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setWebViewClient(WebViewClientUtils.getRealWebViewClient(webViewClient));
            return;
        }
        WebViewContainer webViewContainerLIZ = LIZ();
        webViewContainerLIZ.getClass();
        WebViewContainer.LJIILL(webViewContainerLIZ, webViewClient);
    }

    public void loadUrl(String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "loadUrl");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).loadUrl(str);
            return;
        }
        WebViewContainer webViewContainerLIZ = LIZ();
        webViewContainerLIZ.getClass();
        WebViewContainer.LJIJI(webViewContainerLIZ, str);
    }

    public final void LJIIIIZZ(int i, int i2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onMeasure");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJIIIIZZ(i, i2);
        } else {
            LIZ().LJJLIIIIJ(i, i2);
        }
    }

    public final void LJIIL(View view, int i) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onVisibilityChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJIIL(view, i);
        } else {
            LIZ().LJJLJLI(i, view);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void addJavascriptInterface(Object obj, String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "addJavascriptInterface");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).addJavascriptInterface(obj, str);
        } else {
            LIZ().LJIL(obj, str);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "evaluateJavascript");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).evaluateJavascript(str, valueCallback);
        } else {
            LIZ().LJJIJ(valueCallback, str);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void flingScroll(int i, int i2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "flingScroll");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).flingScroll(i, i2);
        } else {
            LIZ().LJJIJIIJI(i, i2);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final String[] getHttpAuthUsernamePassword(String str, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "getHttpAuthUsernamePassword");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).getHttpAuthUsernamePassword(str, str2);
        }
        return LIZ().LJJIJIL(str, str2);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onKeyDown");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onKeyDown(i, keyEvent);
        }
        return LIZ().LJJJZ(i, keyEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onKeyUp");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onKeyUp(i, keyEvent);
        }
        return LIZ().LJJLI(i, keyEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer, android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onProvideAutofillVirtualStructure");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).onProvideAutofillVirtualStructure(viewStructure, i);
        } else {
            LIZ().LJJLIIIJJI(viewStructure, i);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void postWebMessage(WebMessage webMessage, Uri uri) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "postWebMessage");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).postWebMessage(webMessage, uri);
        } else {
            LIZ().LJLI(webMessage, uri);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean requestFocus(int i, Rect rect) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "requestFocus");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).requestFocus(i, rect);
        }
        return LIZ().LJLIL(i, rect);
    }

    public void loadUrl(String str, Map<String, String> map) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "loadUrl");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).loadUrl(str, map);
            return;
        }
        WebViewContainer webViewContainerLIZ = LIZ();
        webViewContainerLIZ.getClass();
        WebViewContainer.LJIJJ(webViewContainerLIZ, str, map);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void postUrl(String str, byte[] bArr) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "postUrl");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).postUrl(str, bArr);
            return;
        }
        WebViewContainer webViewContainerLIZ = LIZ();
        webViewContainerLIZ.getClass();
        WebViewContainer.LJIJJLI(webViewContainerLIZ, str, bArr);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setWebViewRenderProcessClient(Executor executor, WebViewRenderProcessClient webViewRenderProcessClient) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setWebViewRenderProcessClient");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setWebViewRenderProcessClient(executor, webViewRenderProcessClient);
        } else {
            LIZ().LJLLJ(executor, webViewRenderProcessClient);
        }
    }

    public final void LJII(boolean z, int i, Rect rect) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onFocusChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJII(z, i, rect);
        } else {
            LIZ().LJJJJZI(z, i, rect);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadData(String str, String str2, String str3) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "loadData");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).loadData(str, str2, str3);
        } else {
            LIZ().LJJJJ(str, str2, str3);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onKeyMultiple");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).onKeyMultiple(i, i2, keyEvent);
        }
        return LIZ().LJJL(i, i2, keyEvent);
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void savePassword(String str, String str2, String str3) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "savePassword");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).savePassword(str, str2, str3);
        } else {
            LIZ().LJLJI(str, str2, str3);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "saveWebArchive");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).saveWebArchive(str, z, valueCallback);
        } else {
            LIZ().LJLJJLL(str, z, valueCallback);
        }
    }

    public final void LJIIIZ(int i, int i2, boolean z, boolean z2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onOverScrolled");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJIIIZ(i, i2, z, z2);
        } else {
            LIZ().LJJLIIIJ(i, i2, z, z2);
        }
    }

    public final void LJIIJ(int i, int i2, int i3, int i4) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onScrollChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJIIJ(i, i2, i3, i4);
        } else {
            LIZ().LJJLIIIJLJLI(i, i2, i3, i4);
        }
    }

    public final void LJIIJJI(int i, int i2, int i3, int i4) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onSizeChanged");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJIIJJI(i, i2, i3, i4);
        } else {
            LIZ().LJJLIIIJLLLLLLLZ(i, i2, i3, i4);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "setHttpAuthUsernamePassword");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            LIZ().LJLL(str, str2, str3, str4);
        }
    }

    @Override // com.bytedance.webx.core.webview.IWebViewContainer
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "loadDataWithBaseURL");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            ((AbstractC2401321Ish) abstractC822490W8eLIZ).loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            LIZ().LJJJJI(str, str2, str3, str4, str5);
        }
    }

    public final boolean LJIILJJIL(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "overScrollBy");
        if (abstractC822490W8eLIZ instanceof AbstractC2401321Ish) {
            return ((AbstractC2401321Ish) abstractC822490W8eLIZ).LJIILJJIL(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        return LIZ().LJJZZI(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
