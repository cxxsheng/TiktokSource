package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: X.0Hxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462190Hxe {
    public static final C462200Hxf LIZ = new FileFilter() { // from class: X.0Hxf
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };

    public static int LJ() throws Throwable {
        int length = -1;
        try {
            int iLIZLLL = LIZLLL("/sys/devices/system/cpu/possible");
            if (iLIZLLL == -1) {
                iLIZLLL = LIZLLL("/sys/devices/system/cpu/present");
            }
            if (iLIZLLL == -1) {
                length = new File("/sys/devices/system/cpu/").listFiles(LIZ).length;
                return length;
            }
            return iLIZLLL;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pe.dev30", "getNumberOfCPUCores", "java/lang/NullPointerException", ProfileManager.VERSION);
            return length;
        } catch (SecurityException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pe.dev30", "getNumberOfCPUCores", "java/lang/SecurityException", ProfileManager.VERSION);
            return length;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
    
        r0 = LIZIZ(r4, r2) * 1000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b6, code lost:
    
        if (r0 <= r10) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b8, code lost:
    
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00ad, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c A[Catch: NumberFormatException -> 0x00ba, IOException -> 0x00bf, all -> 0x00c7, TryCatch #3 {IOException -> 0x00bf, blocks: (B:27:0x0087, B:29:0x008d, B:36:0x009c, B:43:0x00b0, B:41:0x00aa, B:42:0x00ad, B:33:0x0097), top: B:61:0x0087, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ() throws java.io.IOException {
        /*
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r7 = "1"
            java.lang.String r6 = "getCPUMaxFreqKHz"
            java.lang.String r5 = "c.s.a.u.aw.pe.dev30"
            r14 = 0
            r4 = -1
            r3 = 0
            r10 = -1
        Lc:
            int r0 = LJ()     // Catch: java.io.IOException -> Lcc
            java.lang.String r13 = "java/lang/NumberFormatException"
            if (r3 >= r0) goto L75
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.io.IOException -> Lcc
            java.lang.String r0 = "/sys/devices/system/cpu/cpu"
            r1.append(r0)     // Catch: java.io.IOException -> Lcc
            r1.append(r3)     // Catch: java.io.IOException -> Lcc
            java.lang.String r0 = "/cpufreq/cpuinfo_max_freq"
            r1.append(r0)     // Catch: java.io.IOException -> Lcc
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.io.IOException -> Lcc
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> Lcc
            r1.<init>(r0)     // Catch: java.io.IOException -> Lcc
            boolean r0 = r1.exists()     // Catch: java.io.IOException -> Lcc
            if (r0 == 0) goto L6d
            r11 = 128(0x80, float:1.794E-43)
            byte[] r9 = new byte[r11]     // Catch: java.io.IOException -> Lcc
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.io.IOException -> Lcc
            r2.<init>(r1)     // Catch: java.io.IOException -> Lcc
            r2.read(r9)     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            r1 = 0
        L41:
            r0 = r9[r1]     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            boolean r0 = java.lang.Character.isDigit(r0)     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            if (r0 == 0) goto L4e
            if (r1 >= r11) goto L4e
            int r1 = r1 + 1
            goto L41
        L4e:
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            r0.<init>(r9, r14, r1)     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            int r0 = r1.intValue()     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            if (r0 <= r10) goto L6a
            int r10 = r1.intValue()     // Catch: java.lang.NumberFormatException -> L66 java.lang.Throwable -> L70
            goto L6a
        L66:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r13, r7)     // Catch: java.lang.Throwable -> L70
        L6a:
            r2.close()     // Catch: java.io.IOException -> Lcc
        L6d:
            int r3 = r3 + 1
            goto Lc
        L70:
            r0 = move-exception
            r2.close()     // Catch: java.io.IOException -> Lcc
            throw r0     // Catch: java.io.IOException -> Lcc
        L75:
            if (r10 != r4) goto Ld1
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.io.IOException -> Lcc
            java.lang.String r0 = "/proc/cpuinfo"
            r9.<init>(r0)     // Catch: java.io.IOException -> Lcc
            java.lang.String r12 = "cpu MHz"
            java.lang.String r11 = "pafifova"
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r0]     // Catch: java.lang.Throwable -> Lc7
            int r3 = r9.read(r4)     // Catch: java.lang.NumberFormatException -> Lba java.io.IOException -> Lbf java.lang.Throwable -> Lc7
        L8b:
            if (r14 >= r3) goto Lc3
            r1 = r4[r14]     // Catch: java.lang.NumberFormatException -> Lba java.io.IOException -> Lbf java.lang.Throwable -> Lc7
            r0 = 10
            if (r1 == r0) goto L97
            if (r14 != 0) goto Lad
            if (r1 != r0) goto L99
        L97:
            int r14 = r14 + 1
        L99:
            r2 = r14
        L9a:
            if (r2 >= r3) goto Lad
            int r1 = r2 - r14
            r15 = r4[r2]     // Catch: java.lang.NumberFormatException -> Lba java.io.IOException -> Lbf java.lang.Throwable -> Lc7
            char r0 = r12.charAt(r1)     // Catch: java.lang.NumberFormatException -> Lba java.io.IOException -> Lbf java.lang.Throwable -> Lc7
            if (r15 != r0) goto Lad
            r0 = 6
            if (r1 != r0) goto Laa
            goto Lb0
        Laa:
            int r2 = r2 + 1
            goto L9a
        Lad:
            int r14 = r14 + 1
            goto L8b
        Lb0:
            int r0 = LIZIZ(r4, r2)     // Catch: java.lang.NumberFormatException -> Lba java.io.IOException -> Lbf java.lang.Throwable -> Lc7
            int r0 = r0 * 1000
            if (r0 <= r10) goto Lc3
            r10 = r0
            goto Lc3
        Lba:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r11, r13, r7)     // Catch: java.lang.Throwable -> Lc7
            goto Lc3
        Lbf:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r11, r8, r7)     // Catch: java.lang.Throwable -> Lc7
        Lc3:
            r9.close()     // Catch: java.io.IOException -> Lcc
            return r10
        Lc7:
            r0 = move-exception
            r9.close()     // Catch: java.io.IOException -> Lcc
            throw r0     // Catch: java.io.IOException -> Lcc
        Lcc:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r7)
            r10 = -1
        Ld1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C462190Hxe.LIZJ():int");
    }

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pe.dev30", "clo", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static int LIZLLL(String str) throws Throwable {
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        int i = -1;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (IOException e) {
            e = e;
            fileInputStream = null;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null && line.matches("0-[\\d]+$")) {
                        i = Integer.parseInt(line.substring(2)) + 1;
                    }
                } catch (IOException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pe.dev30", "getCoresFromFileInfo", "java/io/IOException", ProfileManager.VERSION);
                    LIZ(fileInputStream);
                    LIZ(bufferedReader);
                    return i;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                LIZ(fileInputStream2);
                LIZ(bufferedReader);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            fileInputStream2 = fileInputStream;
            LIZ(fileInputStream2);
            LIZ(bufferedReader);
            throw th;
        }
        LIZ(fileInputStream);
        LIZ(bufferedReader);
        return i;
    }

    public static int LIZIZ(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }
}
