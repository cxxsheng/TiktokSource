package X;

import Y.ACallableS414S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0jEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277380jEj implements Closeable {
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final long f;
    public long g;
    public Writer h;
    public int j;
    public final LinkedHashMap<String, C1277390jEk> i = new LinkedHashMap<>(0, 0.75f, true);
    public final ExecutorService k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final ACallableS414S0100000_27 l = new ACallableS414S0100000_27(this, 1);
    public final int e = 1;

    public final boolean LIZJ() {
        int i = this.j;
        if (i >= 2000 && i >= this.i.size()) {
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.h == null) {
            return;
        }
        LJIILJJIL();
        this.h.close();
        this.h = null;
    }

    public final void LJ() throws IOException {
        if (this.d.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.d)) {
            throw new IOException("journalFileTmp delete failed");
        }
        Iterator<C1277390jEk> it = this.i.values().iterator();
        while (it.hasNext()) {
            this.g += it.next().LIZIZ;
        }
    }

    public final void LJIILJJIL() {
        while (this.g > this.f && this.i.size() > 1) {
            LJIILIIL(this.i.entrySet().iterator().next().getKey());
        }
    }

    public final void LJI() throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(this.c), StandardCharsets.UTF_8), 8192);
        try {
            String line = bufferedReader.readLine();
            String line2 = bufferedReader.readLine();
            String line3 = bufferedReader.readLine();
            if (!"libcore.io.DiskLruManager".equals(line) || !ProfileManager.VERSION.equals(line2) || !Integer.toString(this.e).equals(line3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(line);
                sb.append(", ");
                sb.append(line2);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
            while (true) {
                String line4 = bufferedReader.readLine();
                if (line4 != null) {
                    LJIIJ(line4);
                } else {
                    try {
                        bufferedReader.close();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.cla.cla2.t.ut.dis23", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
                throw th;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.cla.cla2.t.ut.dis23", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                throw th;
            }
        }
    }

    public final synchronized void LJIIL() {
        Writer writer = this.h;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.d), 8192);
        bufferedWriter.write("libcore.io.DiskLruManager");
        bufferedWriter.write("\n");
        bufferedWriter.write(ProfileManager.VERSION);
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.e));
        bufferedWriter.write("\n");
        for (C1277390jEk c1277390jEk : this.i.values()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PUT;#;");
            sb.append(c1277390jEk.LIZ);
            sb.append(";#;");
            sb.append(c1277390jEk.LIZIZ);
            sb.append('\n');
            bufferedWriter.write(StringBuilderCache.release(sb));
        }
        bufferedWriter.close();
        this.d.renameTo(this.c);
        this.h = new BufferedWriter(new FileWriter(this.c, true), 8192);
    }

    public static void LIZ(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZ(file2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not a directory: ");
        sb.append(file);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LJIILL(String str) {
        if (!str.contains(";#;") && !str.contains("\n") && !str.contains("\r")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keys must not contain ;#; or newlines: \"");
        sb.append(str);
        sb.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final synchronized File LIZIZ(String str) {
        if (this.h != null) {
            LJIILL(str);
            C1277390jEk c1277390jEk = this.i.get(str);
            if (c1277390jEk == null) {
                return null;
            }
            this.j++;
            Writer writer = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GET;#;");
            sb.append(str);
            sb.append('\n');
            writer.write(StringBuilderCache.release(sb));
            if (LIZJ()) {
                this.k.submit(this.l);
            }
            return new File(c1277390jEk.LIZJ.b, c1277390jEk.LIZ);
        }
        throw new IllegalStateException("manager is closed");
    }

    public final synchronized void LJIILIIL(String str) {
        if (this.h != null) {
            LJIILL(str);
            C1277390jEk c1277390jEk = this.i.get(str);
            if (c1277390jEk == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(c1277390jEk.LIZJ.b, c1277390jEk.LIZ));
            this.g -= c1277390jEk.LIZIZ;
            c1277390jEk.LIZIZ = 0L;
            this.i.remove(str);
            Writer writer = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("REMOVE;#;");
            sb.append(str);
            sb.append('\n');
            writer.write(StringBuilderCache.release(sb));
            this.h.flush();
            this.j++;
            if (LIZJ()) {
                this.k.submit(this.l);
            }
            return;
        }
        throw new IllegalStateException("manager is closed");
    }

    public final synchronized void LJFF(String str) {
        if (this.h != null) {
            LJIILL(str);
            C1277390jEk c1277390jEk = this.i.get(str);
            if (c1277390jEk == null) {
                c1277390jEk = new C1277390jEk(this, str);
                this.i.put(str, c1277390jEk);
            }
            File file = new File(c1277390jEk.LIZJ.b, c1277390jEk.LIZ);
            if (file.exists()) {
                long j = c1277390jEk.LIZIZ;
                long length = file.length();
                c1277390jEk.LIZIZ = length;
                this.g = (this.g - j) + length;
                Writer writer = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PUT;#;");
                sb.append(c1277390jEk.LIZ);
                sb.append(";#;");
                sb.append(c1277390jEk.LIZIZ);
                sb.append('\n');
                writer.write(StringBuilderCache.release(sb));
            } else {
                this.g -= c1277390jEk.LIZIZ;
                this.i.remove(c1277390jEk.LIZ);
                Writer writer2 = this.h;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("REMOVE;#;");
                sb2.append(c1277390jEk.LIZ);
                sb2.append('\n');
                writer2.write(StringBuilderCache.release(sb2));
            }
            this.h.flush();
            this.j++;
            if (this.g > this.f || LIZJ()) {
                this.k.submit(this.l);
            }
        } else {
            throw new IllegalStateException("manager is closed");
        }
    }

    public final void LJIIJ(String str) throws IOException {
        String[] strArrSplit = str.split(";#;");
        if (strArrSplit.length >= 2) {
            String str2 = strArrSplit[1];
            if (strArrSplit[0].equals("REMOVE") && strArrSplit.length == 2) {
                this.i.remove(str2);
            }
            C1277390jEk c1277390jEk = this.i.get(str2);
            if (c1277390jEk == null) {
                c1277390jEk = new C1277390jEk(this, str2);
                this.i.put(str2, c1277390jEk);
            }
            if (strArrSplit[0].equals("PUT") && strArrSplit.length == 3) {
                try {
                    c1277390jEk.LIZIZ = Long.parseLong(strArrSplit[2]);
                    return;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.cla.cla2.t.ut.dis23", "reajoulin1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unexpected journal line: ");
                    sb.append(str);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            if (strArrSplit[0].equals("GET") && strArrSplit.length == 2) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unexpected journal line: ");
            sb2.append(str);
            throw new IOException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unexpected journal line: ");
        sb3.append(str);
        throw new IOException(StringBuilderCache.release(sb3));
    }

    public C1277380jEj(File file, File file2, long j) {
        this.a = file;
        this.b = file2;
        this.f = j;
        this.c = new File(file, ".journal");
        this.d = new File(file, ".journal.tmp");
    }

    public static C1277380jEj LIZLLL(File file, File file2, long j) {
        if (j > 0) {
            C1277380jEj c1277380jEj = new C1277380jEj(file, file2, j);
            if (c1277380jEj.c.exists()) {
                try {
                    c1277380jEj.LJI();
                    c1277380jEj.LJ();
                    c1277380jEj.h = new BufferedWriter(new FileWriter(c1277380jEj.c, true), 8192);
                    return c1277380jEj;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.cla.cla2.t.ut.dis23", "op", "java/lang/Exception", ProfileManager.VERSION);
                    c1277380jEj.close();
                    LIZ(c1277380jEj.a);
                    LIZ(c1277380jEj.b);
                }
            }
            file.mkdirs();
            file2.mkdirs();
            C1277380jEj c1277380jEj2 = new C1277380jEj(file, file2, j);
            c1277380jEj2.LJIIL();
            return c1277380jEj2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
