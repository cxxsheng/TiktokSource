package X;

import com.squareup.okhttp.Call;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1A7J, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7J {
    public TransmitThreadPoolExecutor LIZ;
    public final Deque<C1A7N> LIZIZ = new ArrayDeque();
    public final Deque<C1A7N> LIZJ = new ArrayDeque();
    public final Deque<Call> LIZLLL = new ArrayDeque();

    public final synchronized ExecutorService LJ() {
        if (this.LIZ == null) {
            this.LIZ = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC20349014d3("OkHttp Dispatcher", false));
        }
        return this.LIZ;
    }

    public final void LJFF() {
        if (((ArrayDeque) this.LIZJ).size() >= 64 || ((ArrayDeque) this.LIZIZ).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayDeque) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C1A7N c1a7n = (C1A7N) it.next();
            if (LJI(c1a7n) < 5) {
                it.remove();
                ((ArrayDeque) this.LIZJ).add(c1a7n);
                LJ().execute(c1a7n);
            }
            if (((ArrayDeque) this.LIZJ).size() >= 64) {
                return;
            }
        }
    }

    public final synchronized void LIZIZ(Call call) {
        ((ArrayDeque) this.LIZLLL).add(call);
    }

    public final synchronized void LIZJ(C1A7N c1a7n) {
        if (((ArrayDeque) this.LIZJ).remove(c1a7n)) {
            LJFF();
        } else {
            throw new AssertionError("AsyncCall wasn't running!");
        }
    }

    public final synchronized void LIZLLL(Call call) {
        if (!((ArrayDeque) this.LIZLLL).remove(call)) {
            throw new AssertionError("Call wasn't in-flight!");
        }
    }

    public final synchronized void LIZ(C1A7N c1a7n) {
        if (((ArrayDeque) this.LIZJ).size() < 64 && LJI(c1a7n) < 5) {
            ((ArrayDeque) this.LIZJ).add(c1a7n);
            LJ().execute(c1a7n);
        } else {
            ((ArrayDeque) this.LIZIZ).add(c1a7n);
        }
    }

    public final int LJI(C1A7N c1a7n) {
        Iterator it = ((ArrayDeque) this.LIZJ).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((C1A7N) it.next()).c.originalRequest.httpUrl().LIZLLL.equals(c1a7n.c.originalRequest.httpUrl().LIZLLL)) {
                i++;
            }
        }
        return i;
    }
}
