package X;

import android.os.Looper;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1HCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2358031HCc implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C2358051HCe c2358051HCe;
        synchronized (C1HCZ.LIZIZ) {
            Looper looper = C1HCZ.LIZ;
            if (looper != null && (c2358051HCe = (C2358051HCe) ((ConcurrentHashMap) C2358071HCg.LIZ().LJI).get(0L)) != null) {
                c2358051HCe.LJ = System.currentTimeMillis();
                c2358051HCe.LJIIIIZZ = true;
                c2358051HCe.LJII = ThreadMethodProxy.getLooperThread(looper).getStackTrace();
                Ensure.ensureNotReachHereWithLogType("LOG_TYPE_SEARCH_MSG_MONITOR", new Throwable(), c2358051HCe.toString());
            }
        }
    }
}
