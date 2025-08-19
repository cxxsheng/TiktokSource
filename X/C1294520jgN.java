package X;

import O.O;
import Y.ACallableS414S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* renamed from: X.0jgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294520jgN implements Closeable {
    public static final Pattern o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-z0-9_-]{1,120}");
    public static final C1294570jgS p = new OutputStream() { // from class: X.0jgS
        @Override // java.io.OutputStream
        public final void write(int i) {
        }
    };
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final int e;
    public final long f;
    public long h;
    public Writer i;
    public int k;
    public final LinkedHashMap<String, C1294540jgP> j = new LinkedHashMap<>(0, 0.75f, true);
    public long l = 0;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitThreadPoolExecutor f3138m = new TransmitThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final ACallableS414S0100000_27 n = new ACallableS414S0100000_27(this, 45);
    public final int g = 2;

    public final boolean LJ() {
        int i = this.k;
        if (i >= 2000 && i >= this.j.size()) {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL() {
        while (this.h > this.f) {
            LJIILJJIL(this.j.entrySet().iterator().next().getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.i == null) {
            return;
        }
        Iterator it = new ArrayList(this.j.values()).iterator();
        while (it.hasNext()) {
            C1294530jgO c1294530jgO = ((C1294540jgP) it.next()).LIZLLL;
            if (c1294530jgO != null) {
                c1294530jgO.LIZ();
            }
        }
        LJIILLIIL();
        this.i.close();
        this.i = null;
    }

    public final void LJI() throws IOException {
        LIZIZ(this.c);
        Iterator<C1294540jgP> it = this.j.values().iterator();
        while (it.hasNext()) {
            C1294540jgP next = it.next();
            int i = 0;
            if (next.LIZLLL != null) {
                next.LIZLLL = null;
                while (i < this.g) {
                    LIZIZ(next.LIZ(i));
                    LIZIZ(next.LIZIZ(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.g) {
                    this.h += next.LIZIZ[i];
                    i++;
                }
            }
        }
    }

    public final void LJIIJ() throws IOException {
        C1294550jgQ c1294550jgQ = new C1294550jgQ(new FileInputStream(this.b), C1294410jgC.LIZ);
        try {
            String strLIZ = c1294550jgQ.LIZ();
            String strLIZ2 = c1294550jgQ.LIZ();
            String strLIZ3 = c1294550jgQ.LIZ();
            String strLIZ4 = c1294550jgQ.LIZ();
            String strLIZ5 = c1294550jgQ.LIZ();
            if ("libcore.io.DiskLruCache".equals(strLIZ) && ProfileManager.VERSION.equals(strLIZ2) && Integer.toString(this.e).equals(strLIZ3) && Integer.toString(this.g).equals(strLIZ4) && "".equals(strLIZ5)) {
                int i = 0;
                while (true) {
                    try {
                        LJIIL(c1294550jgQ.LIZ());
                        i++;
                    } catch (EOFException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.lru.dis16", "reajou", "java/io/EOFException", ProfileManager.VERSION);
                        this.k = i - this.j.size();
                        if (c1294550jgQ.e == -1) {
                            LJIILIIL();
                        } else {
                            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), C1294410jgC.LIZ));
                        }
                        C1294410jgC.LIZ(c1294550jgQ);
                        return;
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(strLIZ);
                sb.append(", ");
                sb.append(strLIZ2);
                sb.append(", ");
                sb.append(strLIZ4);
                sb.append(", ");
                sb.append(strLIZ5);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            C1294410jgC.LIZ(c1294550jgQ);
            throw th;
        }
    }

    public final synchronized void LJIILIIL() {
        Writer writer = this.i;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), C1294410jgC.LIZ));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write(ProfileManager.VERSION);
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.e));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.g));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (C1294540jgP c1294540jgP : this.j.values()) {
                if (c1294540jgP.LIZLLL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DIRTY ");
                    sb.append(c1294540jgP.LIZ);
                    sb.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CLEAN ");
                    sb2.append(c1294540jgP.LIZ);
                    sb2.append(c1294540jgP.LIZJ());
                    sb2.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb2));
                }
            }
            bufferedWriter.close();
            if (this.b.exists()) {
                LJIILL(this.b, this.d, true);
            }
            LJIILL(this.c, this.b, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.d);
            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), C1294410jgC.LIZ));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    public static void LIZIZ(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
    }

    public static void LJIJ(String str) {
        try {
            if (!o.matcher(str).matches()) {
                throw new IllegalArgumentException(O.C("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.lru.dis16", "validateKey", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final C1294530jgO LIZJ(String str) {
        synchronized (this) {
            if (this.i != null) {
                LJIJ(str);
                C1294540jgP c1294540jgP = this.j.get(str);
                if (c1294540jgP == null) {
                    c1294540jgP = new C1294540jgP(this, str);
                    this.j.put(str, c1294540jgP);
                } else if (c1294540jgP.LIZLLL != null) {
                    return null;
                }
                C1294530jgO c1294530jgO = new C1294530jgO(this, c1294540jgP);
                c1294540jgP.LIZLLL = c1294530jgO;
                Writer writer = this.i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DIRTY ");
                sb.append(str);
                sb.append('\n');
                writer.write(StringBuilderCache.release(sb));
                this.i.flush();
                return c1294530jgO;
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized C1294440jgF LIZLLL(String str) {
        InputStream inputStream;
        if (this.i != null) {
            LJIJ(str);
            C1294540jgP c1294540jgP = this.j.get(str);
            if (c1294540jgP == null) {
                return null;
            }
            if (!c1294540jgP.LIZJ) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.g];
            for (int i = 0; i < this.g; i++) {
                try {
                    inputStreamArr[i] = new FileInputStream(c1294540jgP.LIZ(i));
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.lru.dis16", "g", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    for (int i2 = 0; i2 < this.g && (inputStream = inputStreamArr[i2]) != null; i2++) {
                        C1294410jgC.LIZ(inputStream);
                    }
                    return null;
                }
            }
            this.k++;
            Writer writer = this.i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("READ ");
            sb.append(str);
            sb.append('\n');
            writer.append((CharSequence) StringBuilderCache.release(sb));
            if (LJ()) {
                this.f3138m.submit(this.n);
            }
            return new C1294440jgF(inputStreamArr);
        }
        throw new IllegalStateException("cache is closed");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.String r8) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1294520jgN.LJIIL(java.lang.String):void");
    }

    public final synchronized void LJIILJJIL(String str) {
        if (this.i != null) {
            LJIJ(str);
            C1294540jgP c1294540jgP = this.j.get(str);
            if (c1294540jgP != null && c1294540jgP.LIZLLL == null) {
                for (int i = 0; i < this.g; i++) {
                    File fileLIZ = c1294540jgP.LIZ(i);
                    if (fileLIZ.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("failed to delete ");
                        sb.append(fileLIZ);
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                    long j = this.h;
                    long[] jArr = c1294540jgP.LIZIZ;
                    this.h = j - jArr[i];
                    jArr[i] = 0;
                }
                this.k++;
                Writer writer = this.i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("REMOVE ");
                sb2.append(str);
                sb2.append('\n');
                writer.append((CharSequence) StringBuilderCache.release(sb2));
                this.j.remove(str);
                if (LJ()) {
                    this.f3138m.submit(this.n);
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    public final synchronized void LIZ(C1294530jgO c1294530jgO, boolean z) {
        C1294540jgP c1294540jgP = c1294530jgO.LIZ;
        if (c1294540jgP.LIZLLL == c1294530jgO) {
            if (z && !c1294540jgP.LIZJ) {
                for (int i = 0; i < this.g; i++) {
                    if (c1294530jgO.LIZIZ[i]) {
                        if (!c1294540jgP.LIZIZ(i).exists()) {
                            c1294530jgO.LIZ();
                            return;
                        }
                    } else {
                        c1294530jgO.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Newly created entry didn't create value for index ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.g; i2++) {
                File fileLIZIZ = c1294540jgP.LIZIZ(i2);
                if (z) {
                    if (fileLIZIZ.exists()) {
                        File fileLIZ = c1294540jgP.LIZ(i2);
                        fileLIZIZ.renameTo(fileLIZ);
                        long j = c1294540jgP.LIZIZ[i2];
                        long length = fileLIZ.length();
                        c1294540jgP.LIZIZ[i2] = length;
                        this.h = (this.h - j) + length;
                    }
                } else {
                    LIZIZ(fileLIZIZ);
                }
            }
            this.k++;
            c1294540jgP.LIZLLL = null;
            if (c1294540jgP.LIZJ | z) {
                c1294540jgP.LIZJ = true;
                Writer writer = this.i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1294540jgP.LIZ);
                sb2.append(c1294540jgP.LIZJ());
                sb2.append('\n');
                writer.write(StringBuilderCache.release(sb2));
                if (z) {
                    this.l++;
                    c1294540jgP.getClass();
                }
            } else {
                this.j.remove(c1294540jgP.LIZ);
                Writer writer2 = this.i;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("REMOVE ");
                sb3.append(c1294540jgP.LIZ);
                sb3.append('\n');
                writer2.write(StringBuilderCache.release(sb3));
            }
            this.i.flush();
            if (this.h > this.f || LJ()) {
                this.f3138m.submit(this.n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public static void LJIILL(File file, File file2, boolean z) throws IOException {
        if (z) {
            LIZIZ(file2);
        }
        if (file.renameTo(file2)) {
        } else {
            throw new IOException();
        }
    }

    public C1294520jgN(File file, int i, long j) {
        this.a = file;
        this.e = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
    }

    public static C1294520jgN LJFF(File file, int i, long j) throws IOException {
        if (j > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                } else {
                    LJIILL(file2, file3, false);
                }
            }
            C1294520jgN c1294520jgN = new C1294520jgN(file, i, j);
            if (c1294520jgN.b.exists()) {
                try {
                    c1294520jgN.LJIIJ();
                    c1294520jgN.LJI();
                    return c1294520jgN;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.dis4.lru.dis16", "op", "java/io/IOException", ProfileManager.VERSION);
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DiskLruCache ");
                    sb.append(file);
                    sb.append(" is corrupt: ");
                    sb.append(e.getMessage());
                    sb.append(", removing");
                    printStream.println(StringBuilderCache.release(sb));
                    c1294520jgN.close();
                    C1294410jgC.LIZIZ(c1294520jgN.a);
                }
            }
            file.mkdirs();
            C1294520jgN c1294520jgN2 = new C1294520jgN(file, i, j);
            c1294520jgN2.LJIILIIL();
            return c1294520jgN2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
