package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.0uCE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1698670uCE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1698650uCC a;

    public RunnableC1698670uCE(C1698650uCC c1698650uCC) {
        this.a = c1698650uCC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<AbstractC1698700uCH> it = this.a.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.a.LIZJ.clear();
    }
}
