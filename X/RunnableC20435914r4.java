package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14r4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20435914r4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C20433914qk a;

    public RunnableC20435914r4(C20433914qk c20433914qk) {
        this.a = c20433914qk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.LIZJ().getIIMSdkEnvService().getBridge().isWsConnected() && this.a.LIZJ().getIIMSdkEnvService().isLogin()) {
            C20433914qk c20433914qk = this.a;
            if (!c20433914qk.LIZLLL) {
                c20433914qk.LJ();
            }
        }
    }
}
