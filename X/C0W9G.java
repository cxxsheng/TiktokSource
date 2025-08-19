package X;

import com.bytedance.lynx.hybrid.webkit.WebKitView;
import com.bytedance.pia.core.api.services.IPiaLifeCycleService;
import com.bytedance.webx.core.webview.WebViewContainer;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W9G, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W9G extends AbstractC822500W8f<WebViewContainer> implements InterfaceC822460W8b {
    public InterfaceC822740W9d g;
    public final C0W9H h = new AbstractC2401321Ish() { // from class: X.0W9H
        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f LIZJ() {
            return this.c;
        }

        @Override // X.AbstractC2401321Ish, com.bytedance.webx.core.webview.IWebViewContainer
        public final void destroy() {
            InterfaceC822740W9d interfaceC822740W9d = this.c.g;
            if (interfaceC822740W9d != null) {
                interfaceC822740W9d.onDestroy();
            }
            super.destroy();
        }

        @Override // X.AbstractC2401321Ish, com.bytedance.webx.core.webview.IWebViewContainer
        public final void loadUrl(String str) {
            InterfaceC822740W9d interfaceC822740W9d;
            if (str != null && (interfaceC822740W9d = this.c.g) != null) {
                interfaceC822740W9d.loadUrl(str);
            }
            super.loadUrl(str);
        }
    };

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        C2332401GBn c2332401GBnLIZIZ;
        C822450W8a extendable = (C822450W8a) LIZ();
        Intrinsics.checkExpressionValueIsNotNull(extendable, "extendable");
        C822540W8j.LIZ(extendable.getExtendableWebViewClient(), new C822530W8i(this));
        LIZLLL("loadUrl", this.h, 8000);
        LIZLLL("destroy", this.h, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        WebViewContainer webViewContainer = (WebViewContainer) LIZ();
        if (!(webViewContainer instanceof WebKitView)) {
            webViewContainer = null;
        }
        WebKitView webKitView = (WebKitView) webViewContainer;
        if (webKitView != null) {
            IPiaLifeCycleService iPiaLifeCycleServiceLIZ = C1526070phq.LIZ();
            if (iPiaLifeCycleServiceLIZ != null) {
                c2332401GBnLIZIZ = iPiaLifeCycleServiceLIZ.LIZIZ(new C0W9I(webKitView.getHybridContext(), webKitView.getInitParams$hybrid_web_release()), "HybridKit");
            } else {
                c2332401GBnLIZIZ = null;
            }
            this.g = c2332401GBnLIZIZ;
            if (c2332401GBnLIZIZ != null) {
                c2332401GBnLIZIZ.LJI(webKitView);
            }
            InterfaceC822740W9d interfaceC822740W9d = this.g;
            if (interfaceC822740W9d != null) {
                InterfaceC831960Wdb bridgeService$hybrid_web_release = webKitView.getBridgeService$hybrid_web_release();
                if (bridgeService$hybrid_web_release != null) {
                    bridgeService$hybrid_web_release.LJ();
                }
                interfaceC822740W9d.LIZJ(null);
            }
        }
    }
}
