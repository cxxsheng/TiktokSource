package X;

import android.content.Intent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;

/* renamed from: X.0OZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC625830OZu implements Runnable {
    public CallbackRunnable _d_p;
    public int a;
    public Intent b;
    public PrivacyCertManager.CertUnit c;
    public final /* synthetic */ C625770OZo d;

    @Override // java.lang.Runnable
    public final void run() {
        PrivacyCertManager.getInstance().saveCert(0, this.c);
        C625770OZo c625770OZo = this.d;
        c625770OZo.p = this.b;
        int i = this.a;
        c625770OZo.E = i;
        c625770OZo.LJFF(i, false);
        PrivacyCertManager.getInstance().popCert(0);
    }

    public RunnableC625830OZu(C625770OZo c625770OZo) {
        this.d = c625770OZo;
    }
}
