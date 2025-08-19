package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.internal.framed.ErrorCode;
import com.squareup.okhttp.internal.framed.HeadersMode;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1A8E, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A8E {
    public long LIZ;
    public long LIZIZ;
    public final int LIZJ;
    public final C1A8G LIZLLL;
    public final List<C2178371A7c> LJ;
    public List<C2178371A7c> LJFF;
    public final C1A8F LJI;
    public final C1A8D LJII;
    public final C1A8C LJIIIIZZ = new C1A8C(this);
    public final C1A8C LJIIIZ = new C1A8C(this);
    public ErrorCode LJIIJ = null;

    public final void LJIIIIZZ() {
        boolean zLJII;
        synchronized (this) {
            this.LJI.e = true;
            zLJII = LJII();
            notifyAll();
        }
        if (!zLJII) {
            this.LIZLLL.LIZJ(this.LIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r2 = this;
            monitor-enter(r2)
            X.1A8F r1 = r2.LJI     // Catch: java.lang.Throwable -> L2f
            boolean r0 = r1.e     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L17
            boolean r0 = r1.d     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
            X.1A8D r1 = r2.LJII     // Catch: java.lang.Throwable -> L2f
            boolean r0 = r1.c     // Catch: java.lang.Throwable -> L2f
            if (r0 != 0) goto L15
            boolean r0 = r1.b     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
        L15:
            r1 = 1
            goto L18
        L17:
            r1 = 0
        L18:
            boolean r0 = r2.LJII()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L25
            com.squareup.okhttp.internal.framed.ErrorCode r0 = com.squareup.okhttp.internal.framed.ErrorCode.CANCEL
            r2.LIZJ(r0)
        L24:
            return
        L25:
            if (r0 != 0) goto L24
            X.1A8G r1 = r2.LIZLLL
            int r0 = r2.LIZJ
            r1.LIZJ(r0)
            return
        L2f:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A8E.LIZ():void");
    }

    public final void LIZIZ() throws IOException {
        C1A8D c1a8d = this.LJII;
        if (!c1a8d.b) {
            if (!c1a8d.c) {
                if (this.LJIIJ == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stream was reset: ");
                sb.append(this.LJIIJ);
                throw new IOException(StringBuilderCache.release(sb));
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final C1A8D LJI() {
        boolean z;
        synchronized (this) {
            if (this.LJFF == null) {
                if ((this.LIZJ & 1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.LIZLLL.b != z) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            }
        }
        return this.LJII;
    }

    public final synchronized boolean LJII() {
        if (this.LJIIJ != null) {
            return false;
        }
        C1A8F c1a8f = this.LJI;
        if (c1a8f.e || c1a8f.d) {
            C1A8D c1a8d = this.LJII;
            if (c1a8d.c || c1a8d.b) {
                if (this.LJFF != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final synchronized List<C2178371A7c> LJFF() {
        List<C2178371A7c> list;
        this.LJIIIIZZ.enter();
        while (this.LJFF == null && this.LJIIJ == null) {
            try {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    throw new InterruptedIOException();
                }
            } catch (Throwable th) {
                this.LJIIIIZZ.exitAndThrowIfTimedOut();
                throw th;
            }
        }
        this.LJIIIIZZ.exitAndThrowIfTimedOut();
        list = this.LJFF;
        if (list == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream was reset: ");
            sb.append(this.LJIIJ);
            throw new IOException(StringBuilderCache.release(sb));
        }
        return list;
    }

    public final void LJ(ErrorCode errorCode) {
        if (!LIZLLL(errorCode)) {
            return;
        }
        this.LIZLLL.LJI(this.LIZJ, errorCode);
    }

    public final synchronized void LJIIJ(ErrorCode errorCode) {
        if (this.LJIIJ == null) {
            this.LJIIJ = errorCode;
            notifyAll();
        }
    }

    public final void LIZJ(ErrorCode errorCode) {
        if (!LIZLLL(errorCode)) {
            return;
        }
        C1A8G c1a8g = this.LIZLLL;
        c1a8g.r.LJIL(this.LIZJ, errorCode);
    }

    public final boolean LIZLLL(ErrorCode errorCode) {
        synchronized (this) {
            if (this.LJIIJ != null) {
                return false;
            }
            if (this.LJI.e && this.LJII.c) {
                return false;
            }
            this.LJIIJ = errorCode;
            notifyAll();
            this.LIZLLL.LIZJ(this.LIZJ);
            return true;
        }
    }

    public final void LJIIIZ(List<C2178371A7c> list, HeadersMode headersMode) {
        ErrorCode errorCode;
        boolean zLJII;
        synchronized (this) {
            errorCode = null;
            zLJII = true;
            if (this.LJFF == null) {
                if (headersMode.failIfHeadersAbsent()) {
                    errorCode = ErrorCode.PROTOCOL_ERROR;
                } else {
                    this.LJFF = list;
                    zLJII = LJII();
                    notifyAll();
                }
            } else if (headersMode.failIfHeadersPresent()) {
                errorCode = ErrorCode.STREAM_IN_USE;
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.LJFF);
                arrayList.addAll(list);
                this.LJFF = arrayList;
            }
        }
        if (errorCode != null) {
            LJ(errorCode);
        } else {
            if (zLJII) {
                return;
            }
            this.LIZLLL.LIZJ(this.LIZJ);
        }
    }

    public C1A8E(int i, C1A8G c1a8g, boolean z, boolean z2, List<C2178371A7c> list) {
        if (c1a8g != null) {
            this.LIZJ = i;
            this.LIZLLL = c1a8g;
            this.LIZIZ = c1a8g.n.LIZIZ();
            C1A8F c1a8f = new C1A8F(this, c1a8g.f4558m.LIZIZ());
            this.LJI = c1a8f;
            C1A8D c1a8d = new C1A8D(this);
            this.LJII = c1a8d;
            c1a8f.e = z2;
            c1a8d.c = z;
            this.LJ = list;
            return;
        }
        throw new NullPointerException("connection == null");
    }
}
