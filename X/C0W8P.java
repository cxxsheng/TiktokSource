package X;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.webx.event.EventManager;

/* renamed from: X.0W8P, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0W8P extends AbstractC822490W8e<C0W8O> implements C0W8M {
    public void LJFF(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onLoadResource");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJFF(webView, str);
        } else {
            LIZ().LJI(webView, str);
        }
    }

    public final void LJI(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onPageCommitVisible");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJI(webView, str);
        } else {
            LIZ().LJII(webView, str);
        }
    }

    public final void LJIIIZ(WebView webView, ClientCertRequest clientCertRequest) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedClientCertRequest");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIIIZ(webView, clientCertRequest);
        } else {
            LIZ().LJIIIIZZ(webView, clientCertRequest);
        }
    }

    public boolean LJIILLIIL(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onRenderProcessGone");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            return ((C0W8P) abstractC822490W8eLIZ).LJIILLIIL(webView, renderProcessGoneDetail);
        }
        return LIZ().LJIILL(webView, renderProcessGoneDetail);
    }

    public WebResourceResponse LJIJJ(WebView webView, WebResourceRequest webResourceRequest) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "shouldInterceptRequest");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            return ((C0W8P) abstractC822490W8eLIZ).LJIJJ(webView, webResourceRequest);
        }
        return LIZ().LJIJJ(webView, webResourceRequest);
    }

    public WebResourceResponse LJIJJLI(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "shouldInterceptRequest");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            return ((C0W8P) abstractC822490W8eLIZ).LJIJJLI(webView, str);
        }
        return LIZ().LJIJJLI(webView, str);
    }

    public final boolean LJIL(WebView webView, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "shouldOverrideKeyEvent");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            return ((C0W8P) abstractC822490W8eLIZ).LJIL(webView, keyEvent);
        }
        return LIZ().LJIL(webView, keyEvent);
    }

    public boolean LJJ(WebView webView, WebResourceRequest webResourceRequest) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "shouldOverrideUrlLoading");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            return ((C0W8P) abstractC822490W8eLIZ).LJJ(webView, webResourceRequest);
        }
        return LIZ().LJJ(webView, webResourceRequest);
    }

    public boolean LJJI(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "shouldOverrideUrlLoading");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            return ((C0W8P) abstractC822490W8eLIZ).LJJI(webView, str);
        }
        return LIZ().LJJI(webView, str);
    }

    @Override // X.C0W8M
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onUnhandledKeyEvent");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).onUnhandledKeyEvent(webView, keyEvent);
        } else {
            LIZ().LJIJI(webView, keyEvent);
        }
    }

    public void LJII(WebView webView, String str) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onPageFinished");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJII(webView, str);
            return;
        }
        C0W8O c0w8oLIZ = LIZ();
        c0w8oLIZ.getClass();
        C0W8O.LIZJ(c0w8oLIZ, webView, str);
    }

    public void LIZLLL(WebView webView, String str, boolean z) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "doUpdateVisitedHistory");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LIZLLL(webView, str, z);
        } else {
            LIZ().LJ(webView, str, z);
        }
    }

    public final void LJ(WebView webView, Message message, Message message2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onFormResubmission");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJ(webView, message, message2);
        } else {
            LIZ().LJFF(webView, message, message2);
        }
    }

    public void LJIIJJI(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedError");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIIJJI(webView, webResourceRequest, webResourceError);
        } else {
            LIZ().LJIIJ(webView, webResourceRequest, webResourceError);
        }
    }

    public void LJIILIIL(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedHttpError");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIILIIL(webView, webResourceRequest, webResourceResponse);
        } else {
            LIZ().LJIIL(webView, webResourceRequest, webResourceResponse);
        }
    }

    public void LJIILL(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedSslError");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIILL(webView, sslErrorHandler, sslError);
        } else {
            LIZ().LJIILJJIL(webView, sslErrorHandler, sslError);
        }
    }

    public final void LJIJ(WebView webView, float f, float f2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onScaleChanged");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIJ(webView, f, f2);
        } else {
            LIZ().LJIIZILJ(webView, f, f2);
        }
    }

    public final void LJIJI(WebView webView, Message message, Message message2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onTooManyRedirects");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIJI(webView, message, message2);
        } else {
            LIZ().LJIJ(webView, message, message2);
        }
    }

    public void LJIIIIZZ(WebView webView, String str, Bitmap bitmap) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onPageStarted");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIIIIZZ(webView, str, bitmap);
            return;
        }
        C0W8O c0w8oLIZ = LIZ();
        c0w8oLIZ.getClass();
        C0W8O.LIZLLL(c0w8oLIZ, webView, str, bitmap);
    }

    public void LJIIJ(WebView webView, int i, String str, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedError");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIIJ(webView, i, str, str2);
        } else {
            LIZ().LJIIIZ(webView, i, str, str2);
        }
    }

    public void LJIIL(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedHttpAuthRequest");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIIL(webView, httpAuthHandler, str, str2);
        } else {
            LIZ().LJIIJJI(webView, httpAuthHandler, str, str2);
        }
    }

    public final void LJIILJJIL(WebView webView, String str, String str2, String str3) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onReceivedLoginRequest");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIILJJIL(webView, str, str2, str3);
        } else {
            LIZ().LJIILIIL(webView, str, str2, str3);
        }
    }

    public final void LJIIZILJ(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "onSafeBrowsingHit");
        if (abstractC822490W8eLIZ instanceof C0W8P) {
            ((C0W8P) abstractC822490W8eLIZ).LJIIZILJ(webView, webResourceRequest, i, safeBrowsingResponse);
        } else {
            LIZ().LJIILLIIL(webView, webResourceRequest, i, safeBrowsingResponse);
        }
    }
}
