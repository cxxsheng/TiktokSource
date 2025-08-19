package X;

import android.graphics.Bitmap;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.lynx.hybrid.webkit.WebKitInitParams;
import com.bytedance.lynx.hybrid.webkit.WebKitView;
import com.bytedance.lynx.hybrid.webkit.extension.basic.BasicExtension;
import com.bytedance.webx.core.webview.WebViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W8Y, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W8Y extends AbstractC822500W8f<C1545750qDa> {
    public final C822660W8v g = new AbstractC1545760qDb() { // from class: X.0W8v
        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f<?> LIZJ() {
            return this.c;
        }

        @Override // X.AbstractC1545760qDb
        public final Bitmap LIZLLL() {
            WebKitInitParams initParams$hybrid_web_release;
            Bitmap bitmapLIZLLL = super.LIZLLL();
            WebViewContainer webViewContainer = (WebViewContainer) this.c.h.LIZ();
            Boolean bool = null;
            if (!(webViewContainer instanceof WebKitView)) {
                webViewContainer = null;
            }
            WebKitView webKitView = (WebKitView) webViewContainer;
            if (webKitView != null && (initParams$hybrid_web_release = webKitView.getInitParams$hybrid_web_release()) != null) {
                bool = initParams$hybrid_web_release.LJI;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE) && bitmapLIZLLL != null) {
                return bitmapLIZLLL;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        }

        @Override // X.AbstractC1545760qDb
        public final void LJIJJLI(WebView webView, int i) {
            super.LJIJJLI(webView, i);
            WebViewMonitorHelper.getInstance().onProgressChanged(webView, i);
        }
    };
    public final /* synthetic */ BasicExtension h;

    @Override // X.AbstractC822500W8f
    public final boolean LIZIZ() {
        return this.h.d;
    }

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        LIZLLL("onProgressChanged", this.g, 8000);
        LIZLLL("getDefaultVideoPoster", this.g, 8000);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0W8v] */
    public C0W8Y(BasicExtension basicExtension) {
        this.h = basicExtension;
    }
}
