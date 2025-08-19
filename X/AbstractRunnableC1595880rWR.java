package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0rWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractRunnableC1595880rWR implements Runnable {
    public CallbackRunnable _d_p;
    public final AtomicInteger a = new AtomicInteger(0);

    public abstract void LIZ();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.compareAndSet(0, 1)) {
            LIZ();
        }
    }
}
