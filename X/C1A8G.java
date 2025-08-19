package X;

import androidx.core.view.ViewCompat;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.framed.ErrorCode;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1A8G, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A8G implements Closeable {

    /* renamed from: t, reason: collision with root package name */
    public static final TransmitThreadPoolExecutor f4557t = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC20349014d3("OkHttp FramedConnection", true));
    public final Protocol a;
    public final boolean b;
    public final C1A8Y c;
    public final Map<Integer, C1A8E> d = new HashMap();
    public final String e;
    public int f;
    public int g;
    public boolean h;
    public final TransmitThreadPoolExecutor i;
    public final C2178621A8b j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final C1A8U f4558m;
    public final C1A8U n;
    public boolean o;
    public final C1A8V p;
    public final Socket q;
    public final InterfaceC2178471A7m r;
    public final Set<Integer> s;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        LIZ(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    public final synchronized void LIZLLL(boolean z) {
        if (z) {
            System.nanoTime();
        }
    }

    public final synchronized C1A8E LIZIZ(int i) {
        return (C1A8E) ((HashMap) this.d).get(Integer.valueOf(i));
    }

    public final void LJ(ErrorCode errorCode) {
        synchronized (this.r) {
            synchronized (this) {
                if (this.h) {
                    return;
                }
                this.h = true;
                this.r.LJIJJLI(this.f, errorCode, C1292090jcS.LIZ);
            }
        }
    }

    public final synchronized C1A8E LIZJ(int i) {
        C1A8E c1a8e;
        c1a8e = (C1A8E) ((HashMap) this.d).remove(Integer.valueOf(i));
        if (c1a8e != null && ((HashMap) this.d).isEmpty()) {
            LIZLLL(true);
        }
        notifyAll();
        return c1a8e;
    }

    public C1A8G(C1A8L c1a8l) {
        int i;
        System.nanoTime();
        this.k = 0L;
        C1A8U c1a8u = new C1A8U();
        this.f4558m = c1a8u;
        C1A8U c1a8u2 = new C1A8U();
        this.n = c1a8u2;
        this.o = false;
        this.s = new LinkedHashSet();
        Protocol protocol = c1a8l.LJFF;
        this.a = protocol;
        this.j = c1a8l.LJI;
        boolean z = c1a8l.LJII;
        this.b = z;
        this.c = c1a8l.LJ;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        this.g = i;
        if (z && protocol == Protocol.HTTP_2) {
            this.g = i + 2;
        }
        if (z) {
            c1a8u.LIZJ(7, 0, ViewCompat.MEASURED_STATE_TOO_SMALL);
        }
        String str = c1a8l.LIZIZ;
        this.e = str;
        if (protocol == Protocol.HTTP_2) {
            this.p = new C2178701A8j();
            this.i = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC20349014d3(String.format("OkHttp %s Push Observer", str), true));
            c1a8u2.LIZJ(7, 0, 65535);
            c1a8u2.LIZJ(5, 0, 16384);
        } else if (protocol == Protocol.SPDY_3) {
            this.p = new C1A8N();
            this.i = null;
        } else {
            throw new AssertionError(protocol);
        }
        this.l = c1a8u2.LIZIZ();
        this.q = c1a8l.LIZ;
        this.r = this.p.LIZIZ(c1a8l.LIZLLL, z);
        ThreadMethodProxy.start(new TransmitThread(new C1A8H(this, this.p.LIZ(c1a8l.LIZJ, z))));
    }

    public final void LJI(final int i, final ErrorCode errorCode) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = f4557t;
        final Object[] objArr = {this.e, Integer.valueOf(i)};
        transmitThreadPoolExecutor.submit(new AbstractRunnableC20343914cE(objArr) { // from class: X.1A8S
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC20343914cE
            public final void LIZ() {
                try {
                    C1A8G c1a8g = this.d;
                    c1a8g.r.LJIL(i, errorCode);
                } catch (IOException unused) {
                }
            }
        });
    }

    public final void LJIIJ(final int i, final long j) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = f4557t;
        final Object[] objArr = {this.e, Integer.valueOf(i)};
        transmitThreadPoolExecutor.execute(new AbstractRunnableC20343914cE(objArr) { // from class: X.1A8A
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC20343914cE
            public final void LIZ() {
                try {
                    this.d.r.windowUpdate(i, j);
                } catch (IOException unused) {
                }
            }
        });
    }

    public final void LIZ(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        int i;
        C1A8E[] c1a8eArr = null;
        try {
            LJ(errorCode);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            if (!((HashMap) this.d).isEmpty()) {
                c1a8eArr = (C1A8E[]) ((HashMap) this.d).values().toArray(new C1A8E[((HashMap) this.d).size()]);
                ((HashMap) this.d).clear();
                LIZLLL(false);
            }
        }
        if (c1a8eArr != null) {
            for (C1A8E c1a8e : c1a8eArr) {
                try {
                    c1a8e.LIZJ(errorCode2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        try {
            this.r.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.q.close();
            if (e == null) {
            }
        } catch (IOException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r4 = java.lang.Math.min((int) java.lang.Math.min(r11, r0), r7.r.maxDataLength());
        r0 = r4;
        r7.l -= r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r8, boolean r9, okio.Buffer r10, long r11) {
        /*
            r7 = this;
            r5 = 0
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto Ld
            X.1A7m r0 = r7.r
            r0.data(r9, r8, r10, r1)
            return
        Ld:
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 <= 0) goto L61
            monitor-enter(r7)
        L12:
            long r0 = r7.l     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 > 0) goto L2a
            java.util.Map<java.lang.Integer, X.1A8E> r1 = r7.d     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            boolean r0 = r1.containsKey(r0)     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            if (r0 == 0) goto L50
            r7.wait()     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            goto L12
        L2a:
            long r0 = java.lang.Math.min(r11, r0)     // Catch: java.lang.Throwable -> L5e
            int r2 = (int) r0     // Catch: java.lang.Throwable -> L5e
            X.1A7m r0 = r7.r     // Catch: java.lang.Throwable -> L5e
            int r0 = r0.maxDataLength()     // Catch: java.lang.Throwable -> L5e
            int r4 = java.lang.Math.min(r2, r0)     // Catch: java.lang.Throwable -> L5e
            long r2 = r7.l     // Catch: java.lang.Throwable -> L5e
            long r0 = (long) r4     // Catch: java.lang.Throwable -> L5e
            long r2 = r2 - r0
            r7.l = r2     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L5e
            long r11 = r11 - r0
            X.1A7m r1 = r7.r
            if (r9 == 0) goto L4e
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 != 0) goto L4e
            r0 = 1
        L4a:
            r1.data(r0, r8, r10, r4)
            goto Ld
        L4e:
            r0 = 0
            goto L4a
        L50:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            java.lang.String r0 = "stream closed"
            r1.<init>(r0)     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
            throw r1     // Catch: java.lang.InterruptedException -> L58 java.lang.Throwable -> L5e
        L58:
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L5e
            r0.<init>()     // Catch: java.lang.Throwable -> L5e
            throw r0     // Catch: java.lang.Throwable -> L5e
        L5e:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L5e
            throw r0
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A8G.LJFF(int, boolean, okio.Buffer, long):void");
    }
}
