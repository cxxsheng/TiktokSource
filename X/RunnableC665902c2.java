package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import java.util.Iterator;

/* renamed from: X.02c2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC665902c2 implements Runnable {
    public static final RunnableC665902c2 a = new RunnableC665902c2();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<Runnable> it = Cbof.LIZ.iterator();
        while (it.hasNext()) {
            Runnable next = it.next();
            if (next != null) {
                next.run();
            }
        }
        Cbof.LIZ.clear();
    }
}
