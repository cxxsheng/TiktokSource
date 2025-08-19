package com.amap.api.col.s;

import O.O;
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
import java.nio.charset.Charset;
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
public final class cw implements Closeable {
    public static final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-z0-9_-]{1,120}");
    public static final Charset b = Charset.forName("US-ASCII");
    public static final Charset c = Charset.forName("UTF-8");
    public static ThreadPoolExecutor d;
    public static final ThreadFactory r;

    /* renamed from: t, reason: collision with root package name */
    public static final OutputStream f5155t;
    public final File e;
    public final File f;
    public final File g;
    public final File h;
    public long j;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public Writer f5156m;
    public int p;
    public int n = 1000;
    public final LinkedHashMap<String, c> o = new LinkedHashMap<>(0, 0.75f, true);
    public long q = 0;
    public final Callable<Void> s = new Callable<Void>() { // from class: com.amap.api.col.s.cw.2
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (cw.this) {
                if (cw.this.f5156m == null) {
                    return null;
                }
                cw.this.k();
                if (cw.this.i()) {
                    cw.this.h();
                    cw.e(cw.this);
                }
                return null;
            }
        }
    };
    public final int i = 1;
    public final int k = 1;

    public static void e(String str) {
        com_amap_api_col_s_cw_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_e3(str);
    }

    public final File a() {
        return this.e;
    }

    public final class a {
        public final c b;
        public final boolean[] c;
        public boolean d;
        public boolean e;

        public final void c() {
            cw.this.a(this, false);
        }

        /* renamed from: com.amap.api.col.s.cw$a$a, reason: collision with other inner class name */
        public class C0041a extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() throws IOException {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }

            public C0041a(OutputStream outputStream) {
                super(outputStream);
            }

            public /* synthetic */ C0041a(a aVar, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) throws IOException {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    a.c(a.this);
                }
            }
        }

        public final void b() {
            if (this.d) {
                cw.this.a(this, false);
                cw.this.c(this.b.b);
            } else {
                cw.this.a(this, true);
            }
            this.e = true;
        }

        public final OutputStream a() {
            FileOutputStream fileOutputStream;
            C0041a c0041a;
            if (cw.this.k > 0) {
                synchronized (cw.this) {
                    if (this.b.e == this) {
                        byte b = 0;
                        if (!this.b.d) {
                            this.c[0] = true;
                        }
                        File fileB = this.b.b(0);
                        try {
                            fileOutputStream = new FileOutputStream(fileB);
                        } catch (FileNotFoundException unused) {
                            cw.this.e.mkdirs();
                            try {
                                fileOutputStream = new FileOutputStream(fileB);
                            } catch (FileNotFoundException unused2) {
                                return cw.f5155t;
                            }
                        }
                        c0041a = new C0041a(this, fileOutputStream, b);
                    } else {
                        throw new IllegalStateException();
                    }
                }
                return c0041a;
            }
            throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + cw.this.k);
        }

        public static /* synthetic */ boolean c(a aVar) {
            aVar.d = true;
            return true;
        }

        public a(c cVar) {
            boolean[] zArr;
            this.b = cVar;
            if (cVar.d) {
                zArr = null;
            } else {
                zArr = new boolean[cw.this.k];
            }
            this.c = zArr;
        }

        public /* synthetic */ a(cw cwVar, c cVar, byte b) {
            this(cVar);
        }
    }

    public final class b implements Closeable {
        public final String b;
        public final long c;
        public final InputStream[] d;
        public final long[] e;

        public final InputStream a() {
            return this.d[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            for (InputStream inputStream : this.d) {
                cw.a(inputStream);
            }
        }

        public b(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.b = str;
            this.c = j;
            this.d = inputStreamArr;
            this.e = jArr;
        }

        public /* synthetic */ b(cw cwVar, String str, long j, InputStream[] inputStreamArr, long[] jArr, byte b) {
            this(str, j, inputStreamArr, jArr);
        }
    }

    private void j() {
        if (this.f5156m != null) {
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final void c() throws IOException {
        close();
        b(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        int i = this.p;
        if (i >= 2000 && i >= this.o.size()) {
            return true;
        }
        return false;
    }

    public final synchronized void b() {
        j();
        k();
        this.f5156m.flush();
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.amap.api.col.s.cw.1
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new TransmitThread(runnable, "disklrucache#" + this.a.getAndIncrement());
            }
        };
        r = threadFactory;
        d = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        f5155t = new OutputStream() { // from class: com.amap.api.col.s.cw.3
            @Override // java.io.OutputStream
            public final void write(int i) {
            }
        };
    }

    public static ThreadPoolExecutor e() {
        try {
            ThreadPoolExecutor threadPoolExecutor = d;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                d = new TransmitThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), r);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        while (true) {
            if (this.l <= this.j && this.o.size() <= this.n) {
                return;
            } else {
                c(this.o.entrySet().iterator().next().getKey());
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f5156m == null) {
            return;
        }
        Iterator it = new ArrayList(this.o.values()).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.e != null) {
                cVar.e.c();
            }
        }
        k();
        this.f5156m.close();
        this.f5156m = null;
    }

    private void g() throws IOException {
        a(this.g);
        Iterator<c> it = this.o.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i = 0;
            if (next.e == null) {
                while (i < this.k) {
                    this.l += next.c[i];
                    i++;
                }
            } else {
                next.e = null;
                while (i < this.k) {
                    a(next.a(i));
                    a(next.b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final class c {
        public final String b;
        public final long[] c;
        public boolean d;
        public a e;
        public long f;

        public final String a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public static /* synthetic */ boolean a(c cVar) {
            cVar.d = true;
            return true;
        }

        public static IOException a(String[] strArr) throws IOException {
            throw new IOException(O.C("unexpected journal line: ", Arrays.toString(strArr)));
        }

        public final File b(int i) {
            File file = cw.this.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(".");
            sb.append(i);
            sb.append(".tmp");
            return new File(file, StringBuilderCache.release(sb));
        }

        public final File a(int i) {
            File file = cw.this.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(".");
            sb.append(i);
            return new File(file, StringBuilderCache.release(sb));
        }

        public c(String str) {
            this.b = str;
            this.c = new long[cw.this.k];
        }

        public static /* synthetic */ void a(c cVar, String[] strArr) throws IOException {
            if (strArr.length == cw.this.k) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        cVar.c[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        throw a(strArr);
                    }
                }
                return;
            }
            throw a(strArr);
        }

        public /* synthetic */ c(cw cwVar, String str, byte b) {
            this(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        Writer writer = this.f5156m;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g), b));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write(ProfileManager.VERSION);
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.i));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.k));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (c cVar : this.o.values()) {
                if (cVar.e != null) {
                    bufferedWriter.write("DIRTY " + cVar.b + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + cVar.b + cVar.a() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.f.exists()) {
                a(this.f, this.h, true);
            }
            a(this.g, this.f, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.h);
            this.f5156m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f, true), b));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    private void f() throws IOException {
        String strA;
        String strSubstring;
        cx cxVar = new cx(new FileInputStream(this.f), b);
        try {
            String strA2 = cxVar.a();
            String strA3 = cxVar.a();
            String strA4 = cxVar.a();
            String strA5 = cxVar.a();
            String strA6 = cxVar.a();
            if ("libcore.io.DiskLruCache".equals(strA2) && ProfileManager.VERSION.equals(strA3) && Integer.toString(this.i).equals(strA4) && Integer.toString(this.k).equals(strA5) && "".equals(strA6)) {
                byte b2 = 0;
                int i = 0;
                while (true) {
                    try {
                        strA = cxVar.a();
                        int iIndexOf = strA.indexOf(32);
                        if (iIndexOf != -1) {
                            int i2 = iIndexOf + 1;
                            int iIndexOf2 = strA.indexOf(32, i2);
                            if (iIndexOf2 == -1) {
                                strSubstring = strA.substring(i2);
                                if (iIndexOf == 6 && strA.startsWith("REMOVE")) {
                                    this.o.remove(strSubstring);
                                }
                                i++;
                            } else {
                                strSubstring = strA.substring(i2, iIndexOf2);
                            }
                            c cVar = this.o.get(strSubstring);
                            if (cVar == null) {
                                cVar = new c(this, strSubstring, b2);
                                this.o.put(strSubstring, cVar);
                            }
                            if (iIndexOf2 != -1) {
                                if (iIndexOf == 5 && strA.startsWith("CLEAN")) {
                                    String[] strArrSplit = strA.substring(iIndexOf2 + 1).split(" ");
                                    c.a(cVar);
                                    cVar.e = null;
                                    c.a(cVar, strArrSplit);
                                    i++;
                                } else if (iIndexOf2 != -1) {
                                    if (iIndexOf2 != -1) {
                                        break;
                                    }
                                    if (iIndexOf != 4 || !strA.startsWith("READ")) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                            if (iIndexOf == 5) {
                                if (!strA.startsWith("DIRTY")) {
                                    break;
                                }
                                cVar.e = new a(this, cVar, b2);
                                i++;
                            }
                            if (iIndexOf != 4) {
                                break;
                            }
                            break;
                            break;
                        }
                        throw new IOException("unexpected journal line: ".concat(strA));
                    } catch (EOFException unused) {
                        this.p = i - this.o.size();
                        a(cxVar);
                        return;
                    }
                }
                throw new IOException("unexpected journal line: ".concat(strA));
            }
            throw new IOException(O.C("unexpected journal header: [", strA2, ", ", strA3, ", ", strA5, ", ", strA6, "]"));
        } catch (Throwable th) {
            a(cxVar);
            throw th;
        }
    }

    public static /* synthetic */ int e(cw cwVar) {
        cwVar.p = 0;
        return 0;
    }

    public final a b(String str) {
        return d(str);
    }

    public static void com_amap_api_col_s_cw__e$___twin___(String str) {
        if (a.matcher(str).matches()) {
        } else {
            throw new IllegalArgumentException(O.C("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
        }
    }

    public static void com_amap_api_col_s_cw_com_ss_android_ugc_aweme_lancet_AmapTarget34Lancet_e3(String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                com_amap_api_col_s_cw__e$___twin___(str);
                return;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        com_amap_api_col_s_cw__e$___twin___(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0008 A[PHI: r0
      0x0008: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:3:0x0002, B:5:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r2) {
        /*
            r1 = this;
            r0 = 10
            if (r2 < r0) goto L8
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r2 <= r0) goto L9
        L8:
            r2 = r0
        L9:
            r1.n = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.cw.a(int):void");
    }

    public static void a(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
    }

    public static void b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    b(file2);
                }
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
                }
            }
            return;
        }
        throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
    }

    private synchronized a d(String str) {
        j();
        e(str);
        c cVar = this.o.get(str);
        byte b2 = 0;
        if (cVar == null) {
            cVar = new c(this, str, b2);
            this.o.put(str, cVar);
        } else if (cVar.e != null) {
            return null;
        }
        a aVar = new a(this, cVar, b2);
        cVar.e = aVar;
        this.f5156m.write("DIRTY " + str + '\n');
        this.f5156m.flush();
        return aVar;
    }

    public final synchronized b a(String str) {
        InputStream inputStream;
        j();
        e(str);
        c cVar = this.o.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.k];
        for (int i = 0; i < this.k; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(cVar.a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.k && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    a(inputStream);
                }
                return null;
            }
        }
        this.p++;
        this.f5156m.append((CharSequence) ("READ " + str + '\n'));
        if (i()) {
            e().submit(this.s);
        }
        return new b(this, str, cVar.f, inputStreamArr, cVar.c, (byte) 0);
    }

    public final synchronized boolean c(String str) {
        j();
        e(str);
        c cVar = this.o.get(str);
        if (cVar != null && cVar.e == null) {
            for (int i = 0; i < this.k; i++) {
                File fileA = cVar.a(i);
                if (fileA.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileA)) {
                    throw new IOException("failed to delete ".concat(String.valueOf(fileA)));
                }
                this.l -= cVar.c[i];
                cVar.c[i] = 0;
            }
            this.p++;
            this.f5156m.append((CharSequence) ("REMOVE " + str + '\n'));
            this.o.remove(str);
            if (i()) {
                e().submit(this.s);
            }
            return true;
        }
        return false;
    }

    public static void a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public cw(File file, long j) {
        this.e = file;
        this.f = new File(file, "journal");
        this.g = new File(file, "journal.tmp");
        this.h = new File(file, "journal.bkp");
        this.j = j;
    }

    public static cw a(File file, long j) throws IOException {
        if (j > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                } else {
                    a(file2, file3, false);
                }
            }
            cw cwVar = new cw(file, j);
            if (cwVar.f.exists()) {
                try {
                    cwVar.f();
                    cwVar.g();
                    cwVar.f5156m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(cwVar.f, true), b));
                    return cwVar;
                } catch (Throwable unused) {
                    cwVar.c();
                }
            }
            file.mkdirs();
            cw cwVar2 = new cw(file, j);
            cwVar2.h();
            return cwVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(a aVar, boolean z) {
        c cVar = aVar.b;
        if (cVar.e == aVar) {
            if (z && !cVar.d) {
                for (int i = 0; i < this.k; i++) {
                    if (aVar.c[i]) {
                        if (!cVar.b(i).exists()) {
                            aVar.c();
                            return;
                        }
                    } else {
                        aVar.c();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.k; i2++) {
                File fileB = cVar.b(i2);
                if (z) {
                    if (fileB.exists()) {
                        File fileA = cVar.a(i2);
                        fileB.renameTo(fileA);
                        long j = cVar.c[i2];
                        long length = fileA.length();
                        cVar.c[i2] = length;
                        this.l = (this.l - j) + length;
                    }
                } else {
                    a(fileB);
                }
            }
            this.p++;
            cVar.e = null;
            if (cVar.d | z) {
                c.a(cVar);
                this.f5156m.write("CLEAN " + cVar.b + cVar.a() + '\n');
                if (z) {
                    long j2 = this.q;
                    this.q = 1 + j2;
                    cVar.f = j2;
                }
            } else {
                this.o.remove(cVar.b);
                this.f5156m.write("REMOVE " + cVar.b + '\n');
            }
            this.f5156m.flush();
            if (this.l > this.j || i()) {
                e().submit(this.s);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public static void a(File file, File file2, boolean z) throws IOException {
        if (z) {
            a(file2);
        }
        if (file.renameTo(file2)) {
        } else {
            throw new IOException();
        }
    }
}
