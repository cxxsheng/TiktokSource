package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.11Mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19530311Mk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C11UL a;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.LIZ) {
            synchronized (C11UL.class) {
                if (!this.a.LIZ) {
                    this.a.LJ.putAll(C11L3.LIZ());
                    Iterator<C11XA> it = this.a.LJ.values().iterator();
                    while (it.hasNext()) {
                        C11UI c11ui = it.next().LIZ;
                        String str = c11ui.LJJJJL;
                        if (str != null) {
                            C19530411Ml.LIZ.LIZ(str, c11ui.LJIIJ);
                        }
                    }
                    this.a.LIZ = true;
                }
            }
        }
    }

    public RunnableC19530311Mk(C11UL c11ul) {
        this.a = c11ul;
    }
}
