package X;

import Y.AComparatorS95S0000000_45;
import com.bytedance.memoryx.StringBuilderCache;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import java.io.EOFException;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* renamed from: X.1A7F, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7F implements InterfaceC2178391A7e {
    public final C1A76 LIZ;
    public final BufferedSource LIZIZ;
    public final BufferedSink LIZJ;
    public C1A7E LIZLLL;
    public int LJ;

    @Override // X.InterfaceC2178391A7e
    public final C1A7K LIZJ() {
        return LJIIIIZZ();
    }

    @Override // X.InterfaceC2178391A7e
    public final void finishRequest() {
        this.LIZJ.flush();
    }

    public final C1A7S LJII() {
        C1A7O c1a7o = new C1A7O();
        while (true) {
            String utf8LineStrict = this.LIZIZ.readUtf8LineStrict();
            if (utf8LineStrict.length() != 0) {
                C1A7B.LIZIZ.getClass();
                c1a7o.LIZIZ(utf8LineStrict);
            } else {
                return new C1A7S(c1a7o);
            }
        }
    }

    @Override // X.InterfaceC2178391A7e
    public final void cancel() throws IOException {
        C1A75 c1a75;
        C1A76 c1a76 = this.LIZ;
        synchronized (c1a76) {
            c1a75 = c1a76.LIZLLL;
        }
        if (c1a75 != null) {
            C1292090jcS.LIZLLL(c1a75.LIZIZ);
        }
    }

    public final C1A7K LJIIIIZZ() {
        C1A7T c1a7tLIZ;
        C1A7K c1a7k;
        int i = this.LJ;
        if (i != 1 && i != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state: ");
            sb.append(this.LJ);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        do {
            try {
                c1a7tLIZ = C1A7T.LIZ(this.LIZIZ.readUtf8LineStrict());
                c1a7k = new C1A7K();
                c1a7k.LIZIZ = c1a7tLIZ.LIZ;
                c1a7k.LIZJ = c1a7tLIZ.LIZIZ;
                c1a7k.LIZLLL = c1a7tLIZ.LIZJ;
                c1a7k.LJFF = LJII().LIZJ();
            } catch (EOFException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unexpected end of stream on ");
                sb2.append(this.LIZ);
                IOException iOException = new IOException(StringBuilderCache.release(sb2));
                iOException.initCause(e);
                throw iOException;
            }
        } while (c1a7tLIZ.LIZIZ == 100);
        this.LJ = 4;
        return c1a7k;
    }

    @Override // X.InterfaceC2178391A7e
    public final void LIZ(C1A7E c1a7e) {
        this.LIZLLL = c1a7e;
    }

    @Override // X.InterfaceC2178391A7e
    public final void LIZIZ(C1A7Z c1a7z) {
        if (this.LJ == 1) {
            this.LJ = 3;
            BufferedSink bufferedSink = this.LIZJ;
            c1a7z.getClass();
            Buffer buffer = new Buffer();
            Buffer buffer2 = c1a7z.c;
            buffer2.copyTo(buffer, 0L, buffer2.size());
            bufferedSink.write(buffer, buffer.size());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state: ");
        sb.append(this.LJ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final C1A7P LJI(long j) {
        if (this.LJ == 4) {
            this.LJ = 5;
            return new C1A7P(this, j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state: ");
        sb.append(this.LJ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2178391A7e
    public final void LIZLLL(Request request) {
        C1A75 c1a75;
        C1A7E c1a7e = this.LIZLLL;
        if (c1a7e.LJ == -1) {
            c1a7e.LJ = System.currentTimeMillis();
            C1A76 c1a76 = this.LIZLLL.LIZIZ;
            synchronized (c1a76) {
                c1a75 = c1a76.LIZLLL;
            }
            Proxy.Type type = c1a75.LIZ.LIZIZ.type();
            StringBuilder sb = new StringBuilder();
            sb.append(request.method());
            sb.append(' ');
            if (!request.isHttps() && type == Proxy.Type.HTTP) {
                sb.append(request.httpUrl());
            } else {
                sb.append(C1292010jcK.LIZ(request.httpUrl()));
            }
            sb.append(" HTTP/1.1");
            LJIIIZ(request.headers(), sb.toString());
            return;
        }
        throw new IllegalStateException();
    }

    @Override // X.InterfaceC2178391A7e
    public final C2178451A7k LJ(Response response) throws IOException {
        Source sourceLJI;
        if (!C1A7E.LIZJ(response)) {
            sourceLJI = LJI(0L);
        } else if ("chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) {
            final C1A7E c1a7e = this.LIZLLL;
            if (this.LJ == 4) {
                this.LJ = 5;
                sourceLJI = new C1A7V(c1a7e) { // from class: X.1A7G
                    public long d;
                    public boolean e;
                    public final C1A7E f;

                    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() throws IOException {
                        if (this.b) {
                            return;
                        }
                        if (this.e) {
                            if (!C1292090jcS.LJIIJ(this, 100, TimeUnit.MILLISECONDS)) {
                                LIZIZ();
                            }
                        }
                        this.b = true;
                    }

                    {
                        super(this.g);
                        this.d = -1L;
                        this.e = true;
                        this.f = c1a7e;
                    }

                    @Override // okio.Source
                    public final long read(Buffer buffer, long j) throws IOException {
                        if (j >= 0) {
                            if (!this.b) {
                                if (!this.e) {
                                    return -1L;
                                }
                                long j2 = this.d;
                                if (j2 == 0 || j2 == -1) {
                                    if (j2 != -1) {
                                        this.g.LIZIZ.readUtf8LineStrict();
                                    }
                                    try {
                                        this.d = this.g.LIZIZ.readHexadecimalUnsignedLong();
                                        String strTrim = this.g.LIZIZ.readUtf8LineStrict().trim();
                                        if (this.d >= 0 && (strTrim.isEmpty() || strTrim.startsWith(";"))) {
                                            if (this.d == 0) {
                                                this.e = false;
                                                C1A7E c1a7e2 = this.f;
                                                C1A7S c1a7sLJII = this.g.LJII();
                                                CookieHandler cookieHandler = c1a7e2.LIZ.getCookieHandler();
                                                if (cookieHandler != null) {
                                                    cookieHandler.put(c1a7e2.LJII.uri(), C1A7C.LIZLLL(c1a7sLJII));
                                                }
                                                LIZ();
                                            }
                                            if (!this.e) {
                                                return -1L;
                                            }
                                        } else {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("expected chunk size and optional extensions but was \"");
                                            sb.append(this.d);
                                            sb.append(strTrim);
                                            sb.append("\"");
                                            throw new ProtocolException(StringBuilderCache.release(sb));
                                        }
                                    } catch (NumberFormatException e) {
                                        throw new ProtocolException(e.getMessage());
                                    }
                                }
                                long j3 = this.g.LIZIZ.read(buffer, Math.min(j, this.d));
                                if (j3 != -1) {
                                    this.d -= j3;
                                    return j3;
                                }
                                LIZIZ();
                                throw new ProtocolException("unexpected end of stream");
                            }
                            throw new IllegalStateException("closed");
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("byteCount < 0: ");
                        sb2.append(j);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                };
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state: ");
                sb.append(this.LJ);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        } else {
            AComparatorS95S0000000_45 aComparatorS95S0000000_45 = C1A7C.LIZ;
            long jLIZ = C1A7C.LIZ(response.headers());
            if (jLIZ != -1) {
                sourceLJI = LJI(jLIZ);
            } else if (this.LJ == 4) {
                C1A76 c1a76 = this.LIZ;
                if (c1a76 != null) {
                    this.LJ = 5;
                    c1a76.LIZIZ(true, false, false);
                    sourceLJI = new C1A7V() { // from class: X.1A7a
                        public boolean d;

                        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                        public final void close() throws IOException {
                            if (this.b) {
                                return;
                            }
                            if (!this.d) {
                                LIZIZ();
                            }
                            this.b = true;
                        }

                        {
                            super(this.e);
                        }

                        @Override // okio.Source
                        public final long read(Buffer buffer, long j) throws IOException {
                            if (j >= 0) {
                                if (!this.b) {
                                    if (this.d) {
                                        return -1L;
                                    }
                                    long j2 = this.e.LIZIZ.read(buffer, j);
                                    if (j2 == -1) {
                                        this.d = true;
                                        LIZ();
                                        return -1L;
                                    }
                                    return j2;
                                }
                                throw new IllegalStateException("closed");
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("byteCount < 0: ");
                            sb2.append(j);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                    };
                } else {
                    throw new IllegalStateException("streamAllocation == null");
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("state: ");
                sb2.append(this.LJ);
                throw new IllegalStateException(StringBuilderCache.release(sb2));
            }
        }
        return new C2178451A7k(response.headers(), Okio.buffer(sourceLJI));
    }

    @Override // X.InterfaceC2178391A7e
    public final Sink LJFF(Request request, final long j) {
        if ("chunked".equalsIgnoreCase(request.header("Transfer-Encoding"))) {
            if (this.LJ == 1) {
                this.LJ = 2;
                return new Sink() { // from class: X.1A7W
                    public final ForwardingTimeout a;
                    public boolean b;

                    @Override // okio.Sink
                    public final Timeout timeout() {
                        return this.a;
                    }

                    @Override // okio.Sink, java.io.Flushable
                    public final synchronized void flush() {
                        if (this.b) {
                            return;
                        }
                        this.c.LIZJ.flush();
                    }

                    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                    public final synchronized void close() {
                        if (this.b) {
                            return;
                        }
                        this.b = true;
                        this.c.LIZJ.writeUtf8("0\r\n\r\n");
                        C1A7F c1a7f = this.c;
                        ForwardingTimeout forwardingTimeout = this.a;
                        c1a7f.getClass();
                        Timeout timeoutDelegate = forwardingTimeout.delegate();
                        forwardingTimeout.setDelegate(Timeout.NONE);
                        timeoutDelegate.clearDeadline();
                        timeoutDelegate.clearTimeout();
                        this.c.LJ = 3;
                    }

                    {
                        this.a = new ForwardingTimeout(this.c.LIZJ.timeout());
                    }

                    @Override // okio.Sink
                    public final void write(Buffer buffer, long j2) {
                        if (!this.b) {
                            if (j2 == 0) {
                                return;
                            }
                            this.c.LIZJ.writeHexadecimalUnsignedLong(j2);
                            this.c.LIZJ.writeUtf8("\r\n");
                            this.c.LIZJ.write(buffer, j2);
                            this.c.LIZJ.writeUtf8("\r\n");
                            return;
                        }
                        throw new IllegalStateException("closed");
                    }
                };
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state: ");
            sb.append(this.LJ);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (j != -1) {
            if (this.LJ == 1) {
                this.LJ = 2;
                return new Sink(j) { // from class: X.1A7U
                    public final ForwardingTimeout a;
                    public boolean b;
                    public long c;

                    @Override // okio.Sink
                    public final Timeout timeout() {
                        return this.a;
                    }

                    @Override // okio.Sink, java.io.Flushable
                    public final void flush() {
                        if (this.b) {
                            return;
                        }
                        this.d.LIZJ.flush();
                    }

                    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                    public final void close() throws ProtocolException {
                        if (this.b) {
                            return;
                        }
                        this.b = true;
                        if (this.c <= 0) {
                            C1A7F c1a7f = this.d;
                            ForwardingTimeout forwardingTimeout = this.a;
                            c1a7f.getClass();
                            Timeout timeoutDelegate = forwardingTimeout.delegate();
                            forwardingTimeout.setDelegate(Timeout.NONE);
                            timeoutDelegate.clearDeadline();
                            timeoutDelegate.clearTimeout();
                            this.d.LJ = 3;
                            return;
                        }
                        throw new ProtocolException("unexpected end of stream");
                    }

                    {
                        this.a = new ForwardingTimeout(this.d.LIZJ.timeout());
                        this.c = j;
                    }

                    @Override // okio.Sink
                    public final void write(Buffer buffer, long j2) throws ProtocolException {
                        if (!this.b) {
                            C1292090jcS.LIZ(buffer.size(), 0L, j2);
                            if (j2 <= this.c) {
                                this.d.LIZJ.write(buffer, j2);
                                this.c -= j2;
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("expected ");
                            sb2.append(this.c);
                            sb2.append(" bytes but received ");
                            sb2.append(j2);
                            throw new ProtocolException(StringBuilderCache.release(sb2));
                        }
                        throw new IllegalStateException("closed");
                    }
                };
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state: ");
            sb2.append(this.LJ);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public final void LJIIIZ(C1A7S c1a7s, String str) {
        if (this.LJ == 0) {
            this.LIZJ.writeUtf8(str).writeUtf8("\r\n");
            int length = c1a7s.LIZ.length / 2;
            for (int i = 0; i < length; i++) {
                this.LIZJ.writeUtf8(c1a7s.LIZIZ(i)).writeUtf8(": ").writeUtf8(c1a7s.LIZLLL(i)).writeUtf8("\r\n");
            }
            this.LIZJ.writeUtf8("\r\n");
            this.LJ = 1;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state: ");
        sb.append(this.LJ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public C1A7F(C1A76 c1a76, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        this.LIZ = c1a76;
        this.LIZIZ = bufferedSource;
        this.LIZJ = bufferedSink;
    }
}
