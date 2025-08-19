package X;

import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822850W9o extends C1538060q1B {
    public final InterfaceC822740W9d LIZIZ;
    public final C1517410pTs LIZJ;

    @Override // X.C1538060q1B
    public final void LJIIL(String str) {
        this.LIZJ.LJJIIJZLJL(str);
    }

    @Override // X.C1538060q1B
    public final void LJJ(WebView webView) {
        this.LIZIZ.onDestroy();
    }

    @Override // X.C1538060q1B
    public final void LJJIFFI(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZIZ.LJI(webView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C822850W9o(InterfaceC822740W9d innerLifeCycle) {
        super(null);
        Intrinsics.checkNotNullParameter(innerLifeCycle, "innerLifeCycle");
        this.LIZIZ = innerLifeCycle;
        this.LIZJ = new C1517410pTs();
    }

    @Override // X.C1538060q1B, X.InterfaceC1538090q1E
    public final void onPageFinished(View view, String str) {
        if (str != null) {
            this.LIZIZ.onLoadFinish();
        }
    }

    @Override // X.C1538060q1B
    public final void LJIIZILJ(WebView webView, String str) {
        if (str != null) {
            this.LIZIZ.loadUrl(str);
        }
        this.LIZJ.LJIIZILJ(webView, str);
    }

    @Override // X.C1538060q1B
    public final void LJIJJ(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            if (webResourceResponse == null) {
                this.LIZIZ.LIZ();
                return;
            }
            InterfaceC822740W9d interfaceC822740W9d = this.LIZIZ;
            webResourceResponse.getStatusCode();
            webResourceResponse.getReasonPhrase();
            interfaceC822740W9d.LIZ();
        }
    }

    @Override // X.C1538060q1B, X.InterfaceC1538090q1E
    public final void LJ(View view, String str, Bitmap bitmap, boolean z) {
        if (str != null) {
            this.LIZIZ.onLoadStart();
        }
    }
}
