package X;

import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m23, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384840m23 {
    public final ObjectContainer LIZ;
    public WebView LIZIZ;
    public C1384860m25 LIZJ;

    public final void LIZLLL() {
        WebView webView = this.LIZIZ;
        if (webView != null) {
            if (this.LIZJ != null) {
                JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
                C1384860m25 c1384860m25 = this.LIZJ;
                Intrinsics.checkNotNull(c1384860m25);
                jsBridgeManager.unregisterJsBridgeWithWebView(c1384860m25, webView);
            }
            this.LIZJ = null;
        }
    }

    public final void LJ(boolean z) {
        C1384860m25 c1384860m25 = this.LIZJ;
        if (c1384860m25 != null) {
            c1384860m25.d = z;
        }
    }

    public final void LIZ(C1384830m22 callback) {
        ArrayList<InterfaceC1384850m24> arrayList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1384860m25 c1384860m25 = this.LIZJ;
        if (c1384860m25 != null && (arrayList = c1384860m25.b) != null) {
            arrayList.add(callback);
        }
    }

    public final void LIZIZ(C1384800m1z listener) {
        ArrayList<InterfaceC1384810m20> arrayList;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1384860m25 c1384860m25 = this.LIZJ;
        if (c1384860m25 != null && (arrayList = c1384860m25.c) != null) {
            arrayList.add(listener);
        }
    }

    public final void LIZJ(WebView webView) {
        if (webView == null) {
            return;
        }
        this.LIZIZ = webView;
        JsBridgeManager jsBridgeManager = JsBridgeManager.INSTANCE;
        jsBridgeManager.delegateJavaScriptInterface(webView, (Lifecycle) null);
        jsBridgeManager.registerJsEvent("editor.onKeyboardDidShow", "protected");
        jsBridgeManager.registerJsEvent("editor.onKeyboardDidHide", "protected");
        jsBridgeManager.registerJsEvent("editor.onMentionResponse", "protected");
        jsBridgeManager.registerJsEvent("editor.onSetContentFromNative", "protected");
        jsBridgeManager.registerJsEvent("editor.onClickToolbar", "protected");
        C1384860m25 c1384860m25 = new C1384860m25(this.LIZ);
        c1384860m25.e = new TTWebViewExtension(webView);
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(c1384860m25, webView);
        this.LIZJ = c1384860m25;
    }

    public C1384840m23(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = diContainer;
    }
}
