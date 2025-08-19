package X;

import android.app.Activity;
import com.lynx.tasm.behavior.LynxContext;

/* renamed from: X.0pLJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512100pLJ extends AbstractC1512110pLK {
    public final String c = "sslocal://lynx_bridge";
    public final LynxContext d;

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final void addJavascriptInterface(Object obj, String str) {
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final void evaluateJavascript(String str, Object obj) {
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final void loadUrl(String str) {
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final Activity getActivity() {
        return null;
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final String getUrl() {
        return this.c;
    }

    public C1512100pLJ(LynxContext lynxContext) {
        this.d = lynxContext;
    }
}
