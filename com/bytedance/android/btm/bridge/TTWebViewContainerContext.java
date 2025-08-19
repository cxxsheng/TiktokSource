package com.bytedance.android.btm.bridge;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;

/* loaded from: classes26.dex */
public final class TTWebViewContainerContext implements IHybridContainerContext {
    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public String getHybridContainerType(XContextProviderFactory xContextProviderFactory) {
        if (obtainView(xContextProviderFactory) != null) {
            return "ttwebview";
        }
        return "unkown";
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public View obtainView(XContextProviderFactory xContextProviderFactory) {
        return (View) xContextProviderFactory.provideInstance(WebView.class);
    }

    @Override // com.bytedance.android.btm.bridge.IHybridContainerContext
    public String getPageUrl(XContextProviderFactory xContextProviderFactory) {
        WebView webView = (WebView) xContextProviderFactory.provideInstance(WebView.class);
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }
}
