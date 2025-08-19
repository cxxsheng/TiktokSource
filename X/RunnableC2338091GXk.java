package X;

import android.webkit.WebView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class RunnableC2338091GXk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WebView a;
    public final /* synthetic */ C1549050qIu b;
    public final /* synthetic */ C1549030qIs c;
    public final /* synthetic */ C1GXY d;

    @Override // java.lang.Runnable
    public final void run() {
        C1GXZ c1gxzLJJIFFI;
        WebView webView = this.a;
        if (webView != null) {
            c1gxzLJJIFFI = this.d.LJJIFFI(webView);
        } else {
            c1gxzLJJIFFI = null;
        }
        WebView webView2 = this.a;
        if (webView2 != null && c1gxzLJJIFFI != null) {
            this.d.LJJIIJ(webView2, "containerError", null, this.b.LIZIZ());
            C1553440qPz.LIZ("MonitorCacheInfoHandler");
        } else {
            C2214831Bfa.LIZIZ(new C1GY7(this));
        }
    }

    public RunnableC2338091GXk(C1GXY c1gxy, WebView webView, C1549050qIu c1549050qIu, C1549030qIs c1549030qIs) {
        this.d = c1gxy;
        this.a = webView;
        this.b = c1549050qIu;
        this.c = c1549030qIs;
    }
}
