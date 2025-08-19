package X;

import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0fEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1123570fEe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1123470fEU a;

    public RunnableC1123570fEe(C1123470fEU c1123470fEU) {
        this.a = c1123470fEU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new LinearLayout.LayoutParams(-2, -2));
    }
}
