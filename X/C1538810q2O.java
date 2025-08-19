package X;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0q2O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538810q2O extends WebViewClient {
    public final /* synthetic */ C1538690q2C LIZ;

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    public C1538810q2O(C1538690q2C c1538690q2C) {
        this.LIZ = c1538690q2C;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(final WebView webView, String str) {
        String title;
        InterfaceC1498490ozM interfaceC1498490ozM;
        ViewGroup viewGroup;
        StringParam stringParam;
        super.onPageFinished(webView, str);
        this.LIZ.b.hideLoading();
        C1538560q1z c1538560q1z = this.LIZ.o;
        if ((c1538560q1z == null || (stringParam = c1538560q1z.LJII) == null || stringParam.getValue() == null) && webView != null && (title = webView.getTitle()) != null) {
            IContainer iContainer = this.LIZ.b;
            if ((iContainer instanceof InterfaceC1498490ozM) && (interfaceC1498490ozM = (InterfaceC1498490ozM) iContainer) != null) {
                interfaceC1498490ozM.setTitle(title);
            }
        }
        C1538690q2C c1538690q2C = this.LIZ;
        if (c1538690q2C.j && !c1538690q2C.k.booleanValue()) {
            C1538690q2C c1538690q2C2 = this.LIZ;
            if (Intrinsics.areEqual(c1538690q2C2.b.getViewType(), "page") && (viewGroup = c1538690q2C2.p) != null) {
                viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("white"));
            }
        }
        C1538690q2C c1538690q2C3 = this.LIZ;
        c1538690q2C3.b.onVisibleChange(true, Boolean.FALSE);
        InterfaceC1539430q3O interfaceC1539430q3O = c1538690q2C3.d;
        if (interfaceC1539430q3O != null) {
            interfaceC1539430q3O.LIZ(true);
        }
        this.LIZ.b.sendEvent(new C1539220q33(true));
        if (this.LIZ.l) {
            if (webView != null) {
                webView.clearHistory();
            }
            this.LIZ.l = false;
        }
        if (webView != null) {
            final C1538690q2C c1538690q2C4 = this.LIZ;
            c1538690q2C4.getClass();
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                c1538690q2C4.LJIIIIZZ(webView);
                return;
            }
            ViewGroup viewGroup2 = c1538690q2C4.p;
            if (viewGroup2 == null) {
                return;
            }
            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0q34
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1538690q2C4.LJIIIIZZ(webView);
                }
            });
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ViewGroup viewGroup;
        super.onPageStarted(webView, str, bitmap);
        if (!this.LIZ.j && !Intrinsics.areEqual(str, "about:blank") && (viewGroup = this.LIZ.p) != null) {
            viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        }
    }
}
