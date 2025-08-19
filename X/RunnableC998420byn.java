package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0byn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC998420byn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C998430byo a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ NearbyC2FmpManager c;

    public RunnableC998420byn(C998430byo c998430byo, Runnable runnable, NearbyC2FmpManager nearbyC2FmpManager) {
        this.a = c998430byo;
        this.b = runnable;
        this.c = nearbyC2FmpManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C998430byo c998430byo = this.a;
        if (c998430byo.LJ) {
            return;
        }
        c998430byo.LJ = true;
        this.b.run();
        C998430byo c998430byo2 = this.a;
        c998430byo2.LIZ.LIZ(c998430byo2.LIZLLL);
        this.a.LJFF = null;
        NearbyC2FmpManager nearbyC2FmpManager = this.c;
        if (nearbyC2FmpManager != null) {
            nearbyC2FmpManager.LJJLIIIJILLIZJL = true;
            for (InterfaceC987530bhE interfaceC987530bhE : nearbyC2FmpManager.LJIILL()) {
                if (interfaceC987530bhE != null) {
                    interfaceC987530bhE.LJIIJ();
                }
            }
        }
    }
}
