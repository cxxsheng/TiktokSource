package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0byp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC998440byp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C998450byq a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ NearbyC2FmpManager c;

    public RunnableC998440byp(C998450byq c998450byq, Runnable runnable, NearbyC2FmpManager nearbyC2FmpManager) {
        this.a = c998450byq;
        this.b = runnable;
        this.c = nearbyC2FmpManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C998450byq c998450byq = this.a;
        if (c998450byq.LJ) {
            return;
        }
        c998450byq.LJ = true;
        this.b.run();
        C998450byq c998450byq2 = this.a;
        c998450byq2.LJFF = null;
        c998450byq2.LIZ.LIZ(c998450byq2.LIZLLL);
        NearbyC2FmpManager nearbyC2FmpManager = this.c;
        if (nearbyC2FmpManager != null) {
            nearbyC2FmpManager.LJJLIIIJ = true;
            List<InterfaceC987530bhE> listLJIILL = nearbyC2FmpManager.LJIILL();
            if (listLJIILL != null) {
                for (InterfaceC987530bhE interfaceC987530bhE : listLJIILL) {
                    if (interfaceC987530bhE != null) {
                        interfaceC987530bhE.LJJ();
                    }
                }
            }
        }
    }
}
