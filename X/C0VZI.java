package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0VZI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZI implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        List<C0VZT> list = C0VZ8.I;
        synchronized (list) {
            if (((CopyOnWriteArrayList) list).size() > 0) {
                Iterator it = ((CopyOnWriteArrayList) list).iterator();
                while (it.hasNext()) {
                    ((C0VZT) it.next()).onInitFinish();
                }
                ((CopyOnWriteArrayList) C0VZ8.I).clear();
            }
        }
    }
}
