package com.bytedance.android.ec.core.hybrid;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECHybridCspHelper {
    public static final ECHybridCspHelper INSTANCE = new ECHybridCspHelper();

    public void setEnable(IECLiveHybridComponent target, boolean z) {
        WebView webView;
        Intrinsics.checkNotNullParameter(target, "target");
        View implView = target.getImplView();
        if ((implView instanceof WebView) && (webView = (WebView) implView) != null) {
            new TTWebViewExtension(webView).setCSPEnableFromClient(z);
        }
    }

    public void setInterceptListener(IECLiveHybridComponent target, final Function1<? super JSONObject, Unit> listener) {
        WebView webView;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View implView = target.getImplView();
        if ((implView instanceof WebView) && (webView = (WebView) implView) != null) {
            new TTWebViewExtension(webView).setTTAdblockEventListener(new IWebViewExtension.TTAdblockEventListener() { // from class: X.0NUw
                @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTAdblockEventListenerSdk113
                public final void onAdblockIntercept(JSONObject jSONObject) {
                    listener.invoke(jSONObject);
                }
            });
        }
    }
}
