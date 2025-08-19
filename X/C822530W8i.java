package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.webx.event.EventManager;
import java.io.InputStream;
import java.util.Map;

/* renamed from: X.0W8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822530W8i extends AbstractC822500W8f<C0W8O> {
    public final C822730W9c g = new C0W8P() { // from class: X.0W9c
        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f LIZJ() {
            return this.c;
        }

        @Override // X.C0W8P
        public final WebResourceResponse LJIJJLI(WebView webView, String str) {
            return super.LJIJJLI(webView, str);
        }

        @Override // X.C0W8P
        public final boolean LJJI(WebView webView, String str) {
            return super.LJJI(webView, str);
        }

        @Override // X.C0W8P
        public final void LJII(WebView webView, String str) {
            InterfaceC822740W9d interfaceC822740W9d;
            if (str != null && (interfaceC822740W9d = this.c.h.g) != null) {
                interfaceC822740W9d.onLoadFinish();
            }
            super.LJII(webView, str);
        }

        @Override // X.C0W8P
        public final boolean LJJ(WebView webView, WebResourceRequest webResourceRequest) {
            InterfaceC822740W9d interfaceC822740W9d;
            if (webResourceRequest != null && webResourceRequest.isForMainFrame() && (interfaceC822740W9d = this.c.h.g) != null) {
                interfaceC822740W9d.LIZLLL(webResourceRequest.getUrl().toString());
            }
            return super.LJJ(webView, webResourceRequest);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14, types: [X.0WA1] */
        @Override // X.C0W8P
        public final WebResourceResponse LJIJJ(WebView webView, final WebResourceRequest webResourceRequest) {
            InterfaceC822740W9d interfaceC822740W9d;
            InterfaceC822740W9d interfaceC822740W9d2;
            C0WA1 c0wa1;
            if (webResourceRequest != null && (interfaceC822740W9d = this.c.h.g) != null && interfaceC822740W9d.LJ(webResourceRequest.getUrl()) && (interfaceC822740W9d2 = this.c.h.g) != null) {
                InterfaceC1526160phz interfaceC1526160phz = new InterfaceC1526160phz() { // from class: X.0W9e
                    @Override // X.InterfaceC1526160phz
                    public final /* synthetic */ Map getOptions() {
                        return null;
                    }

                    @Override // X.InterfaceC1526160phz
                    public final Map<String, String> getRequestHeaders() {
                        return webResourceRequest.getRequestHeaders();
                    }

                    @Override // X.InterfaceC1526160phz
                    public final Uri getUrl() {
                        return webResourceRequest.getUrl();
                    }

                    @Override // X.InterfaceC1526160phz
                    public final boolean isForMainFrame() {
                        return webResourceRequest.isForMainFrame();
                    }
                };
                C0WAR c0warLIZIZ = interfaceC822740W9d2.LIZIZ(interfaceC1526160phz);
                if (c0warLIZIZ != null) {
                    this.c.h.getClass();
                    return new WebResourceResponse(c0warLIZIZ.getMimeType(), c0warLIZIZ.LIZIZ(), c0warLIZIZ.getData());
                }
                final WebResourceResponse webResourceResponseLJIJJ = super.LJIJJ(webView, webResourceRequest);
                if (webResourceResponseLJIJJ != null) {
                    C0W9G c0w9g = this.c.h;
                    final LoadFrom loadFrom = LoadFrom.Auto;
                    c0w9g.getClass();
                    c0wa1 = new C0WAR() { // from class: X.0WA1
                        @Override // X.C0WAR
                        public final LoadFrom LIZ() {
                            return loadFrom;
                        }

                        @Override // X.C0WAR
                        public final String LIZIZ() {
                            return webResourceResponseLJIJJ.getEncoding();
                        }

                        @Override // X.C0WAR
                        public final InputStream getData() {
                            return webResourceResponseLJIJJ.getData();
                        }

                        @Override // X.C0WAR
                        public final Map<String, String> getHeaders() {
                            return webResourceResponseLJIJJ.getResponseHeaders();
                        }

                        @Override // X.C0WAR
                        public final String getMimeType() {
                            return webResourceResponseLJIJJ.getMimeType();
                        }

                        @Override // X.C0WAR
                        public final int getStatusCode() {
                            return webResourceResponseLJIJJ.getStatusCode();
                        }

                        @Override // X.C0WAR
                        public final String getReasonPhrase() {
                            String reasonPhrase = webResourceResponseLJIJJ.getReasonPhrase();
                            if (reasonPhrase == null) {
                                return "";
                            }
                            return reasonPhrase;
                        }
                    };
                } else {
                    c0wa1 = null;
                }
                C0WAR c0warLJFF = interfaceC822740W9d2.LJFF(interfaceC1526160phz, c0wa1);
                if (c0warLJFF != null) {
                    this.c.h.getClass();
                    return new WebResourceResponse(c0warLJFF.getMimeType(), c0warLJFF.LIZIZ(), c0warLJFF.getData());
                }
                return webResourceResponseLJIJJ;
            }
            return super.LJIJJ(webView, webResourceRequest);
        }

        @Override // X.C0W8P
        public final void LJIIIIZZ(WebView webView, String str, Bitmap bitmap) {
            InterfaceC822740W9d interfaceC822740W9d;
            if (str != null && (interfaceC822740W9d = this.c.h.g) != null) {
                interfaceC822740W9d.onLoadStart();
            }
            super.LJIIIIZZ(webView, str, bitmap);
        }

        @Override // X.C0W8P
        public final void LJIIJJI(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                if (webResourceError == null) {
                    InterfaceC822740W9d interfaceC822740W9d = this.c.h.g;
                    if (interfaceC822740W9d != null) {
                        interfaceC822740W9d.LIZ();
                    }
                } else {
                    InterfaceC822740W9d interfaceC822740W9d2 = this.c.h.g;
                    if (interfaceC822740W9d2 != null) {
                        webResourceError.getErrorCode();
                        webResourceError.getDescription().toString();
                        interfaceC822740W9d2.LIZ();
                    }
                }
            }
            super.LJIIJJI(webView, webResourceRequest, webResourceError);
        }

        @Override // X.C0W8P
        public final void LJIILIIL(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                if (webResourceResponse == null) {
                    InterfaceC822740W9d interfaceC822740W9d = this.c.h.g;
                    if (interfaceC822740W9d != null) {
                        interfaceC822740W9d.LIZ();
                    }
                } else {
                    InterfaceC822740W9d interfaceC822740W9d2 = this.c.h.g;
                    if (interfaceC822740W9d2 != null) {
                        webResourceResponse.getStatusCode();
                        webResourceResponse.getReasonPhrase();
                        interfaceC822740W9d2.LIZ();
                    }
                }
            }
            super.LJIILIIL(webView, webResourceRequest, webResourceResponse);
        }

        @Override // X.C0W8P
        public final void LJIIJ(WebView webView, int i, String str, String str2) {
            super.LJIIJ(webView, i, str, str2);
        }
    };
    public final /* synthetic */ C0W9G h;

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        LIZLLL("onPageStarted", this.g, 7000);
        LIZLLL("shouldOverrideUrlLoading", this.g, 7000);
        EventManager.LIZJ(this.a, "onPageFinished", this.g, 8000);
        EventManager.LIZJ(this.a, "shouldInterceptRequest", this.g, 8000);
        EventManager.LIZJ(this.a, "onReceivedError", this.g, 8000);
        EventManager.LIZJ(this.a, "onReceivedHttpError", this.g, 8000);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0W9c] */
    public C822530W8i(C0W9G c0w9g) {
        this.h = c0w9g;
    }
}
