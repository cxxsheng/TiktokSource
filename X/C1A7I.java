package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Timeout;

/* renamed from: X.1A7I, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7I implements Closeable {
    public static final Pattern s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-z0-9_-]{1,120}");

    /* renamed from: t, reason: collision with root package name */
    public static final C2178551A7u f4555t = new Sink() { // from class: X.1A7u
        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() {
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return Timeout.NONE;
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) throws EOFException {
            buffer.skip(j);
        }
    };
    public final InterfaceC2178591A7y a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final long g;
    public long i;
    public BufferedSink j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4556m;
    public boolean n;
    public boolean o;
    public final Executor q;
    public final LinkedHashMap<String, C1A7M> k = new LinkedHashMap<>(0, 0.75f, true);
    public long p = 0;
    public final RunnableC2178421A7h r = new Runnable() { // from class: X.1A7h
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            synchronized (this.a) {
                C1A7I c1a7i = this.a;
                if (!c1a7i.n) {
                    z = true;
                } else {
                    z = false;
                }
                if (z | c1a7i.o) {
                    return;
                }
                try {
                    c1a7i.LJIJ();
                    if (this.a.LJFF()) {
                        this.a.LJIILJJIL();
                        this.a.l = 0;
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    };
    public final int f = 201105;
    public final int h = 2;

    public final synchronized boolean isClosed() {
        return this.o;
    }

    public final synchronized void LIZ() {
        if (isClosed()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final boolean LJFF() {
        int i = this.l;
        if (i >= 2000 && i >= this.k.size()) {
            return true;
        }
        return false;
    }

    public final void LJIJ() throws IOException {
        while (this.i > this.g) {
            LJIILLIIL(this.k.values().iterator().next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v4, types: [okio.Sink] */
    public final BufferedSink LJI() {
        final Sink sinkAppendingSink;
        InterfaceC2178591A7y interfaceC2178591A7y = this.a;
        ?? AppendingSink = this.c;
        interfaceC2178591A7y.getClass();
        try {
            AppendingSink = Okio.appendingSink(AppendingSink);
            sinkAppendingSink = AppendingSink;
        } catch (FileNotFoundException unused) {
            AppendingSink.getParentFile().mkdirs();
            sinkAppendingSink = Okio.appendingSink(AppendingSink);
        }
        return Okio.buffer(new C2178541A7t(sinkAppendingSink) { // from class: X.1A7v
            @Override // X.C2178541A7t
            public final void onException(IOException iOException) {
                this.b.f4556m = true;
            }
        });
    }

    public final void LJIIJ() throws IOException {
        ((C2178361A7b) this.a).LIZ(this.d);
        Iterator<C1A7M> it = this.k.values().iterator();
        while (it.hasNext()) {
            C1A7M next = it.next();
            int i = 0;
            if (next.LJFF != null) {
                next.LJFF = null;
                while (i < this.h) {
                    ((C2178361A7b) this.a).LIZ(next.LIZJ[i]);
                    ((C2178361A7b) this.a).LIZ(next.LIZLLL[i]);
                    i++;
                }
                it.remove();
            } else {
                while (i < this.h) {
                    this.i += next.LIZIZ[i];
                    i++;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.n && !this.o) {
            for (C1A7M c1a7m : (C1A7M[]) this.k.values().toArray(new C1A7M[this.k.size()])) {
                C1A7R c1a7r = c1a7m.LJFF;
                if (c1a7r != null) {
                    c1a7r.LIZ();
                }
            }
            LJIJ();
            this.j.close();
            this.j = null;
            this.o = true;
            return;
        }
        this.o = true;
    }

    public final synchronized void LJ() {
        if (this.n) {
            return;
        }
        InterfaceC2178591A7y interfaceC2178591A7y = this.a;
        File file = this.e;
        ((C2178361A7b) interfaceC2178591A7y).getClass();
        if (file.exists()) {
            InterfaceC2178591A7y interfaceC2178591A7y2 = this.a;
            File file2 = this.c;
            ((C2178361A7b) interfaceC2178591A7y2).getClass();
            if (file2.exists()) {
                ((C2178361A7b) this.a).LIZ(this.e);
            } else {
                ((C2178361A7b) this.a).LIZJ(this.e, this.c);
            }
        }
        InterfaceC2178591A7y interfaceC2178591A7y3 = this.a;
        File file3 = this.c;
        ((C2178361A7b) interfaceC2178591A7y3).getClass();
        if (file3.exists()) {
            try {
                LJIIL();
                LJIIJ();
                this.n = true;
                return;
            } catch (IOException e) {
                C21753219y3 c21753219y3 = C21753219y3.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DiskLruCache ");
                sb.append(this.b);
                sb.append(" is corrupt: ");
                sb.append(e.getMessage());
                sb.append(", removing");
                String strRelease = StringBuilderCache.release(sb);
                c21753219y3.getClass();
                System.out.println(strRelease);
                close();
                ((C2178361A7b) this.a).LIZIZ(this.b);
                this.o = false;
            }
        } else {
            LJIILJJIL();
            this.n = true;
            return;
        }
    }

    public final void LJIIL() throws IOException {
        InterfaceC2178591A7y interfaceC2178591A7y = this.a;
        File file = this.c;
        interfaceC2178591A7y.getClass();
        BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(file));
        try {
            String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict2 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict3 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict4 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict5 = bufferedSourceBuffer.readUtf8LineStrict();
            if ("libcore.io.DiskLruCache".equals(utf8LineStrict) && ProfileManager.VERSION.equals(utf8LineStrict2) && Integer.toString(this.f).equals(utf8LineStrict3) && Integer.toString(this.h).equals(utf8LineStrict4) && "".equals(utf8LineStrict5)) {
                int i = 0;
                while (true) {
                    try {
                        LJIILIIL(bufferedSourceBuffer.readUtf8LineStrict());
                        i++;
                    } catch (EOFException unused) {
                        this.l = i - this.k.size();
                        if (!bufferedSourceBuffer.exhausted()) {
                            LJIILJJIL();
                        } else {
                            this.j = LJI();
                        }
                        C1292090jcS.LIZJ(bufferedSourceBuffer);
                        return;
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(utf8LineStrict);
                sb.append(", ");
                sb.append(utf8LineStrict2);
                sb.append(", ");
                sb.append(utf8LineStrict4);
                sb.append(", ");
                sb.append(utf8LineStrict5);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            C1292090jcS.LIZJ(bufferedSourceBuffer);
            throw th;
        }
    }

    public final synchronized void LJIILJJIL() {
        Sink sink;
        BufferedSink bufferedSink = this.j;
        if (bufferedSink != null) {
            bufferedSink.close();
        }
        InterfaceC2178591A7y interfaceC2178591A7y = this.a;
        File file = this.d;
        ((C2178361A7b) interfaceC2178591A7y).getClass();
        try {
            sink = Okio.sink(file);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            sink = Okio.sink(file);
        }
        BufferedSink bufferedSinkBuffer = Okio.buffer(sink);
        try {
            bufferedSinkBuffer.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
            bufferedSinkBuffer.writeUtf8(ProfileManager.VERSION).writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.f).writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.h).writeByte(10);
            bufferedSinkBuffer.writeByte(10);
            Iterator<C1A7M> it = this.k.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1A7M next = it.next();
                if (next.LJFF != null) {
                    bufferedSinkBuffer.writeUtf8("DIRTY").writeByte(32);
                    bufferedSinkBuffer.writeUtf8(next.LIZ);
                    bufferedSinkBuffer.writeByte(10);
                } else {
                    bufferedSinkBuffer.writeUtf8("CLEAN").writeByte(32);
                    bufferedSinkBuffer.writeUtf8(next.LIZ);
                    for (long j : next.LIZIZ) {
                        bufferedSinkBuffer.writeByte(32).writeDecimalLong(j);
                    }
                    bufferedSinkBuffer.writeByte(10);
                }
            }
            bufferedSinkBuffer.close();
            InterfaceC2178591A7y interfaceC2178591A7y2 = this.a;
            File file2 = this.c;
            ((C2178361A7b) interfaceC2178591A7y2).getClass();
            if (file2.exists()) {
                ((C2178361A7b) this.a).LIZJ(this.c, this.e);
            }
            ((C2178361A7b) this.a).LIZJ(this.d, this.c);
            ((C2178361A7b) this.a).LIZ(this.e);
            this.j = LJI();
            this.f4556m = false;
        } catch (Throwable th) {
            bufferedSinkBuffer.close();
            throw th;
        }
    }

    public final synchronized void LJIILL(String str) {
        LJ();
        LIZ();
        LJIJI(str);
        C1A7M c1a7m = this.k.get(str);
        if (c1a7m == null) {
            return;
        }
        LJIILLIIL(c1a7m);
    }

    public static void LJIJI(String str) {
        if (s.matcher(str).matches()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keys must match regex [a-z0-9_-]{1,120}: \"");
        sb.append(str);
        sb.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final synchronized C2178431A7i LIZLLL(String str) {
        LJ();
        LIZ();
        LJIJI(str);
        C1A7M c1a7m = this.k.get(str);
        if (c1a7m == null || !c1a7m.LJ) {
            return null;
        }
        C2178431A7i c2178431A7iLIZ = c1a7m.LIZ();
        if (c2178431A7iLIZ == null) {
            return null;
        }
        this.l++;
        this.j.writeUtf8("READ").writeByte(32).writeUtf8(str).writeByte(10);
        if (LJFF()) {
            this.q.execute(this.r);
        }
        return c2178431A7iLIZ;
    }

    public final void LJIILLIIL(C1A7M c1a7m) throws IOException {
        C1A7R c1a7r = c1a7m.LJFF;
        if (c1a7r != null) {
            c1a7r.LIZJ = true;
        }
        for (int i = 0; i < this.h; i++) {
            ((C2178361A7b) this.a).LIZ(c1a7m.LIZJ[i]);
            long j = this.i;
            long[] jArr = c1a7m.LIZIZ;
            this.i = j - jArr[i];
            jArr[i] = 0;
        }
        this.l++;
        this.j.writeUtf8("REMOVE").writeByte(32).writeUtf8(c1a7m.LIZ).writeByte(10);
        this.k.remove(c1a7m.LIZ);
        if (LJFF()) {
            this.q.execute(this.r);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            r1 = 32
            int r2 = r8.indexOf(r1)
            java.lang.String r3 = "unexpected journal line: "
            r5 = -1
            if (r2 == r5) goto Ldd
            int r0 = r2 + 1
            int r4 = r8.indexOf(r1, r0)
            if (r4 != r5) goto L28
            java.lang.String r1 = r8.substring(r0)
            r0 = 6
            if (r2 != r0) goto L2c
            java.lang.String r0 = "REMOVE"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto L2c
            java.util.LinkedHashMap<java.lang.String, X.1A7M> r0 = r7.k
            r0.remove(r1)
            return
        L28:
            java.lang.String r1 = r8.substring(r0, r4)
        L2c:
            java.util.LinkedHashMap<java.lang.String, X.1A7M> r0 = r7.k
            java.lang.Object r6 = r0.get(r1)
            X.1A7M r6 = (X.C1A7M) r6
            if (r6 != 0) goto L40
            X.1A7M r6 = new X.1A7M
            r6.<init>(r7, r1)
            java.util.LinkedHashMap<java.lang.String, X.1A7M> r0 = r7.k
            r0.put(r1, r6)
        L40:
            r1 = 5
            if (r4 == r5) goto La7
            if (r2 != r1) goto Lb9
            java.lang.String r0 = "CLEAN"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto Lb9
            r2 = 1
            int r0 = r4 + 1
            java.lang.String r1 = r8.substring(r0)
            java.lang.String r0 = " "
            java.lang.String[] r5 = r1.split(r0)
            r6.LJ = r2
            r0 = 0
            r6.LJFF = r0
            int r1 = r5.length
            X.1A7I r0 = r6.LJII
            int r0 = r0.h
            if (r1 != r0) goto L8f
            r4 = 0
        L67:
            int r0 = r5.length     // Catch: java.lang.NumberFormatException -> L77
            if (r4 >= r0) goto Lc8
            long[] r2 = r6.LIZIZ     // Catch: java.lang.NumberFormatException -> L77
            r0 = r5[r4]     // Catch: java.lang.NumberFormatException -> L77
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L77
            r2[r4] = r0     // Catch: java.lang.NumberFormatException -> L77
            int r4 = r4 + 1
            goto L67
        L77:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = java.util.Arrays.toString(r5)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L8f:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = java.util.Arrays.toString(r5)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        La7:
            if (r2 != r1) goto Lbd
            java.lang.String r0 = "DIRTY"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto Lc9
            X.1A7R r0 = new X.1A7R
            r0.<init>(r7, r6)
            r6.LJFF = r0
            return
        Lb9:
            if (r4 == r5) goto La7
            if (r4 != r5) goto Lc9
        Lbd:
            r0 = 4
            if (r2 != r0) goto Lc9
            java.lang.String r0 = "READ"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto Lc9
        Lc8:
            return
        Lc9:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        Ldd:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A7I.LJIILIIL(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized X.C1A7R LIZJ(long r7, java.lang.String r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            r6.LJ()     // Catch: java.lang.Throwable -> L62
            r6.LIZ()     // Catch: java.lang.Throwable -> L62
            LJIJI(r9)     // Catch: java.lang.Throwable -> L62
            java.util.LinkedHashMap<java.lang.String, X.1A7M> r0 = r6.k     // Catch: java.lang.Throwable -> L62
            java.lang.Object r2 = r0.get(r9)     // Catch: java.lang.Throwable -> L62
            X.1A7M r2 = (X.C1A7M) r2     // Catch: java.lang.Throwable -> L62
            r3 = -1
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            r5 = 0
            if (r0 == 0) goto L23
            if (r2 == 0) goto L21
            long r3 = r2.LJI     // Catch: java.lang.Throwable -> L62
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 == 0) goto L25
        L21:
            monitor-exit(r6)
            return r5
        L23:
            if (r2 == 0) goto L2b
        L25:
            X.1A7R r0 = r2.LJFF     // Catch: java.lang.Throwable -> L62
            if (r0 == 0) goto L2b
            monitor-exit(r6)
            return r5
        L2b:
            okio.BufferedSink r1 = r6.j     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "DIRTY"
            okio.BufferedSink r1 = r1.writeUtf8(r0)     // Catch: java.lang.Throwable -> L62
            r0 = 32
            okio.BufferedSink r0 = r1.writeByte(r0)     // Catch: java.lang.Throwable -> L62
            okio.BufferedSink r1 = r0.writeUtf8(r9)     // Catch: java.lang.Throwable -> L62
            r0 = 10
            r1.writeByte(r0)     // Catch: java.lang.Throwable -> L62
            okio.BufferedSink r0 = r6.j     // Catch: java.lang.Throwable -> L62
            r0.flush()     // Catch: java.lang.Throwable -> L62
            boolean r0 = r6.f4556m     // Catch: java.lang.Throwable -> L62
            if (r0 == 0) goto L4d
            monitor-exit(r6)
            return r5
        L4d:
            if (r2 != 0) goto L59
            X.1A7M r2 = new X.1A7M     // Catch: java.lang.Throwable -> L62
            r2.<init>(r6, r9)     // Catch: java.lang.Throwable -> L62
            java.util.LinkedHashMap<java.lang.String, X.1A7M> r0 = r6.k     // Catch: java.lang.Throwable -> L62
            r0.put(r9, r2)     // Catch: java.lang.Throwable -> L62
        L59:
            X.1A7R r0 = new X.1A7R     // Catch: java.lang.Throwable -> L62
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L62
            r2.LJFF = r0     // Catch: java.lang.Throwable -> L62
            monitor-exit(r6)
            return r0
        L62:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A7I.LIZJ(long, java.lang.String):X.1A7R");
    }

    public final synchronized void LIZIZ(C1A7R c1a7r, boolean z) {
        C1A7M c1a7m = c1a7r.LIZ;
        if (c1a7m.LJFF == c1a7r) {
            if (z && !c1a7m.LJ) {
                for (int i = 0; i < this.h; i++) {
                    if (c1a7r.LIZIZ[i]) {
                        InterfaceC2178591A7y interfaceC2178591A7y = this.a;
                        File file = c1a7m.LIZLLL[i];
                        ((C2178361A7b) interfaceC2178591A7y).getClass();
                        if (!file.exists()) {
                            c1a7r.LIZ();
                            return;
                        }
                    } else {
                        c1a7r.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Newly created entry didn't create value for index ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.h; i2++) {
                File file2 = c1a7m.LIZLLL[i2];
                if (z) {
                    ((C2178361A7b) this.a).getClass();
                    if (file2.exists()) {
                        File file3 = c1a7m.LIZJ[i2];
                        ((C2178361A7b) this.a).LIZJ(file2, file3);
                        long j = c1a7m.LIZIZ[i2];
                        ((C2178361A7b) this.a).getClass();
                        long length = file3.length();
                        c1a7m.LIZIZ[i2] = length;
                        this.i = (this.i - j) + length;
                    }
                } else {
                    ((C2178361A7b) this.a).LIZ(file2);
                }
            }
            this.l++;
            c1a7m.LJFF = null;
            if (c1a7m.LJ | z) {
                c1a7m.LJ = true;
                this.j.writeUtf8("CLEAN").writeByte(32);
                this.j.writeUtf8(c1a7m.LIZ);
                BufferedSink bufferedSink = this.j;
                for (long j2 : c1a7m.LIZIZ) {
                    bufferedSink.writeByte(32).writeDecimalLong(j2);
                }
                this.j.writeByte(10);
                if (z) {
                    long j3 = this.p;
                    this.p = 1 + j3;
                    c1a7m.LJI = j3;
                }
            } else {
                this.k.remove(c1a7m.LIZ);
                this.j.writeUtf8("REMOVE").writeByte(32);
                this.j.writeUtf8(c1a7m.LIZ);
                this.j.writeByte(10);
            }
            this.j.flush();
            if (this.i > this.g || LJFF()) {
                this.q.execute(this.r);
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1A7h] */
    public C1A7I(InterfaceC2178591A7y interfaceC2178591A7y, File file, long j, TransmitThreadPoolExecutor transmitThreadPoolExecutor) {
        this.a = interfaceC2178591A7y;
        this.b = file;
        this.c = new File(file, "journal");
        this.d = new File(file, "journal.tmp");
        this.e = new File(file, "journal.bkp");
        this.g = j;
        this.q = transmitThreadPoolExecutor;
    }
}
