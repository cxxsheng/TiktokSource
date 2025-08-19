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

/* renamed from: X.0jg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294300jg1 implements Closeable {
    public static final Charset n = Charset.forName("UTF-8");
    public final File a;
    public final File b;
    public final File c;
    public final int d;
    public final long e;
    public long g;
    public Writer h;
    public int j;
    public final LinkedHashMap<String, C1294290jg0> i = new LinkedHashMap<>(0, 0.75f, true);
    public long k = 0;
    public final ExecutorService l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    /* renamed from: m, reason: collision with root package name */
    public final ACallableS414S0100000_27 f3135m = new ACallableS414S0100000_27(this, 32);
    public final int f = 1;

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
            C1294280jfz c1294280jfz = ((C1294290jg0) it.next()).LIZLLL;
            if (c1294280jfz != null) {
                c1294280jfz.LIZ();
            }
        }
        LJIJJ();
        this.h.close();
        this.h = null;
    }

    public final void LJIILIIL() throws IOException {
        LJ(this.c);
        Iterator<C1294290jg0> it = this.i.values().iterator();
        while (it.hasNext()) {
            C1294290jg0 next = it.next();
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

    public final void LJIILL() {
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis16", "reajou", "java/io/EOFException", ProfileManager.VERSION);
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
        for (C1294290jg0 c1294290jg0 : this.i.values()) {
            if (c1294290jg0.LIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DIRTY ");
                sb.append(c1294290jg0.LIZ);
                sb.append('\n');
                bufferedWriter.write(StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1294290jg0.LIZ);
                sb2.append(c1294290jg0.LIZJ());
                sb2.append('\n');
                bufferedWriter.write(StringBuilderCache.release(sb2));
            }
        }
        bufferedWriter.close();
        this.c.renameTo(this.b);
        this.h = new BufferedWriter(new FileWriter(this.b, true), 8192);
    }

    public static void LIZIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis16", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.dis16", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJ(File file) throws IOException {
        if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            throw new IOException();
        }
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

    public final C1294280jfz LJFF(String str) {
        synchronized (this) {
            LIZ();
            LJJ(str);
            C1294290jg0 c1294290jg0 = this.i.get(str);
            if (c1294290jg0 == null) {
                c1294290jg0 = new C1294290jg0(this, str);
                this.i.put(str, c1294290jg0);
            } else if (c1294290jg0.LIZLLL != null) {
                return null;
            }
            C1294280jfz c1294280jfz = new C1294280jfz(this, c1294290jg0);
            c1294290jg0.LIZLLL = c1294280jfz;
            Writer writer = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DIRTY ");
            sb.append(str);
            sb.append('\n');
            writer.write(StringBuilderCache.release(sb));
            this.h.flush();
            return c1294280jfz;
        }
    }

    public final synchronized C1294230jfu LJI(String str) {
        LIZ();
        LJJ(str);
        C1294290jg0 c1294290jg0 = this.i.get(str);
        if (c1294290jg0 == null) {
            return null;
        }
        if (!c1294290jg0.LIZJ) {
            return null;
        }
        int i = this.f;
        InputStream[] inputStreamArr = new InputStream[i];
        for (int i2 = 0; i2 < this.f; i2++) {
            try {
                inputStreamArr[i2] = new FileInputStream(c1294290jg0.LIZ(i2));
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis16", "g", "java/io/FileNotFoundException", ProfileManager.VERSION);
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
            this.l.submit(this.f3135m);
        }
        return new C1294230jfu(inputStreamArr);
    }

    public final synchronized void LJIJI(String str) {
        LIZ();
        LJJ(str);
        C1294290jg0 c1294290jg0 = this.i.get(str);
        if (c1294290jg0 != null && c1294290jg0.LIZLLL == null) {
            for (int i = 0; i < this.f; i++) {
                File fileLIZ = c1294290jg0.LIZ(i);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ)) {
                    long j = this.g;
                    long[] jArr = c1294290jg0.LIZIZ;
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
                this.l.submit(this.f3135m);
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
            C1294290jg0 c1294290jg0 = this.i.get(str2);
            if (c1294290jg0 == null) {
                c1294290jg0 = new C1294290jg0(this, str2);
                this.i.put(str2, c1294290jg0);
            }
            if (strArrSplit[0].equals("CLEAN") && strArrSplit.length == this.f + 2) {
                c1294290jg0.LIZJ = true;
                c1294290jg0.LIZLLL = null;
                int length = strArrSplit.length;
                int length2 = strArrSplit.length;
                if (2 <= length) {
                    if (2 <= length2) {
                        int i = length - 2;
                        int iMin = Math.min(i, length2 - 2);
                        Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
                        System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
                        String[] strArr = (String[]) objArr;
                        if (strArr.length != c1294290jg0.LJ.f) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unexpected journal line: ");
                            sb.append(Arrays.toString(strArr));
                            throw new IOException(StringBuilderCache.release(sb));
                        }
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            try {
                                c1294290jg0.LIZIZ[i2] = Long.parseLong(strArr[i2]);
                            } catch (NumberFormatException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis34", "selen2", "java/lang/NumberFormatException", ProfileManager.VERSION);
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
                c1294290jg0.LIZLLL = new C1294280jfz(this, c1294290jg0);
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

    public final synchronized void LIZJ(C1294280jfz c1294280jfz, boolean z) {
        C1294290jg0 c1294290jg0 = c1294280jfz.LIZ;
        if (c1294290jg0.LIZLLL == c1294280jfz) {
            if (z && !c1294290jg0.LIZJ) {
                for (int i = 0; i < this.f; i++) {
                    if (!c1294290jg0.LIZIZ(i).exists()) {
                        c1294280jfz.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("edit didn't create file ");
                        sb.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            for (int i2 = 0; i2 < this.f; i2++) {
                File fileLIZIZ = c1294290jg0.LIZIZ(i2);
                if (z) {
                    if (fileLIZIZ.exists()) {
                        File fileLIZ = c1294290jg0.LIZ(i2);
                        fileLIZIZ.renameTo(fileLIZ);
                        long j = c1294290jg0.LIZIZ[i2];
                        long length = fileLIZ.length();
                        c1294290jg0.LIZIZ[i2] = length;
                        this.g = (this.g - j) + length;
                    }
                } else {
                    LJ(fileLIZIZ);
                }
            }
            this.j++;
            c1294290jg0.LIZLLL = null;
            if (c1294290jg0.LIZJ | z) {
                c1294290jg0.LIZJ = true;
                Writer writer = this.h;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CLEAN ");
                sb2.append(c1294290jg0.LIZ);
                sb2.append(c1294290jg0.LIZJ());
                sb2.append('\n');
                writer.write(StringBuilderCache.release(sb2));
                if (z) {
                    this.k++;
                    c1294290jg0.getClass();
                }
            } else {
                this.i.remove(c1294290jg0.LIZ);
                Writer writer2 = this.h;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("REMOVE ");
                sb3.append(c1294290jg0.LIZ);
                sb3.append('\n');
                writer2.write(StringBuilderCache.release(sb3));
            }
            if (this.g > this.e || LJIIJ()) {
                this.l.submit(this.f3135m);
            }
        } else {
            throw new IllegalStateException();
        }
    }

    public C1294300jg1(File file, int i, long j) {
        this.a = file;
        this.d = i;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.e = j;
    }

    public static C1294300jg1 LJIIL(File file, int i, long j) throws IOException {
        if (j > 0) {
            C1294300jg1 c1294300jg1 = new C1294300jg1(file, i, j);
            if (c1294300jg1.b.exists()) {
                try {
                    c1294300jg1.LJIILL();
                    c1294300jg1.LJIILIIL();
                    c1294300jg1.h = new BufferedWriter(new FileWriter(c1294300jg1.b, true), 8192);
                    return c1294300jg1;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis16", "op", "java/io/IOException", ProfileManager.VERSION);
                    c1294300jg1.close();
                    LIZLLL(c1294300jg1.a);
                }
            }
            file.mkdirs();
            C1294300jg1 c1294300jg12 = new C1294300jg1(file, i, j);
            c1294300jg12.LJIJ();
            return c1294300jg12;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
