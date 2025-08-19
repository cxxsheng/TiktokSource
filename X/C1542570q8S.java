package X;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0q8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1542570q8S extends C0W87 {
    public final ContextProviderFactory b;

    public C1542570q8S(ContextProviderFactory contextProviderFactory) {
        this.b = contextProviderFactory;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C1542590q8U.LIZIZ(this.b);
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        ContextProviderFactory contextProviderFactory = this.b;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZIZ("webfinish");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJFF(contextProviderFactory);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ContextProviderFactory contextProviderFactory = this.b;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZIZ("webstart");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIIJ(contextProviderFactory);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String string;
        ContextProviderFactory contextProviderFactory = this.b;
        if (webResourceError != null) {
            int errorCode = webResourceError.getErrorCode();
            CharSequence description = webResourceError.getDescription();
            if (description != null) {
                string = description.toString();
            } else {
                string = null;
            }
            C1542590q8U.LIZ(contextProviderFactory, errorCode, string);
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIIIIZZ(contextProviderFactory);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        ContextProviderFactory contextProviderFactory = this.b;
        if (webResourceResponse != null) {
            int statusCode = webResourceResponse.getStatusCode();
            C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
            if (c1543000q99 != null) {
                ((ArrayList) c1543000q99.LJIIJ).add(Integer.valueOf(statusCode));
                List<String> list = c1543000q99.LJIIJJI;
                String reasonPhrase = webResourceResponse.getReasonPhrase();
                if (reasonPhrase == null) {
                    reasonPhrase = "";
                }
                ((ArrayList) list).add(reasonPhrase);
            }
            InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
            if (interfaceC1542580q8T != null) {
                interfaceC1542580q8T.LJIIZILJ(contextProviderFactory);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        ContextProviderFactory contextProviderFactory = this.b;
        if (sslError != null) {
            int primaryError = sslError.getPrimaryError();
            C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
            if (c1543000q99 != null) {
                ((ArrayList) c1543000q99.LJIIL).add(Integer.valueOf(primaryError));
            }
            InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
            if (interfaceC1542580q8T != null) {
                interfaceC1542580q8T.LJIJJ(contextProviderFactory);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        C1542590q8U.LIZ(this.b, i, str);
    }
}
