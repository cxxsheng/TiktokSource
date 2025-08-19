package X;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceExtension;

/* renamed from: X.0W8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822550W8k extends AbstractC822500W8f<C0W8O> {
    public final C822560W8l g = new C0W8P() { // from class: X.0W8l
        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f<?> LIZJ() {
            return this.c;
        }

        @Override // X.C0W8P
        public final void LJII(WebView webView, String str) {
            super.LJII(webView, str);
            this.c.h.LJ().LJ(webView);
        }

        @Override // X.C0W8P
        public final WebResourceResponse LJIJJ(WebView webView, WebResourceRequest webResourceRequest) {
            return this.c.h.LJ().LIZLLL(webView, webResourceRequest, super.LJIJJ(webView, webResourceRequest));
        }

        @Override // X.C0W8P
        public final void LIZLLL(WebView webView, String str, boolean z) {
            super.LIZLLL(webView, str, z);
            this.c.h.LJ().LIZ(str);
        }

        @Override // X.C0W8P
        public final void LJIIIIZZ(WebView webView, String str, Bitmap bitmap) {
            super.LJIIIIZZ(webView, str, bitmap);
            this.c.h.LJ().LIZJ(webView);
        }
    };
    public final /* synthetic */ AdLpSecResourceExtension h;

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        LIZLLL("doUpdateVisitedHistory", this.g, 8000);
        LIZLLL("shouldInterceptRequest", this.g, 8000);
        LIZLLL("onPageFinished", this.g, 8000);
        LIZLLL("onPageStarted", this.g, 8000);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0W8l] */
    public C822550W8k(AdLpSecResourceExtension adLpSecResourceExtension) {
        this.h = adLpSecResourceExtension;
    }
}
