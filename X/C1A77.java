package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* renamed from: X.1A77, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A77 {
    public static final C1A77 LJI;
    public final TransmitThreadPoolExecutor LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final C1A7A LIZLLL;
    public final Deque<C1A75> LJ;
    public final C1A6F LJFF;

    static {
        long j;
        String property = System.getProperty("http.keepAlive");
        String property2 = System.getProperty("http.keepAliveDuration");
        String property3 = System.getProperty("http.maxConnections");
        if (property2 != null) {
            j = Long.parseLong(property2);
        } else {
            j = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        }
        if (property != null && !Boolean.parseBoolean(property)) {
            LJI = new C1A77(0, j);
        } else if (property3 != null) {
            LJI = new C1A77(Integer.parseInt(property3), j);
        } else {
            LJI = new C1A77(5, j);
        }
    }

    public final long LIZ(long j) throws IOException {
        synchronized (this) {
            Iterator it = ((ArrayDeque) this.LJ).iterator();
            int i = 0;
            C1A75 c1a75 = null;
            long j2 = Long.MIN_VALUE;
            int i2 = 0;
            while (it.hasNext()) {
                C1A75 c1a752 = (C1A75) it.next();
                if (LIZIZ(c1a752, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - c1a752.LJIIJJI;
                    if (j3 > j2) {
                        c1a75 = c1a752;
                        j2 = j3;
                    }
                }
            }
            long j4 = this.LIZJ;
            if (j2 < j4 && i <= this.LIZIZ) {
                if (i > 0) {
                    return j4 - j2;
                }
                if (i2 > 0) {
                    return j4;
                }
                return -1L;
            }
            ((ArrayDeque) this.LJ).remove(c1a75);
            C1292090jcS.LIZLLL(c1a75.LIZJ);
            return 0L;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1A7A] */
    public C1A77(int i, long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.LIZ = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC20349014d3("OkHttp ConnectionPool", true));
        this.LIZLLL = new Runnable() { // from class: X.1A7A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                while (true) {
                    long jLIZ = this.a.LIZ(System.nanoTime());
                    if (jLIZ == -1) {
                        return;
                    }
                    if (jLIZ > 0) {
                        long j2 = jLIZ / 1000000;
                        long j3 = jLIZ - (1000000 * j2);
                        synchronized (this.a) {
                            try {
                                this.a.wait(j2, (int) j3);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        };
        this.LJ = new ArrayDeque();
        this.LJFF = new C1A6F();
        this.LIZIZ = i;
        this.LIZJ = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keepAliveDuration <= 0: ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final int LIZIZ(C1A75 c1a75, long j) {
        List<Reference<C1A76>> list = c1a75.LJIIIZ;
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                if (((Reference) arrayList.get(i)).get() != null) {
                    i++;
                } else {
                    Logger logger = C1A7B.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("A connection to ");
                    sb.append(c1a75.LIZ.LIZ.LIZ);
                    sb.append(" was leaked. Did you forget to close a response body?");
                    logger.warning(StringBuilderCache.release(sb));
                    arrayList.remove(i);
                    c1a75.LJIIJ = true;
                    if (arrayList.isEmpty()) {
                        c1a75.LJIIJJI = j - this.LIZJ;
                        return 0;
                    }
                }
            } else {
                return arrayList.size();
            }
        }
    }
}
