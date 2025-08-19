package X;

import Y.ACallableS414S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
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

/* renamed from: X.0jg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294360jg7 implements Closeable {
    public final File a;
    public final File b;
    public final File c;
    public long g;
    public Writer h;
    public int j;
    public final LinkedHashMap<String, C1294370jg8> i = new LinkedHashMap<>(0, 0.75f, true);
    public long k = 0;
    public final ExecutorService l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    /* renamed from: m, reason: collision with root package name */
    public final ACallableS414S0100000_27 f3137m = new ACallableS414S0100000_27(this, 40);
    public final int d = 1;
    public final int f = 1;
    public final long e = Config.DEFAULT_MAX_FILE_LENGTH;

    static {
        Charset.forName("UTF-8");
    }

    public final void LIZ() {
        if (this.h != null) {
        } else {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final boolean LJIIJ() {
        int i = this.j;
        if (i >= 2000 && i >= this.i.size()) {
            return true;
        }
        return false;
    }

    public final synchronized void flush() {
        LIZ();
        LJIJJ();
        this.h.flush();
    }

    public final void LJIJJ() {
        while (this.g > this.e) {
            LJIJI(this.i.entrySet().iterator().next().getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.h == null) {
            return;
        }
        Iterator it = new ArrayList(this.i.values()).iterator();
        while (it.hasNext()) {
            C1294380jg9 c1294380jg9 = ((C1294370jg8) it.next()).LIZLLL;
            if (c1294380jg9 != null) {
                c1294380jg9.LIZ();
            }
        }
        LJIJJ();
        this.h.close();
        this.h = null;
    }

    public final void LJIILIIL() throws IOException {
        LJ(this.c);
        Iterator<C1294370jg8> it = this.i.values().iterator();
        while (it.hasNext()) {
            C1294370jg8 next = it.next();
            int i = 0;
            if (next.LIZLLL != null) {
                next.LIZLLL = null;
                while (i < this.f) {
                    LJ(next.LIZ(i));
                    LJ(next.LIZIZ(i));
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

    public final void LJIILL() throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.b), 8192);
        try {
            String strLJIILJJIL = LJIILJJIL(bufferedInputStream);
            String strLJIILJJIL2 = LJIILJJIL(bufferedInputStream);
            String strLJIILJJIL3 = LJIILJJIL(bufferedInputStream);
            String strLJIILJJIL4 = LJIILJJIL(bufferedInputStream);
            String strLJIILJJIL5 = LJIILJJIL(bufferedInputStream);
            if (!"libcore.io.DiskLruCache".equals(strLJIILJJIL) || !ProfileManager.VERSION.equals(strLJIILJJIL2) || !Integer.toString(this.d).equals(strLJIILJJIL3) || !Integer.toString(this.f).equals(strLJIILJJIL4) || !"".equals(strLJIILJJIL5)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected journal header: [");
                sb.append(strLJIILJJIL);
                sb.append(", ");
                sb.append(strLJIILJJIL2);
                sb.append(", ");
                sb.append(strLJIILJJIL4);
                sb.append(", ");
                sb.append(strLJIILJJIL5);
                sb.append("]");
                throw new IOException(StringBuilderCache.release(sb));
            }
            while (true) {
                try {
                    LJIILLIIL(LJIILJJIL(bufferedInputStream));
                } catch (EOFException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.ba.ca.dis16", "reajou", "java/io/EOFException", ProfileManager.VERSION);
                    LIZIZ(bufferedInputStream);
                    return;
                }
            }
        } catch (Throwable th) {
            LIZIZ(bufferedInputStream);
            throw th;
        }
    }

    public final synchronized void LJIJ() {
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
        for (C1294370jg8 c1294370jg8 : this.i.values()) {
            if (c1294370jg8.LIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DIRTY ");
                sb.append(c1294370jg8.LIZ);
                sb.append('\n');
                bufferedWriter.write(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1294370jg8.LIZ);
                sb2.append(c1294370jg8.LIZJ());
                sb2.append('\n');
                bufferedWriter.write(StringBuilderCache.release(sb2));
            }
        }
        bufferedWriter.close();
        this.c.renameTo(this.b);
        this.h = new BufferedWriter(new FileWriter(this.b, true), 8192);
    }

    public static void LIZIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.ba.ca.dis16", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.ba.ca.dis16", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJ(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
    }

    public C1294360jg7(File file) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
    }

    public static String LJIILJJIL(InputStream inputStream) throws IOException {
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

    public static void LJJ(String str) {
        if (!str.contains(" ") && !str.contains("\n") && !str.contains("\r")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keys must not contain spaces or newlines: \"");
        sb.append(str);
        sb.append("\"");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LIZLLL(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZLLL(file2);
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

    public static C1294360jg7 LJIIL(File file) throws IOException {
        C1294360jg7 c1294360jg7 = new C1294360jg7(file);
        if (c1294360jg7.b.exists()) {
            try {
                c1294360jg7.LJIILL();
                c1294360jg7.LJIILIIL();
                c1294360jg7.h = new BufferedWriter(new FileWriter(c1294360jg7.b, true), 8192);
                return c1294360jg7;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.ba.ca.dis16", "op", "java/io/IOException", ProfileManager.VERSION);
                c1294360jg7.close();
                LIZLLL(c1294360jg7.a);
            }
        }
        file.mkdirs();
        C1294360jg7 c1294360jg72 = new C1294360jg7(file);
        c1294360jg72.LJIJ();
        return c1294360jg72;
    }

    public final C1294380jg9 LJFF(String str) {
        synchronized (this) {
            LIZ();
            LJJ(str);
            C1294370jg8 c1294370jg8 = this.i.get(str);
            if (c1294370jg8 == null) {
                c1294370jg8 = new C1294370jg8(this, str);
                this.i.put(str, c1294370jg8);
            } else if (c1294370jg8.LIZLLL != null) {
                return null;
            }
            C1294380jg9 c1294380jg9 = new C1294380jg9(this, c1294370jg8);
            c1294370jg8.LIZLLL = c1294380jg9;
            Writer writer = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DIRTY ");
            sb.append(str);
            sb.append('\n');
            writer.write(StringBuilderCache.release(sb));
            this.h.flush();
            return c1294380jg9;
        }
    }

    public final synchronized C1294400jgB LJI(String str) {
        LIZ();
        LJJ(str);
        C1294370jg8 c1294370jg8 = this.i.get(str);
        if (c1294370jg8 == null) {
            return null;
        }
        if (!c1294370jg8.LIZJ) {
            return null;
        }
        int i = this.f;
        InputStream[] inputStreamArr = new InputStream[i];
        for (int i2 = 0; i2 < this.f; i2++) {
            try {
                inputStreamArr[i2] = new FileInputStream(c1294370jg8.LIZ(i2));
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.ba.ca.dis16", "g", "java/io/FileNotFoundException", ProfileManager.VERSION);
                for (int i3 = 0; i3 < i; i3++) {
                    LIZIZ(inputStreamArr[i3]);
                }
                return null;
            }
        }
        this.j++;
        Writer writer = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("READ ");
        sb.append(str);
        sb.append('\n');
        writer.append((CharSequence) StringBuilderCache.release(sb));
        if (LJIIJ()) {
            this.l.submit(this.f3137m);
        }
        return new C1294400jgB(inputStreamArr);
    }

    public final synchronized void LJIJI(String str) {
        LIZ();
        LJJ(str);
        C1294370jg8 c1294370jg8 = this.i.get(str);
        if (c1294370jg8 != null && c1294370jg8.LIZLLL == null) {
            for (int i = 0; i < this.f; i++) {
                File fileLIZ = c1294370jg8.LIZ(i);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ)) {
                    long j = this.g;
                    long[] jArr = c1294370jg8.LIZIZ;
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
            if (LJIIJ()) {
                this.l.submit(this.f3137m);
            }
        }
    }

    public final void LJIILLIIL(String str) throws IOException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length >= 2) {
            String str2 = strArrSplit[1];
            if (strArrSplit[0].equals("REMOVE") && strArrSplit.length == 2) {
                this.i.remove(str2);
                return;
            }
            C1294370jg8 c1294370jg8 = this.i.get(str2);
            if (c1294370jg8 == null) {
                c1294370jg8 = new C1294370jg8(this, str2);
                this.i.put(str2, c1294370jg8);
            }
            if (strArrSplit[0].equals("CLEAN") && strArrSplit.length == this.f + 2) {
                c1294370jg8.LIZJ = true;
                c1294370jg8.LIZLLL = null;
                int length = strArrSplit.length;
                int length2 = strArrSplit.length;
                if (2 <= length) {
                    if (2 <= length2) {
                        int i = length - 2;
                        int iMin = Math.min(i, length2 - 2);
                        Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
                        System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
                        String[] strArr = (String[]) objArr;
                        if (strArr.length != c1294370jg8.LJ.f) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unexpected journal line: ");
                            sb.append(Arrays.toString(strArr));
                            throw new IOException(StringBuilderCache.release(sb));
                        }
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            try {
                                c1294370jg8.LIZIZ[i2] = Long.parseLong(strArr[i2]);
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.ba.ca.dis34", "selen2", "java/lang/NumberFormatException", ProfileManager.VERSION);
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
                c1294370jg8.LIZLLL = new C1294380jg9(this, c1294370jg8);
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

    public final synchronized void LIZJ(C1294380jg9 c1294380jg9, boolean z) {
        C1294370jg8 c1294370jg8 = c1294380jg9.LIZ;
        if (c1294370jg8.LIZLLL == c1294380jg9) {
            if (z && !c1294370jg8.LIZJ) {
                for (int i = 0; i < this.f; i++) {
                    if (!c1294370jg8.LIZIZ(i).exists()) {
                        c1294380jg9.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("edit didn't create file ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.f; i2++) {
                File fileLIZIZ = c1294370jg8.LIZIZ(i2);
                if (z) {
                    if (fileLIZIZ.exists()) {
                        File fileLIZ = c1294370jg8.LIZ(i2);
                        fileLIZIZ.renameTo(fileLIZ);
                        long j = c1294370jg8.LIZIZ[i2];
                        long length = fileLIZ.length();
                        c1294370jg8.LIZIZ[i2] = length;
                        this.g = (this.g - j) + length;
                    }
                } else {
                    LJ(fileLIZIZ);
                }
            }
            this.j++;
            c1294370jg8.LIZLLL = null;
            if (c1294370jg8.LIZJ | z) {
                c1294370jg8.LIZJ = true;
                Writer writer = this.h;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1294370jg8.LIZ);
                sb2.append(c1294370jg8.LIZJ());
                sb2.append('\n');
                writer.write(StringBuilderCache.release(sb2));
                if (z) {
                    this.k++;
                    c1294370jg8.getClass();
                }
            } else {
                this.i.remove(c1294370jg8.LIZ);
                Writer writer2 = this.h;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("REMOVE ");
                sb3.append(c1294370jg8.LIZ);
                sb3.append('\n');
                writer2.write(StringBuilderCache.release(sb3));
            }
            if (this.g > this.e || LJIIJ()) {
                this.l.submit(this.f3137m);
            }
        } else {
            throw new IllegalStateException();
        }
    }
}
