package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iE3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractRunnableC1238520iE3<T> implements Runnable {
    public CallbackRunnable _d_p;
    public final AtomicInteger a = new AtomicInteger(0);

    public void LIZ(T t2) {
    }

    public abstract T LIZIZ();

    public void LIZJ() {
    }

    public void LIZLLL(Exception exc) {
    }

    public void LJ(T t2) {
    }

    public void cancel() {
        if (this.a.compareAndSet(0, 2)) {
            LIZJ();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.compareAndSet(0, 1)) {
            return;
        }
        try {
            T tLIZIZ = LIZIZ();
            this.a.set(3);
            try {
                LJ(tLIZIZ);
            } finally {
                LIZ(tLIZIZ);
            }
        } catch (Exception e) {
            this.a.set(4);
            LIZLLL(e);
        }
    }
}
