package X;

import Y.ACallableS414S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0jgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294590jgU implements Closeable {
    public final File a;
    public final File b;
    public final File c;
    public long g;
    public Writer h;
    public int j;
    public final LinkedHashMap<String, C1294600jgV> i = new LinkedHashMap<>(0, 0.75f, true);
    public long k = 0;
    public final ExecutorService l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    /* renamed from: m, reason: collision with root package name */
    public final ACallableS414S0100000_27 f3139m = new ACallableS414S0100000_27(this, 35);
    public final int d = 2;
    public final int f = 1;
    public final long e = 31457280;

    static {
        Charset.forName("UTF-8");
    }

    public final void LIZ() {
        if (this.h != null) {
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final boolean LJI() {
        int i = this.j;
        if (i >= 2000 && i >= this.i.size()) {
            return true;
        }
        return false;
    }

    public final void LJIJ() {
        while (this.g > this.e) {
            LJIILLIIL(this.i.entrySet().iterator().next().getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.h == null) {
            return;
        }
        Iterator it = new ArrayList(this.i.values()).iterator();
        while (it.hasNext()) {
            C1294610jgW c1294610jgW = ((C1294600jgV) it.next()).LIZLLL;
            if (c1294610jgW != null) {
                c1294610jgW.LIZJ.LIZIZ(c1294610jgW, false);
            }
        }
        LJIJ();
        this.h.close();
        this.h = null;
    }

    public final void LJIIJ() {
        LIZLLL(this.c);
        Iterator<C1294600jgV> it = this.i.values().iterator();
        while (it.hasNext()) {
            C1294600jgV next = it.next();
            int i = 0;
            if (next.LIZLLL != null) {
                next.LIZLLL = null;
                while (i < this.f) {
                    LIZLLL(next.LIZ(i));
                    LIZLLL(next.LIZIZ(i));
                    i++;
                }
                it.remove();
            } else {
                while (i < this.f) {
                    this.g += next.LIZIZ[i];
                    i++;
                }
            }
        }
    }

    public final void LJIILIIL() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.b), 8192);
        try {
            String strLJIIL = LJIIL(bufferedInputStream);
            String strLJIIL2 = LJIIL(bufferedInputStream);
            String strLJIIL3 = LJIIL(bufferedInputStream);
            String strLJIIL4 = LJIIL(bufferedInputStream);
            String strLJIIL5 = LJIIL(bufferedInputStream);
            if (!"libcore.io.DiskLruCache".equals(strLJIIL) || !ProfileManager.VERSION.equals(strLJIIL2) || !Integer.toString(this.d).equals(strLJIIL3) || !Integer.toString(this.f).equals(strLJIIL4) || !"".equals(strLJIIL5)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(strLJIIL);
                sb.append(", ");
                sb.append(strLJIIL2);
                sb.append(", ");
                sb.append(strLJIIL4);
                sb.append(", ");
                sb.append(strLJIIL5);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
            while (true) {
                try {
                    LJIILJJIL(LJIIL(bufferedInputStream));
                } catch (EOFException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xra.fra2.ca.fra6", "reajou", "java/io/EOFException", ProfileManager.VERSION);
                    try {
                        bufferedInputStream.close();
                        return;
                    } catch (RuntimeException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xra.fra2.ca.fra6", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                        throw e2;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xra.fra2.ca.fra6", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
                throw th;
            } catch (RuntimeException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.xra.fra2.ca.fra6", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e4;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.xra.fra2.ca.fra6", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    public final synchronized void LJIILL() {
        Writer writer = this.h;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.c), 8192);
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write(ProfileManager.VERSION);
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.d));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (C1294600jgV c1294600jgV : this.i.values()) {
            if (c1294600jgV.LIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DIRTY ");
                sb.append(c1294600jgV.LIZ);
                sb.append('\n');
                bufferedWriter.write(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1294600jgV.LIZ);
                sb2.append(c1294600jgV.LIZJ());
                sb2.append('\n');
                bufferedWriter.write(StringBuilderCache.release(sb2));
            }
        }
        bufferedWriter.close();
        this.c.renameTo(this.b);
        this.h = new BufferedWriter(new FileWriter(this.b, true), 8192);
    }

    public static void LIZLLL(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
    }

    public C1294590jgU(File file) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
    }

    public static String LJIIL(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder(80);
        while (true) {
            int i = inputStream.read();
            if (i != -1) {
                if (i == 10) {
                    int length = sb.length();
                    if (length > 0) {
                        int i2 = length - 1;
                        if (sb.charAt(i2) == '\r') {
                            sb.setLength(i2);
                        }
                    }
                    return sb.toString();
                }
                sb.append((char) i);
            } else {
                throw new EOFException();
            }
        }
    }

    public static void LJIJI(String str) {
        if (!str.contains(" ") && !str.contains("\n") && !str.contains("\r")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keys must not contain spaces or newlines: \"");
        sb.append(str);
        sb.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public final synchronized String LJFF(String str) {
        System.nanoTime();
        LIZ();
        LJIJI(str);
        C1294600jgV c1294600jgV = this.i.get(str);
        if (c1294600jgV == null) {
            return null;
        }
        if (!c1294600jgV.LIZJ) {
            return null;
        }
        if (this.f <= 0) {
            return null;
        }
        return c1294600jgV.LIZ(0).getAbsolutePath();
    }

    public static void LIZJ(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZJ(file2);
                }
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to delete file: ");
                    sb.append(file2);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not a directory: ");
        sb2.append(file);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public final C1294610jgW LJ(String str) {
        synchronized (this) {
            LIZ();
            LJIJI(str);
            C1294600jgV c1294600jgV = this.i.get(str);
            if (c1294600jgV == null) {
                c1294600jgV = new C1294600jgV(this, str);
                this.i.put(str, c1294600jgV);
            } else if (c1294600jgV.LIZLLL != null) {
                return null;
            }
            C1294610jgW c1294610jgW = new C1294610jgW(this, c1294600jgV);
            c1294600jgV.LIZLLL = c1294610jgW;
            Writer writer = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DIRTY ");
            sb.append(str);
            sb.append('\n');
            writer.write(StringBuilderCache.release(sb));
            this.h.flush();
            return c1294610jgW;
        }
    }

    public final synchronized void LJIILLIIL(String str) {
        LIZ();
        LJIJI(str);
        C1294600jgV c1294600jgV = this.i.get(str);
        if (c1294600jgV != null && c1294600jgV.LIZLLL == null) {
            for (int i = 0; i < this.f; i++) {
                File fileLIZ = c1294600jgV.LIZ(i);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ)) {
                    long j = this.g;
                    long[] jArr = c1294600jgV.LIZIZ;
                    this.g = j - jArr[i];
                    jArr[i] = 0;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed to delete ");
                    sb.append(fileLIZ);
                    throw new IOException(StringBuilderCache.release(sb));
                }
            }
            this.j++;
            Writer writer = this.h;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("REMOVE ");
            sb2.append(str);
            sb2.append('\n');
            writer.append((CharSequence) StringBuilderCache.release(sb2));
            this.i.remove(str);
            if (LJI()) {
                this.l.submit(this.f3139m);
            }
        }
    }

    public final void LJIILJJIL(String str) throws IOException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length >= 2) {
            String str2 = strArrSplit[1];
            if (strArrSplit[0].equals("REMOVE") && strArrSplit.length == 2) {
                this.i.remove(str2);
                return;
            }
            C1294600jgV c1294600jgV = this.i.get(str2);
            if (c1294600jgV == null) {
                c1294600jgV = new C1294600jgV(this, str2);
                this.i.put(str2, c1294600jgV);
            }
            if (strArrSplit[0].equals("CLEAN") && strArrSplit.length == this.f + 2) {
                c1294600jgV.LIZJ = true;
                c1294600jgV.LIZLLL = null;
                int length = strArrSplit.length;
                int length2 = strArrSplit.length;
                if (2 <= length) {
                    if (2 <= length2) {
                        int i = length - 2;
                        int iMin = Math.min(i, length2 - 2);
                        Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
                        System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
                        String[] strArr = (String[]) objArr;
                        if (strArr.length != c1294600jgV.LJ.f) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unexpected journal line: ");
                            sb.append(Arrays.toString(strArr));
                            throw new IOException(StringBuilderCache.release(sb));
                        }
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            try {
                                c1294600jgV.LIZIZ[i2] = Long.parseLong(strArr[i2]);
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xra.fra2.ca.fra23", "selen2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("unexpected journal line: ");
                                sb2.append(Arrays.toString(strArr));
                                throw new IOException(StringBuilderCache.release(sb2));
                            }
                        }
                        return;
                    }
                    throw new ArrayIndexOutOfBoundsException();
                }
                throw new IllegalArgumentException();
            }
            if (strArrSplit[0].equals("DIRTY") && strArrSplit.length == 2) {
                c1294600jgV.LIZLLL = new C1294610jgW(this, c1294600jgV);
                return;
            } else {
                if (strArrSplit[0].equals("READ") && strArrSplit.length == 2) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("unexpected journal line: ");
                sb3.append(str);
                throw new IOException(StringBuilderCache.release(sb3));
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("unexpected journal line: ");
        sb4.append(str);
        throw new IOException(StringBuilderCache.release(sb4));
    }

    public final synchronized void LIZIZ(C1294610jgW c1294610jgW, boolean z) {
        C1294600jgV c1294600jgV = c1294610jgW.LIZ;
        if (c1294600jgV.LIZLLL == c1294610jgW) {
            if (z && !c1294600jgV.LIZJ) {
                for (int i = 0; i < this.f; i++) {
                    if (!c1294600jgV.LIZIZ(i).exists()) {
                        c1294610jgW.LIZJ.LIZIZ(c1294610jgW, false);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("edit didn't create file ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.f; i2++) {
                File fileLIZIZ = c1294600jgV.LIZIZ(i2);
                if (z) {
                    if (fileLIZIZ.exists()) {
                        File fileLIZ = c1294600jgV.LIZ(i2);
                        fileLIZIZ.renameTo(fileLIZ);
                        long j = c1294600jgV.LIZIZ[i2];
                        long length = fileLIZ.length();
                        c1294600jgV.LIZIZ[i2] = length;
                        this.g = (this.g - j) + length;
                    }
                } else {
                    LIZLLL(fileLIZIZ);
                }
            }
            this.j++;
            c1294600jgV.LIZLLL = null;
            if (c1294600jgV.LIZJ | z) {
                c1294600jgV.LIZJ = true;
                Writer writer = this.h;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1294600jgV.LIZ);
                sb2.append(c1294600jgV.LIZJ());
                sb2.append('\n');
                writer.write(StringBuilderCache.release(sb2));
                if (z) {
                    this.k++;
                }
            } else {
                this.i.remove(c1294600jgV.LIZ);
                Writer writer2 = this.h;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("REMOVE ");
                sb3.append(c1294600jgV.LIZ);
                sb3.append('\n');
                writer2.write(StringBuilderCache.release(sb3));
            }
            if (this.g > this.e || LJI()) {
                this.l.submit(this.f3139m);
            }
        } else {
            throw new IllegalStateException();
        }
    }
}
