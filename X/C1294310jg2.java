package X;

import Y.ACallableS414S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0jg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294310jg2 implements Closeable {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final long f;
    public long h;
    public Writer i;
    public int k;
    public final LinkedHashMap<String, C568540MBl> j = new LinkedHashMap<>(0, 0.75f, true);
    public long l = 0;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitThreadPoolExecutor f3136m = new TransmitThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0jg5
        @Override // java.util.concurrent.ThreadFactory
        public final synchronized Thread newThread(Runnable runnable) {
            TransmitThread transmitThread;
            transmitThread = new TransmitThread(runnable, "glide-disk-lru-cache-thread");
            ThreadMethodProxy.setPriority(transmitThread, 1);
            return transmitThread;
        }
    });
    public final ACallableS414S0100000_27 n = new ACallableS414S0100000_27(this, 36);
    public final int e = 1;
    public final int g = 1;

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
            C568530MBk c568530MBk = ((C568540MBl) it.next()).LJFF;
            if (c568530MBk != null) {
                c568530MBk.LIZ();
            }
        }
        LJIILLIIL();
        this.i.close();
        this.i = null;
    }

    public final void LJI() throws IOException {
        LIZIZ(this.c);
        Iterator<C568540MBl> it = this.j.values().iterator();
        while (it.hasNext()) {
            C568540MBl next = it.next();
            int i = 0;
            if (next.LJFF != null) {
                next.LJFF = null;
                while (i < this.g) {
                    LIZIZ(next.LIZJ[i]);
                    LIZIZ(next.LIZLLL[i]);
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

    public final void LJIIJ() {
        C1294320jg3 c1294320jg3 = new C1294320jg3(new FileInputStream(this.b), C1294350jg6.LIZ);
        try {
            String strLIZ = c1294320jg3.LIZ();
            String strLIZ2 = c1294320jg3.LIZ();
            String strLIZ3 = c1294320jg3.LIZ();
            String strLIZ4 = c1294320jg3.LIZ();
            String strLIZ5 = c1294320jg3.LIZ();
            if ("libcore.io.DiskLruCache".equals(strLIZ) && ProfileManager.VERSION.equals(strLIZ2) && Integer.toString(this.e).equals(strLIZ3) && Integer.toString(this.g).equals(strLIZ4) && "".equals(strLIZ5)) {
                int i = 0;
                while (true) {
                    try {
                        LJIIL(c1294320jg3.LIZ());
                        i++;
                    } catch (EOFException e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.dis11.dis16", "reajou", "java/io/EOFException", ProfileManager.VERSION);
                        this.k = i - this.j.size();
                        if (c1294320jg3.e == -1) {
                            LJIILIIL();
                        } else {
                            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), C1294350jg6.LIZ));
                        }
                        try {
                            c1294320jg3.close();
                            return;
                        } catch (RuntimeException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.tr.dis11.uti4", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                            throw e2;
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.tr.dis11.uti4", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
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
            try {
                c1294320jg3.close();
                throw th;
            } catch (RuntimeException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.u.a.ed.tr.dis11.uti4", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e4;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.u.a.ed.tr.dis11.uti4", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    public final synchronized void LJIILIIL() {
        Writer writer = this.i;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), C1294350jg6.LIZ));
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
            for (C568540MBl c568540MBl : this.j.values()) {
                if (c568540MBl.LJFF != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DIRTY ");
                    sb.append(c568540MBl.LIZ);
                    sb.append('\n');
                    bufferedWriter.write(StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CLEAN ");
                    sb2.append(c568540MBl.LIZ);
                    sb2.append(c568540MBl.LIZ());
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
            this.i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), C1294350jg6.LIZ));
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

    public final C568530MBk LIZJ(String str) {
        synchronized (this) {
            if (this.i != null) {
                C568540MBl c568540MBl = this.j.get(str);
                if (c568540MBl == null) {
                    c568540MBl = new C568540MBl(this, str);
                    this.j.put(str, c568540MBl);
                } else if (c568540MBl.LJFF != null) {
                    return null;
                }
                C568530MBk c568530MBk = new C568530MBk(this, c568540MBl);
                c568540MBl.LJFF = c568530MBk;
                this.i.append((CharSequence) "DIRTY");
                this.i.append(' ');
                this.i.append((CharSequence) str);
                this.i.append('\n');
                this.i.flush();
                return c568530MBk;
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized C568230MAg LIZLLL(String str) {
        if (this.i != null) {
            C568540MBl c568540MBl = this.j.get(str);
            if (c568540MBl == null) {
                return null;
            }
            if (!c568540MBl.LJ) {
                return null;
            }
            for (File file : c568540MBl.LIZJ) {
                if (!file.exists()) {
                    return null;
                }
            }
            this.k++;
            this.i.append((CharSequence) "READ");
            this.i.append(' ');
            this.i.append((CharSequence) str);
            this.i.append('\n');
            if (LJ()) {
                this.f3136m.submit(this.n);
            }
            return new C568230MAg(c568540MBl.LIZJ);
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1294310jg2.LJIIL(java.lang.String):void");
    }

    public final synchronized void LJIILJJIL(String str) {
        if (this.i != null) {
            C568540MBl c568540MBl = this.j.get(str);
            if (c568540MBl != null && c568540MBl.LJFF == null) {
                for (int i = 0; i < this.g; i++) {
                    File file = c568540MBl.LIZJ[i];
                    if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("failed to delete ");
                        sb.append(file);
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                    long j = this.h;
                    long[] jArr = c568540MBl.LIZIZ;
                    this.h = j - jArr[i];
                    jArr[i] = 0;
                }
                this.k++;
                this.i.append((CharSequence) "REMOVE");
                this.i.append(' ');
                this.i.append((CharSequence) str);
                this.i.append('\n');
                this.j.remove(str);
                if (LJ()) {
                    this.f3136m.submit(this.n);
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    public C1294310jg2(File file, long j) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f = j;
    }

    public static C1294310jg2 LJFF(File file, long j) throws IOException {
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
            C1294310jg2 c1294310jg2 = new C1294310jg2(file, j);
            if (c1294310jg2.b.exists()) {
                try {
                    c1294310jg2.LJIIJ();
                    c1294310jg2.LJI();
                    return c1294310jg2;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.dis11.dis16", "op", "java/io/IOException", ProfileManager.VERSION);
                    PrintStream printStream = System.out;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DiskLruCache ");
                    sb.append(file);
                    sb.append(" is corrupt: ");
                    sb.append(e.getMessage());
                    sb.append(", removing");
                    printStream.println(StringBuilderCache.release(sb));
                    c1294310jg2.close();
                    C1294350jg6.LIZ(c1294310jg2.a);
                }
            }
            file.mkdirs();
            C1294310jg2 c1294310jg22 = new C1294310jg2(file, j);
            c1294310jg22.LJIILIIL();
            return c1294310jg22;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final synchronized void LIZ(C568530MBk c568530MBk, boolean z) {
        C568540MBl c568540MBl = c568530MBk.LIZ;
        if (c568540MBl.LJFF == c568530MBk) {
            if (z && !c568540MBl.LJ) {
                for (int i = 0; i < this.g; i++) {
                    if (c568530MBk.LIZIZ[i]) {
                        if (!c568540MBl.LIZLLL[i].exists()) {
                            c568530MBk.LIZ();
                            return;
                        }
                    } else {
                        c568530MBk.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Newly created entry didn't create value for index ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.g; i2++) {
                File file = c568540MBl.LIZLLL[i2];
                if (z) {
                    if (file.exists()) {
                        File file2 = c568540MBl.LIZJ[i2];
                        file.renameTo(file2);
                        long j = c568540MBl.LIZIZ[i2];
                        long length = file2.length();
                        c568540MBl.LIZIZ[i2] = length;
                        this.h = (this.h - j) + length;
                    }
                } else {
                    LIZIZ(file);
                }
            }
            this.k++;
            c568540MBl.LJFF = null;
            if (c568540MBl.LJ | z) {
                c568540MBl.LJ = true;
                this.i.append((CharSequence) "CLEAN");
                this.i.append(' ');
                this.i.append((CharSequence) c568540MBl.LIZ);
                this.i.append((CharSequence) c568540MBl.LIZ());
                this.i.append('\n');
                if (z) {
                    this.l++;
                    c568540MBl.getClass();
                }
            } else {
                this.j.remove(c568540MBl.LIZ);
                this.i.append((CharSequence) "REMOVE");
                this.i.append(' ');
                this.i.append((CharSequence) c568540MBl.LIZ);
                this.i.append('\n');
            }
            this.i.flush();
            if (this.h > this.f || LJ()) {
                this.f3136m.submit(this.n);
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
}
