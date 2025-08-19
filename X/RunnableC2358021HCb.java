package X;

import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1HCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2358021HCb implements Runnable {
    public CallbackRunnable _d_p;
    public long a;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (C1HCZ.LIZIZ) {
            Looper looper = C1HCZ.LIZ;
            if (looper != null) {
                C2358051HCe c2358051HCe = (C2358051HCe) ((ConcurrentHashMap) C2358071HCg.LIZ().LJI).get(Long.valueOf(this.a));
                if (c2358051HCe != null) {
                    c2358051HCe.LJII = ThreadMethodProxy.getLooperThread(looper).getStackTrace();
                }
            }
        }
    }
}
