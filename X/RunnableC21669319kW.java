package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.19kW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class RunnableC21669319kW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21668819kR a;

    @Override // java.lang.Runnable
    public final void run() {
        C21668819kR c21668819kR = this.a;
        c21668819kR.LJIIIIZZ = true;
        c21668819kR.LJIIIZ.LJJLIL.LJFF(0, C21668819kR.LJIIL, "[Task] fire pending Sessions", new Object[0]);
        Iterator it = new ArrayList(this.a.LJII).iterator();
        while (it.hasNext()) {
            this.a.LJI.LIZJ((C21667319kC) it.next());
        }
        ((ArrayList) this.a.LJII).clear();
    }

    public RunnableC21669319kW(C21668819kR c21668819kR) {
        this.a = c21668819kR;
    }
}
