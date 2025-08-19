package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.19ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class RunnableC21670519ki implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21669919kc a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIIIZZ = true;
        Iterator it = new ArrayList(this.a.LJII).iterator();
        while (it.hasNext()) {
            this.a.LJI.LIZIZ((C21661019jB) it.next());
        }
        ((ArrayList) this.a.LJII).clear();
    }

    public RunnableC21670519ki(C21669919kc c21669919kc) {
        this.a = c21669919kc;
    }
}
