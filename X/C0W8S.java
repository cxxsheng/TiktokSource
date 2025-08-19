package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.lynx.hybrid.base.HybridKitError;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.hybrid.webkit.WebKitView;
import com.bytedance.lynx.hybrid.webkit.extension.basic.BasicExtension;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0W8S, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W8S extends AbstractC822500W8f<C0W8O> {
    public final C1562440qeV g = new C0W8P() { // from class: X.0qeV
        public boolean c;

        @Override // X.AbstractC822490W8e
        public final AbstractC822500W8f<?> LIZJ() {
            return this.d;
        }

        @Override // X.C0W8P
        public final WebResourceResponse LJIJJLI(WebView webView, String str) {
            return super.LJIJJLI(webView, str);
        }

        @Override // X.C0W8P
        public final void LJFF(WebView webView, String str) {
            InterfaceC831960Wdb bridgeService$hybrid_web_release;
            super.LJFF(webView, str);
            if (!(webView instanceof WebKitView)) {
                webView = null;
            }
            WebKitView webKitView = (WebKitView) webView;
            if (webKitView != null && str != null && (bridgeService$hybrid_web_release = webKitView.getBridgeService$hybrid_web_release()) != null) {
                bridgeService$hybrid_web_release.LIZLLL();
            }
        }

        @Override // X.C0W8P
        public final boolean LJIILLIIL(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            boolean z = webView instanceof WebKitView;
            if (z && webView != null) {
                C595820NIj.LIZIZ("onRenderProcessGone", null, null, 6);
            }
            boolean zLJIILLIIL = super.LJIILLIIL(webView, renderProcessGoneDetail);
            if (!z) {
                webView = null;
            }
            WebKitView webKitView = (WebKitView) webView;
            if (webKitView != null) {
                webKitView.getInitParams$hybrid_web_release();
            }
            return zLJIILLIIL;
        }

        @Override // X.C0W8P
        public final boolean LJJ(WebView webView, WebResourceRequest webResourceRequest) {
            if (super.LJJ(webView, webResourceRequest)) {
                return true;
            }
            if (!(webView instanceof WebKitView)) {
                webView = null;
            }
            WebKitView webKitView = (WebKitView) webView;
            if (webKitView != null) {
                webKitView.getNavigationServiceProtocol$hybrid_web_release();
                return false;
            }
            return false;
        }

        @Override // X.C0W8P
        public final void LJII(WebView webView, String str) {
            WebView webView2;
            super.LJII(webView, str);
            WebViewMonitorHelper.getInstance().onPageFinished(webView, str);
            boolean z = webView instanceof WebKitView;
            if (!z) {
                webView2 = null;
            } else {
                webView2 = webView;
            }
            WebKitView webKitView = (WebKitView) webView2;
            if (webKitView != null) {
                IHybridKitLifeCycle webKitLifeCycle$hybrid_web_release = webKitView.getWebKitLifeCycle$hybrid_web_release();
                if (webKitLifeCycle$hybrid_web_release != null) {
                    webKitLifeCycle$hybrid_web_release.onLoadFinish(webKitView);
                }
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageFinished, url:");
                sb.append(str);
                C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
            }
            if (!z) {
                webView = null;
            }
            WebKitView webKitView2 = (WebKitView) webView;
            if (webKitView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("javascript:(function () {    window.reactId = '");
                sb2.append(webKitView2.getHybridContext().getContainerId());
                sb2.append("';");
                sb2.append("})();");
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webKitView2, StringBuilderCache.release(sb2));
            }
            if (!this.c && str != null) {
                Uri.parse(str);
            }
            this.c = false;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
        @Override // X.C0W8P
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LJJI(android.webkit.WebView r5, java.lang.String r6) {
            /*
                r4 = this;
                boolean r2 = r5 instanceof com.bytedance.lynx.hybrid.webkit.WebKitView
                r3 = 0
                if (r2 != 0) goto L6f
                r0 = r3
            L6:
                com.bytedance.lynx.hybrid.webkit.WebKitView r0 = (com.bytedance.lynx.hybrid.webkit.WebKitView) r0
                if (r0 == 0) goto L6d
                com.bytedance.lynx.hybrid.webkit.WebKitInitParams r0 = r0.getInitParams$hybrid_web_release()
                if (r0 == 0) goto L6d
                java.lang.Boolean r1 = r0.LJII
            L12:
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L2c
                if (r6 == 0) goto L6b
                X.0qf8 r0 = com.bytedance.lynx.hybrid.HybridEnvironment.LJI
                r0.getClass()
                com.bytedance.lynx.hybrid.HybridEnvironment r0 = X.C1562830qf8.LIZ()
                com.bytedance.lynx.hybrid.base.BaseInfoConfig r0 = r0.LIZLLL
                if (r0 == 0) goto L6b
                r0.applyAppendCommonParamsUrl(r6)
            L2c:
                if (r2 != 0) goto L69
                r2 = r3
            L2f:
                com.bytedance.lynx.hybrid.webkit.WebKitView r2 = (com.bytedance.lynx.hybrid.webkit.WebKitView) r2
                if (r2 == 0) goto L54
                X.0NIk r0 = X.C595820NIj.LIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "shouldOverrideUrlLoading, url:"
                r1.append(r0)
                r1.append(r6)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r0 = 6
                X.C595820NIj.LIZIZ(r1, r3, r3, r0)
                if (r6 == 0) goto L54
                X.0Wdb r0 = r2.getBridgeService$hybrid_web_release()
                if (r0 == 0) goto L54
                r0.LJFF()
            L54:
                X.0qf8 r0 = com.bytedance.lynx.hybrid.HybridEnvironment.LJI
                r0.getClass()
                com.bytedance.lynx.hybrid.HybridEnvironment r0 = X.C1562830qf8.LIZ()
                com.bytedance.lynx.hybrid.base.BaseInfoConfig r0 = r0.LIZLLL
                if (r0 == 0) goto L71
                boolean r0 = r0.applyCommonShouldOverrideUrl(r5, r6)
                if (r0 == 0) goto L71
                r0 = 1
                return r0
            L69:
                r2 = r5
                goto L2f
            L6b:
                r6 = r3
                goto L2c
            L6d:
                r1 = r3
                goto L12
            L6f:
                r0 = r5
                goto L6
            L71:
                boolean r0 = super.LJJI(r5, r6)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1562440qeV.LJJI(android.webkit.WebView, java.lang.String):boolean");
        }

        /* JADX WARN: Code restructure failed: missing block: B:91:0x01b4, code lost:
        
            if (r3 != null) goto L92;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0258  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0276  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x0283  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x02b7  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x02cd  */
        @Override // X.C0W8P
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final android.webkit.WebResourceResponse LJIJJ(android.webkit.WebView r25, android.webkit.WebResourceRequest r26) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 764
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1562440qeV.LJIJJ(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
        }

        @Override // X.C0W8P
        public final void LJIIIIZZ(WebView webView, String str, Bitmap bitmap) {
            WebView webView2;
            InterfaceC831960Wdb bridgeService$hybrid_web_release;
            if (!(webView instanceof WebKitView)) {
                webView2 = null;
            } else {
                webView2 = webView;
            }
            WebKitView webKitView = (WebKitView) webView2;
            if (webKitView != null) {
                if (str != null && (bridgeService$hybrid_web_release = webKitView.getBridgeService$hybrid_web_release()) != null) {
                    bridgeService$hybrid_web_release.LLJI();
                }
                webKitView.getNavigationServiceProtocol$hybrid_web_release();
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageStarted, url:");
                sb.append(str);
                C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
            }
            super.LJIIIIZZ(webView, str, bitmap);
            WebViewMonitorHelper.getInstance().onPageStarted(webView, str, bitmap);
        }

        @Override // X.C0W8P
        public final void LJIILL(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            WebView webView2;
            String string;
            String string2;
            this.c = true;
            if (!(webView instanceof WebKitView)) {
                webView2 = null;
            } else {
                webView2 = webView;
            }
            WebKitView webKitView = (WebKitView) webView2;
            if (webKitView != null) {
                String containerId = webKitView.getHybridContext().getContainerId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedSslError, error:");
                if (sslError != null) {
                    string = sslError.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                String strRelease = StringBuilderCache.release(sb);
                String str = webKitView.getHybridContext().LIZJ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = webKitView.getHybridContext().LIZIZ;
                if (str3 != null) {
                    str2 = str3;
                }
                C1562740qez.LIZJ(webKitView, containerId, new ContainerError(205, strRelease, str, str2));
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onReceivedSslError, error:");
                if (sslError != null) {
                    string2 = sslError.toString();
                } else {
                    string2 = null;
                }
                sb2.append(string2);
                C595820NIj.LIZIZ(StringBuilderCache.release(sb2), null, null, 6);
            }
            super.LJIILL(webView, sslErrorHandler, sslError);
        }

        @Override // X.C0W8P
        public final void LJIILIIL(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            WebView webView2;
            Integer numValueOf;
            String reasonPhrase;
            Uri url;
            Boolean boolValueOf;
            String reasonPhrase2;
            if (!(webView instanceof WebKitView)) {
                webView2 = null;
            } else {
                webView2 = webView;
            }
            WebKitView webKitView = (WebKitView) webView2;
            if (webKitView != null) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    this.c = true;
                    String containerId = webKitView.getHybridContext().getContainerId();
                    String str = "";
                    if (webResourceResponse == null || (reasonPhrase2 = webResourceResponse.getReasonPhrase()) == null) {
                        reasonPhrase2 = "";
                    }
                    String str2 = webKitView.getHybridContext().LIZJ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = webKitView.getHybridContext().LIZIZ;
                    if (str3 != null) {
                        str = str3;
                    }
                    C1562740qez.LIZJ(webKitView, containerId, new ContainerError(206, reasonPhrase2, str2, str));
                }
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError, errorCode:");
                if (webResourceResponse != null) {
                    numValueOf = Integer.valueOf(webResourceResponse.getStatusCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", ");
                sb.append("reason:");
                if (webResourceResponse != null) {
                    reasonPhrase = webResourceResponse.getReasonPhrase();
                } else {
                    reasonPhrase = null;
                }
                sb.append(reasonPhrase);
                sb.append(", ");
                sb.append("failingUrl:");
                if (webResourceRequest != null) {
                    url = webResourceRequest.getUrl();
                } else {
                    url = null;
                }
                sb.append(url);
                sb.append(", ");
                sb.append("isForMainFrame:");
                if (webResourceRequest != null) {
                    boolValueOf = Boolean.valueOf(webResourceRequest.isForMainFrame());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
            }
            super.LJIILIIL(webView, webResourceRequest, webResourceResponse);
            WebViewMonitorHelper.getInstance().handleRequestHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // X.C0W8P
        public final void LJIIJJI(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            WebView webView2;
            Integer numValueOf;
            CharSequence description;
            Uri url;
            Boolean boolValueOf;
            Integer numValueOf2;
            CharSequence description2;
            Integer numValueOf3;
            CharSequence description3;
            CharSequence description4;
            if (!(webView instanceof WebKitView)) {
                webView2 = null;
            } else {
                webView2 = webView;
            }
            WebKitView webKitView = (WebKitView) webView2;
            if (webKitView != null) {
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    IHybridKitLifeCycle webKitLifeCycle$hybrid_web_release = webKitView.getWebKitLifeCycle$hybrid_web_release();
                    String str = "";
                    if (webKitLifeCycle$hybrid_web_release != null) {
                        String webUrl$hybrid_web_release = webKitView.getWebUrl$hybrid_web_release();
                        if (webUrl$hybrid_web_release == null) {
                            webUrl$hybrid_web_release = "";
                        }
                        HybridKitError hybridKitError = new HybridKitError();
                        hybridKitError.LIZ = 207;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("errorCode:");
                        if (webResourceError != null) {
                            numValueOf3 = Integer.valueOf(webResourceError.getErrorCode());
                        } else {
                            numValueOf3 = null;
                        }
                        sb.append(numValueOf3);
                        sb.append(", ");
                        sb.append("description:");
                        if (webResourceError != null) {
                            description3 = webResourceError.getDescription();
                        } else {
                            description3 = null;
                        }
                        sb.append(description3);
                        sb.append(' ');
                        hybridKitError.LIZIZ = StringBuilderCache.release(sb);
                        if (webResourceError != null) {
                            webResourceError.getErrorCode();
                            description4 = webResourceError.getDescription();
                        } else {
                            description4 = null;
                        }
                        String.valueOf(description4);
                        webKitLifeCycle$hybrid_web_release.onLoadFailed(webKitView, webUrl$hybrid_web_release, hybridKitError);
                    }
                    String containerId = webKitView.getHybridContext().getContainerId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("errorCode:");
                    if (webResourceError != null) {
                        numValueOf2 = Integer.valueOf(webResourceError.getErrorCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb2.append(numValueOf2);
                    sb2.append(", ");
                    sb2.append("description:");
                    if (webResourceError != null) {
                        description2 = webResourceError.getDescription();
                    } else {
                        description2 = null;
                    }
                    sb2.append(description2);
                    sb2.append(' ');
                    String strRelease = StringBuilderCache.release(sb2);
                    String str2 = webKitView.getHybridContext().LIZJ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = webKitView.getHybridContext().LIZIZ;
                    if (str3 != null) {
                        str = str3;
                    }
                    C1562740qez.LIZJ(webKitView, containerId, new ContainerError(205, strRelease, str2, str));
                }
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onReceivedError, errorCode:");
                if (webResourceError != null) {
                    numValueOf = Integer.valueOf(webResourceError.getErrorCode());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                sb3.append(", ");
                sb3.append("description:");
                if (webResourceError != null) {
                    description = webResourceError.getDescription();
                } else {
                    description = null;
                }
                sb3.append(description);
                sb3.append(", ");
                sb3.append("failingUrl:");
                if (webResourceRequest != null) {
                    url = webResourceRequest.getUrl();
                } else {
                    url = null;
                }
                sb3.append(url);
                sb3.append(", ");
                sb3.append("isForMainFrame:");
                if (webResourceRequest != null) {
                    boolValueOf = Boolean.valueOf(webResourceRequest.isForMainFrame());
                } else {
                    boolValueOf = null;
                }
                sb3.append(boolValueOf);
                C595820NIj.LIZIZ(StringBuilderCache.release(sb3), null, null, 6);
            }
            if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                this.c = true;
            }
            super.LJIIJJI(webView, webResourceRequest, webResourceError);
            WebViewMonitorHelper.getInstance().handleRequestError(webView, webResourceRequest, webResourceError);
        }

        @Override // X.C0W8P
        public final void LJIIL(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            super.LJIIL(webView, httpAuthHandler, str, str2);
            if ((webView instanceof WebKitView) && webView != null) {
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedHttpAuthRequest, host:");
                sb.append(str);
                sb.append(", realm:");
                sb.append(str2);
                C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
            }
        }

        @Override // X.C0W8P
        public final void LJIIJ(WebView webView, int i, String str, String str2) {
            WebView webView2;
            this.c = true;
            if (!(webView instanceof WebKitView)) {
                webView2 = null;
            } else {
                webView2 = webView;
            }
            WebKitView webKitView = (WebKitView) webView2;
            if (webKitView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError, errorCode:");
                sb.append(i);
                sb.append(", description:");
                sb.append(str);
                sb.append(", failingUrl:");
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                IHybridKitLifeCycle webKitLifeCycle$hybrid_web_release = webKitView.getWebKitLifeCycle$hybrid_web_release();
                String str3 = "";
                if (webKitLifeCycle$hybrid_web_release != null) {
                    String webUrl$hybrid_web_release = webKitView.getWebUrl$hybrid_web_release();
                    if (webUrl$hybrid_web_release == null) {
                        webUrl$hybrid_web_release = "";
                    }
                    HybridKitError hybridKitError = new HybridKitError();
                    hybridKitError.LIZ = 205;
                    hybridKitError.LIZIZ = strRelease;
                    webKitLifeCycle$hybrid_web_release.onLoadFailed(webKitView, webUrl$hybrid_web_release, hybridKitError);
                }
                webKitView.getNavigationServiceProtocol$hybrid_web_release();
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                C595820NIj.LIZIZ(strRelease, LogLevel.E, null, 4);
                String containerId = webKitView.getHybridContext().getContainerId();
                String str4 = webKitView.getHybridContext().LIZJ;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = webKitView.getHybridContext().LIZIZ;
                if (str5 != null) {
                    str3 = str5;
                }
                C1562740qez.LIZJ(webKitView, containerId, new ContainerError(205, strRelease, str4, str3));
            }
            super.LJIIJ(webView, i, str, str2);
            WebViewMonitorHelper.getInstance().handleRequestError(webView, i, str, str2);
        }
    };
    public final /* synthetic */ BasicExtension h;

    @Override // X.AbstractC822500W8f
    public final boolean LIZIZ() {
        return this.h.d;
    }

    @Override // X.AbstractC822500W8f
    public final void LIZJ() {
        LIZLLL("onPageFinished", this.g, 8000);
        LIZLLL("onReceivedError", this.g, 8000);
        LIZLLL("onReceivedHttpError", this.g, 8000);
        LIZLLL("onReceivedHttpAuthRequest", this.g, 8000);
        LIZLLL("onReceivedSslError", this.g, 8000);
        LIZLLL("onPageStarted", this.g, 8000);
        LIZLLL("shouldOverrideUrlLoading", this.g, 8000);
        LIZLLL("onLoadResource", this.g, 8000);
        LIZLLL("shouldInterceptRequest", this.g, 8000);
        LIZLLL("onRenderProcessGone", this.g, 8000);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qeV] */
    public C0W8S(BasicExtension basicExtension) {
        this.h = basicExtension;
    }
}
