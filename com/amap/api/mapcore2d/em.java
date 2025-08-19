package com.amap.api.mapcore2d;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* loaded from: classes41.dex */
public final class em implements Closeable {
    public static final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-z0-9_-]{1,120}");
    public static ThreadPoolExecutor b;
    public static final ThreadFactory q;
    public static final OutputStream s;
    public final File c;
    public final File d;
    public final File e;
    public final File f;
    public final int g;
    public long h;
    public final int i;
    public long j;
    public Writer k;
    public int n;
    public en o;
    public int l = 1000;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashMap<String, c> f5192m = new LinkedHashMap<>(0, 0.75f, true);
    public long p = 0;
    public final Callable<Void> r = new Callable<Void>() { // from class: com.amap.api.mapcore2d.em.2
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (em.this) {
                if (em.this.k == null) {
                    return null;
                }
                em.this.l();
                if (em.this.j()) {
                    em.this.i();
                    em.this.n = 0;
                }
                return null;
            }
        }
    };

    private void e(String str) {
        com_amap_api_mapcore2d_em_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_e(this, str);
    }

    public File c() {
        return this.c;
    }

    public static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final class a {
        public final c b;
        public final boolean[] c;
        public boolean d;
        public boolean e;

        public void b() {
            em.this.a(this, false);
        }

        /* renamed from: com.amap.api.mapcore2d.em$a$a, reason: collision with other inner class name */
        public class C0045a extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    a.this.d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    a.this.d = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    a.this.d = true;
                }
            }

            public C0045a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    a.this.d = true;
                }
            }
        }

        public void a() {
            if (this.d) {
                em.this.a(this, false);
                em.this.c(this.b.b);
            } else {
                em.this.a(this, true);
            }
            this.e = true;
        }

        public OutputStream a(int i) {
            FileOutputStream fileOutputStream;
            C0045a c0045a;
            if (i >= 0 && i < em.this.i) {
                synchronized (em.this) {
                    if (this.b.e == this) {
                        if (!this.b.d) {
                            this.c[i] = true;
                        }
                        File fileB = this.b.b(i);
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused) {
                            em.this.c.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(fileB);
                            } catch (FileNotFoundException unused2) {
                                return em.s;
                            }
                        }
                        c0045a = new C0045a(fileOutputStream);
                    } else {
                        throw new IllegalStateException();
                    }
                }
                return c0045a;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected index ");
            sb.append(i);
            sb.append(" to be greater than 0 and less than the maximum value count of ");
            sb.append(em.this.i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public a(c cVar) {
            boolean[] zArr;
            this.b = cVar;
            if (cVar.d) {
                zArr = null;
            } else {
                zArr = new boolean[em.this.i];
            }
            this.c = zArr;
        }
    }

    public final class b implements Closeable {
        public final String b;
        public final long c;
        public final InputStream[] d;
        public final long[] e;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            for (InputStream inputStream : this.d) {
                ep.a(inputStream);
            }
        }

        public InputStream a(int i) {
            return this.d[i];
        }

        public b(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.b = str;
            this.c = j;
            this.d = inputStreamArr;
            this.e = jArr;
        }
    }

    private void k() {
        if (this.k != null) {
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    public void e() throws IOException {
        close();
        ep.a(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        int i = this.n;
        if (i >= 2000 && i >= this.f5192m.size()) {
            return true;
        }
        return false;
    }

    public synchronized void d() {
        k();
        l();
        this.k.flush();
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.amap.api.mapcore2d.em.1
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disklrucache#");
                sb.append(this.a.getAndIncrement());
                return new TransmitThread(runnable, StringBuilderCache.release(sb));
            }
        };
        q = threadFactory;
        b = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        s = new OutputStream() { // from class: com.amap.api.mapcore2d.em.3
            @Override // java.io.OutputStream
            public void write(int i) {
            }
        };
    }

    public static void a() {
        ThreadPoolExecutor threadPoolExecutor = b;
        if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
            b.shutdown();
        }
    }

    public static ThreadPoolExecutor b() {
        try {
            ThreadPoolExecutor threadPoolExecutor = b;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                b = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), q);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        while (true) {
            if (this.j <= this.h && this.f5192m.size() <= this.l) {
                return;
            }
            String key = this.f5192m.entrySet().iterator().next().getKey();
            c(key);
            en enVar = this.o;
            if (enVar != null) {
                enVar.a(key);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.k == null) {
            return;
        }
        Iterator it = new ArrayList(this.f5192m.values()).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.e != null) {
                cVar.e.b();
            }
        }
        l();
        this.k.close();
        this.k = null;
    }

    private void h() throws IOException {
        a(this.e);
        Iterator<c> it = this.f5192m.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i = 0;
            if (next.e == null) {
                while (i < this.i) {
                    this.j += next.c[i];
                    i++;
                }
            } else {
                next.e = null;
                while (i < this.i) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private void g() throws IOException {
        eo eoVar = new eo(new FileInputStream(this.d), ep.a);
        try {
            String strA = eoVar.a();
            String strA2 = eoVar.a();
            String strA3 = eoVar.a();
            String strA4 = eoVar.a();
            String strA5 = eoVar.a();
            if ("libcore.io.DiskLruCache".equals(strA) && ProfileManager.VERSION.equals(strA2) && Integer.toString(this.g).equals(strA3) && Integer.toString(this.i).equals(strA4) && "".equals(strA5)) {
                int i = 0;
                while (true) {
                    try {
                        d(eoVar.a());
                        i++;
                    } catch (EOFException unused) {
                        this.n = i - this.f5192m.size();
                        ep.a(eoVar);
                        return;
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(strA);
                sb.append(", ");
                sb.append(strA2);
                sb.append(", ");
                sb.append(strA4);
                sb.append(", ");
                sb.append(strA5);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            ep.a(eoVar);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i() {
        Writer writer = this.k;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.e), ep.a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write(ProfileManager.VERSION);
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.i));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (c cVar : this.f5192m.values()) {
                if (cVar.e != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DIRTY ");
                    sb.append(cVar.b);
                    sb.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CLEAN ");
                    sb2.append(cVar.b);
                    sb2.append(cVar.a());
                    sb2.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb2));
                }
            }
            bufferedWriter.close();
            if (this.d.exists()) {
                a(this.d, this.f, true);
            }
            a(this.e, this.d, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.f);
            this.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.d, true), ep.a));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    public final class c {
        public final String b;
        public final long[] c;
        public boolean d;
        public a e;
        public long f;

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        private IOException b(String[] strArr) throws IOException {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unexpected journal line: ");
            sb.append(Arrays.toString(strArr));
            throw new IOException(StringBuilderCache.release(sb));
        }

        public File b(int i) {
            File file = em.this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(".");
            sb.append(i);
            sb.append(".tmp");
            return new File(file, StringBuilderCache.release(sb));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String[] strArr) throws IOException {
            if (strArr.length == em.this.i) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        this.c[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw b(strArr);
                    }
                }
                return;
            }
            throw b(strArr);
        }

        public File a(int i) {
            File file = em.this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(".");
            sb.append(i);
            return new File(file, StringBuilderCache.release(sb));
        }

        public c(String str) {
            this.b = str;
            this.c = new long[em.this.i];
        }
    }

    public a b(String str) {
        return a(str, -1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0008 A[PHI: r0
      0x0008: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:3:0x0002, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r2) {
        /*
            r1 = this;
            r0 = 10
            if (r2 < r0) goto L8
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r2 <= r0) goto L9
        L8:
            r2 = r0
        L9:
            r1.l = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.em.a(int):void");
    }

    public void com_amap_api_mapcore2d_em__e$___twin___(String str) {
        if (a.matcher(str).matches()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keys must match regex [a-z0-9_-]{1,120}: \"");
        sb.append(str);
        sb.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            r1 = 32
            int r6 = r9.indexOf(r1)
            java.lang.String r2 = "unexpected journal line: "
            r7 = -1
            if (r6 == r7) goto L9c
            int r0 = r6 + 1
            int r5 = r9.indexOf(r1, r0)
            if (r5 != r7) goto L28
            java.lang.String r1 = r9.substring(r0)
            r0 = 6
            if (r6 != r0) goto L2c
            java.lang.String r0 = "REMOVE"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L2c
            java.util.LinkedHashMap<java.lang.String, com.amap.api.mapcore2d.em$c> r0 = r8.f5192m
            r0.remove(r1)
            return
        L28:
            java.lang.String r1 = r9.substring(r0, r5)
        L2c:
            java.util.LinkedHashMap<java.lang.String, com.amap.api.mapcore2d.em$c> r0 = r8.f5192m
            java.lang.Object r4 = r0.get(r1)
            com.amap.api.mapcore2d.em$c r4 = (com.amap.api.mapcore2d.em.c) r4
            r3 = 0
            if (r4 != 0) goto L41
            com.amap.api.mapcore2d.em$c r4 = new com.amap.api.mapcore2d.em$c
            r4.<init>(r1)
            java.util.LinkedHashMap<java.lang.String, com.amap.api.mapcore2d.em$c> r0 = r8.f5192m
            r0.put(r1, r4)
        L41:
            r1 = 5
            if (r5 == r7) goto L65
            if (r6 != r1) goto L78
            java.lang.String r0 = "CLEAN"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L78
            r2 = 1
            int r0 = r5 + 1
            java.lang.String r1 = r9.substring(r0)
            java.lang.String r0 = " "
            java.lang.String[] r0 = r1.split(r0)
            com.amap.api.mapcore2d.em.c.a(r4, r2)
            com.amap.api.mapcore2d.em.c.a(r4, r3)
            com.amap.api.mapcore2d.em.c.a(r4, r0)
            return
        L65:
            if (r6 != r1) goto L7c
            java.lang.String r0 = "DIRTY"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L88
            com.amap.api.mapcore2d.em$a r0 = new com.amap.api.mapcore2d.em$a
            r0.<init>(r4)
            com.amap.api.mapcore2d.em.c.a(r4, r0)
            return
        L78:
            if (r5 == r7) goto L65
            if (r5 != r7) goto L88
        L7c:
            r0 = 4
            if (r6 != r0) goto L88
            java.lang.String r0 = "READ"
            boolean r0 = r9.startsWith(r0)
            if (r0 == 0) goto L88
            return
        L88:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        L9c:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.em.d(java.lang.String):void");
    }

    public synchronized b a(String str) {
        InputStream inputStream;
        k();
        e(str);
        c cVar = this.f5192m.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.i];
        for (int i = 0; i < this.i; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(cVar.a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.i && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    ep.a(inputStream);
                }
                return null;
            }
        }
        this.n++;
        Writer writer = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("READ ");
        sb.append(str);
        sb.append('\n');
        writer.append((CharSequence) StringBuilderCache.release(sb));
        if (j()) {
            b().submit(this.r);
        }
        return new b(str, cVar.f, inputStreamArr, cVar.c);
    }

    public synchronized boolean c(String str) {
        k();
        e(str);
        c cVar = this.f5192m.get(str);
        if (cVar != null && cVar.e == null) {
            for (int i = 0; i < this.i; i++) {
                File fileA = cVar.a(i);
                if (fileA.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileA)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to delete ");
                    sb.append(fileA);
                    throw new IOException(StringBuilderCache.release(sb));
                }
                this.j -= cVar.c[i];
                cVar.c[i] = 0;
            }
            this.n++;
            Writer writer = this.k;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("REMOVE ");
            sb2.append(str);
            sb2.append('\n');
            writer.append((CharSequence) StringBuilderCache.release(sb2));
            this.f5192m.remove(str);
            if (j()) {
                b().submit(this.r);
            }
            return true;
        }
        return false;
    }

    public static void a(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
    }

    public static void com_amap_api_mapcore2d_em_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_e(em emVar, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                emVar.com_amap_api_mapcore2d_em__e$___twin___(str);
                return;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        emVar.com_amap_api_mapcore2d_em__e$___twin___(str);
    }

    private synchronized a a(String str, long j) {
        k();
        e(str);
        c cVar = this.f5192m.get(str);
        if (j != -1) {
            if (cVar == null || cVar.f != j) {
                return null;
            }
        } else {
            if (cVar == null) {
                cVar = new c(str);
                this.f5192m.put(str, cVar);
            }
            a aVar = new a(cVar);
            cVar.e = aVar;
            Writer writer = this.k;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DIRTY ");
            sb.append(str);
            sb.append('\n');
            writer.write(StringBuilderCache.release(sb));
            this.k.flush();
            return aVar;
        }
        if (cVar.e != null) {
            return null;
        }
        a aVar2 = new a(cVar);
        cVar.e = aVar2;
        Writer writer2 = this.k;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DIRTY ");
        sb2.append(str);
        sb2.append('\n');
        writer2.write(StringBuilderCache.release(sb2));
        this.k.flush();
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(a aVar, boolean z) {
        c cVar = aVar.b;
        if (cVar.e == aVar) {
            if (z && !cVar.d) {
                for (int i = 0; i < this.i; i++) {
                    if (aVar.c[i]) {
                        if (!cVar.b(i).exists()) {
                            aVar.b();
                            return;
                        }
                    } else {
                        aVar.b();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Newly created entry didn't create value for index ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.i; i2++) {
                File fileB = cVar.b(i2);
                if (z) {
                    if (fileB.exists()) {
                        File fileA = cVar.a(i2);
                        fileB.renameTo(fileA);
                        long j = cVar.c[i2];
                        long length = fileA.length();
                        cVar.c[i2] = length;
                        this.j = (this.j - j) + length;
                    }
                } else {
                    a(fileB);
                }
            }
            this.n++;
            cVar.e = null;
            if (cVar.d | z) {
                cVar.d = true;
                Writer writer = this.k;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(cVar.b);
                sb2.append(cVar.a());
                sb2.append('\n');
                writer.write(StringBuilderCache.release(sb2));
                if (z) {
                    long j2 = this.p;
                    this.p = 1 + j2;
                    cVar.f = j2;
                }
            } else {
                this.f5192m.remove(cVar.b);
                Writer writer2 = this.k;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("REMOVE ");
                sb3.append(cVar.b);
                sb3.append('\n');
                writer2.write(StringBuilderCache.release(sb3));
            }
            this.k.flush();
            if (this.j > this.h || j()) {
                b().submit(this.r);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public em(File file, int i, int i2, long j) {
        this.c = file;
        this.g = i;
        this.d = new File(file, "journal");
        this.e = new File(file, "journal.tmp");
        this.f = new File(file, "journal.bkp");
        this.i = i2;
        this.h = j;
    }

    public static em a(File file, int i, int i2, long j) throws IOException {
        if (j > 0) {
            if (i2 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    } else {
                        a(file2, file3, false);
                    }
                }
                em emVar = new em(file, i, i2, j);
                if (emVar.d.exists()) {
                    try {
                        emVar.g();
                        emVar.h();
                        emVar.k = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(emVar.d, true), ep.a));
                        return emVar;
                    } catch (Throwable unused) {
                        emVar.e();
                    }
                }
                file.mkdirs();
                em emVar2 = new em(file, i, i2, j);
                emVar2.i();
                return emVar2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
