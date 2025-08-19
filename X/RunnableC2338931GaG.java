package X;

import android.webkit.WebView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2338931GaG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C2338941GaH b;

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.b.LIZLLL;
        if (webView != null) {
            webView.evaluateJavascript(this.a, null);
        }
    }

    public RunnableC2338931GaG(C2338941GaH c2338941GaH, String str) {
        this.b = c2338941GaH;
        this.a = str;
    }
}
