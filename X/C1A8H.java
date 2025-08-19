package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.framed.ErrorCode;
import com.squareup.okhttp.internal.framed.HeadersMode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.ByteString;

/* renamed from: X.1A8H, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A8H extends AbstractRunnableC20343914cE implements C1A8Z {
    public CallbackRunnable _d_p;
    public final C1A8W b;
    public final /* synthetic */ C1A8G c;

    @Override // X.AbstractRunnableC20343914cE
    public final void LIZ() throws Throwable {
        ErrorCode errorCode;
        ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
        try {
            try {
                try {
                    if (!this.c.b) {
                        this.b.LJJIIZI();
                    }
                    while (this.b.LJJIJL(this)) {
                    }
                    errorCode = ErrorCode.NO_ERROR;
                    try {
                        this.c.LIZ(errorCode, ErrorCode.CANCEL);
                    } catch (IOException unused) {
                        ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                        this.c.LIZ(errorCode3, errorCode3);
                        C1292090jcS.LIZJ(this.b);
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        this.c.LIZ(errorCode, errorCode2);
                    } catch (IOException unused2) {
                    }
                    C1292090jcS.LIZJ(this.b);
                    throw th;
                }
            } catch (IOException unused3) {
                errorCode = errorCode2;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                this.c.LIZ(errorCode, errorCode2);
                C1292090jcS.LIZJ(this.b);
                throw th;
            }
        } catch (IOException unused4) {
        }
        C1292090jcS.LIZJ(this.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1A8H(C1A8G c1a8g, C1A8W c1a8w) {
        super("OkHttp %s", c1a8g.e);
        this.c = c1a8g;
        this.b = c1a8w;
    }

    public final void LJFF(final int i, final ErrorCode errorCode) {
        final C1A8G c1a8g = this.c;
        if (c1a8g.a == Protocol.HTTP_2 && i != 0 && (i & 1) == 0) {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = c1a8g.i;
            final Object[] objArr = {c1a8g.e, Integer.valueOf(i)};
            transmitThreadPoolExecutor.execute(new AbstractRunnableC20343914cE(objArr, i, errorCode) { // from class: X.1A8Q
                public CallbackRunnable _d_p;
                public final /* synthetic */ int b;

                @Override // X.AbstractRunnableC20343914cE
                public final void LIZ() {
                    getClass();
                    synchronized (this.c) {
                        this.c.s.remove(Integer.valueOf(this.b));
                    }
                }
            });
        } else {
            C1A8E c1a8eLIZJ = c1a8g.LIZJ(i);
            if (c1a8eLIZJ != null) {
                c1a8eLIZJ.LJIIJ(errorCode);
            }
        }
    }

    public final void LJII(int i, long j) {
        if (i == 0) {
            synchronized (this.c) {
                C1A8G c1a8g = this.c;
                c1a8g.l += j;
                c1a8g.notifyAll();
            }
            return;
        }
        C1A8E c1a8eLIZIZ = this.c.LIZIZ(i);
        if (c1a8eLIZIZ != null) {
            synchronized (c1a8eLIZIZ) {
                c1a8eLIZIZ.LIZIZ += j;
                if (j > 0) {
                    c1a8eLIZIZ.notifyAll();
                }
            }
        }
    }

    public final void LIZJ(int i, ByteString byteString) {
        C1A8E[] c1a8eArr;
        boolean z;
        byteString.size();
        synchronized (this.c) {
            c1a8eArr = (C1A8E[]) ((HashMap) this.c.d).values().toArray(new C1A8E[((HashMap) this.c.d).size()]);
            this.c.h = true;
        }
        for (C1A8E c1a8e : c1a8eArr) {
            int i2 = c1a8e.LIZJ;
            if (i2 > i) {
                if ((i2 & 1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (c1a8e.LIZLLL.b == z) {
                    c1a8e.LJIIJ(ErrorCode.REFUSED_STREAM);
                    this.c.LIZJ(c1a8e.LIZJ);
                }
            }
        }
    }

    public final void LJI(boolean z, final C1A8U c1a8u) {
        int i;
        C1A8E[] c1a8eArr;
        long j;
        synchronized (this.c) {
            int iLIZIZ = this.c.n.LIZIZ();
            if (z) {
                C1A8U c1a8u2 = this.c.n;
                c1a8u2.LIZJ = 0;
                c1a8u2.LIZIZ = 0;
                c1a8u2.LIZ = 0;
                Arrays.fill(c1a8u2.LIZLLL, 0);
            }
            C1A8U c1a8u3 = this.c.n;
            c1a8u3.getClass();
            for (int i2 = 0; i2 < 10; i2++) {
                if (((1 << i2) & c1a8u.LIZ) != 0) {
                    c1a8u3.LIZJ(i2, c1a8u.LIZ(i2), c1a8u.LIZLLL[i2]);
                }
            }
            C1A8G c1a8g = this.c;
            if (c1a8g.a == Protocol.HTTP_2) {
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = C1A8G.f4557t;
                final Object[] objArr = {c1a8g.e};
                transmitThreadPoolExecutor.execute(new AbstractRunnableC20343914cE(objArr) { // from class: X.1A8R
                    public CallbackRunnable _d_p;

                    @Override // X.AbstractRunnableC20343914cE
                    public final void LIZ() {
                        try {
                            this.c.c.r.LJII(c1a8u);
                        } catch (IOException unused) {
                        }
                    }
                });
            }
            int iLIZIZ2 = this.c.n.LIZIZ();
            c1a8eArr = null;
            if (iLIZIZ2 != -1 && iLIZIZ2 != iLIZIZ) {
                j = iLIZIZ2 - iLIZIZ;
                C1A8G c1a8g2 = this.c;
                if (!c1a8g2.o) {
                    c1a8g2.l += j;
                    if (j > 0) {
                        c1a8g2.notifyAll();
                    }
                    this.c.o = true;
                }
                if (!((HashMap) this.c.d).isEmpty()) {
                    c1a8eArr = (C1A8E[]) ((HashMap) this.c.d).values().toArray(new C1A8E[((HashMap) this.c.d).size()]);
                }
            } else {
                j = 0;
            }
            TransmitThreadPoolExecutor transmitThreadPoolExecutor2 = C1A8G.f4557t;
            final Object[] objArr2 = {this.c.e};
            transmitThreadPoolExecutor2.execute(new AbstractRunnableC20343914cE(objArr2) { // from class: X.1A8T
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20343914cE
                public final void LIZ() {
                    getClass();
                }
            });
        }
        if (c1a8eArr != null && j != 0) {
            for (C1A8E c1a8e : c1a8eArr) {
                synchronized (c1a8e) {
                    c1a8e.LIZIZ += j;
                    if (j > 0) {
                        c1a8e.notifyAll();
                    }
                }
            }
        }
    }

    public final void LJ(boolean z, final int i, final int i2) {
        if (z) {
            synchronized (this.c) {
            }
            return;
        }
        final C1A8G c1a8g = this.c;
        c1a8g.getClass();
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = C1A8G.f4557t;
        final Object[] objArr = {c1a8g.e, Integer.valueOf(i), Integer.valueOf(i2)};
        transmitThreadPoolExecutor.execute(new AbstractRunnableC20343914cE(objArr) { // from class: X.1A8B
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean b = true;

            @Override // X.AbstractRunnableC20343914cE
            public final void LIZ() {
                try {
                    C1A8G c1a8g2 = c1a8g;
                    boolean z2 = this.b;
                    int i3 = i;
                    int i4 = i2;
                    synchronized (c1a8g2.r) {
                        c1a8g2.r.ping(z2, i3, i4);
                    }
                } catch (IOException unused) {
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r16 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        r7.LJIIIIZZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final boolean r16, final int r17, okio.BufferedSource r18, final int r19) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A8H.LIZIZ(boolean, int, okio.BufferedSource, int):void");
    }

    public final void LIZLLL(boolean z, final boolean z2, final int i, final List list, HeadersMode headersMode) {
        boolean z3;
        final C1A8G c1a8g = this.c;
        if (c1a8g.a == Protocol.HTTP_2 && i != 0 && (i & 1) == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = c1a8g.i;
            final Object[] objArr = {c1a8g.e, Integer.valueOf(i)};
            transmitThreadPoolExecutor.execute(new AbstractRunnableC20343914cE(objArr, i, list, z2) { // from class: X.1A8K
                public CallbackRunnable _d_p;
                public final /* synthetic */ int b;
                public final /* synthetic */ List c;

                @Override // X.AbstractRunnableC20343914cE
                public final void LIZ() {
                    getClass();
                    try {
                        this.d.r.LJIL(this.b, ErrorCode.CANCEL);
                        synchronized (this.d) {
                            this.d.s.remove(Integer.valueOf(this.b));
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        synchronized (c1a8g) {
            C1A8G c1a8g2 = this.c;
            if (c1a8g2.h) {
                return;
            }
            C1A8E c1a8eLIZIZ = c1a8g2.LIZIZ(i);
            if (c1a8eLIZIZ == null) {
                if (headersMode.failIfStreamAbsent()) {
                    this.c.LJI(i, ErrorCode.INVALID_STREAM);
                    return;
                }
                C1A8G c1a8g3 = this.c;
                if (i <= c1a8g3.f) {
                    return;
                }
                if (i % 2 == c1a8g3.g % 2) {
                    return;
                }
                final C1A8E c1a8e = new C1A8E(i, this.c, z, z2, list);
                C1A8G c1a8g4 = this.c;
                c1a8g4.f = i;
                ((HashMap) c1a8g4.d).put(Integer.valueOf(i), c1a8e);
                TransmitThreadPoolExecutor transmitThreadPoolExecutor2 = C1A8G.f4557t;
                final Object[] objArr2 = {this.c.e, Integer.valueOf(i)};
                transmitThreadPoolExecutor2.execute(new AbstractRunnableC20343914cE(objArr2) { // from class: X.1A8I
                    public CallbackRunnable _d_p;

                    @Override // X.AbstractRunnableC20343914cE
                    public final void LIZ() {
                        try {
                            C1A8Y c1a8y = this.c.c.c;
                            C1A8E c1a8e2 = c1a8e;
                            c1a8y.getClass();
                            c1a8e2.LIZJ(ErrorCode.REFUSED_STREAM);
                        } catch (IOException e) {
                            Logger logger = C1A7B.LIZ;
                            Level level = Level.INFO;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FramedConnection.Listener failure for ");
                            sb.append(this.c.c.e);
                            logger.log(level, StringBuilderCache.release(sb), (Throwable) e);
                            try {
                                c1a8e.LIZJ(ErrorCode.PROTOCOL_ERROR);
                            } catch (IOException unused) {
                            }
                        }
                    }
                });
                return;
            }
            if (headersMode.failIfStreamPresent()) {
                c1a8eLIZIZ.LJ(ErrorCode.PROTOCOL_ERROR);
                this.c.LIZJ(i);
            } else {
                c1a8eLIZIZ.LJIIIZ(list, headersMode);
                if (z2) {
                    c1a8eLIZIZ.LJIIIIZZ();
                }
            }
        }
    }
}
