package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0J9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491680J9v {
    public static final /* synthetic */ int LIZ = 0;

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("attachment;\\s*filename\\s*=\\s*(\"?)([^\"]*)\\1\\s*", 2);
    }

    public static void LIZIZ(String str) {
        if (TextUtils.isEmpty(str) || LJII(str)) {
            return;
        }
        new File(str).mkdirs();
    }

    public static void LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static boolean LJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        return true;
    }

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.ut.FileUtil", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("closeQuietly failed ");
            sb.append(e.toString());
            BdpLogger.e("FileUtil", StringBuilderCache.release(sb));
        }
    }

    public static void LIZJ(File file) throws IOException {
        if (file.exists()) {
            return;
        }
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (!parentFile.canWrite()) {
            parentFile.setWritable(true);
        }
        if (!parentFile.canRead()) {
            parentFile.setReadable(true);
        }
        file.createNewFile();
    }

    public static boolean LIZLLL(File file) {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    LIZLLL(fileArrListFiles[i]);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        LJ(file.getAbsolutePath());
        return false;
    }

    public static long LJFF(File file) {
        File[] fileArrListFiles;
        long length;
        long j = 0;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return 0L;
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].isDirectory()) {
                length = LJFF(fileArrListFiles[i]);
            } else {
                length = fileArrListFiles[i].length();
            }
            j += length;
        }
        return j;
    }

    public static boolean LJII(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith(File.separator)) {
            return false;
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x009d: MOVE (r13 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:17170589), block:B:43:0x009d */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(java.lang.String r14) throws java.lang.Throwable {
        /*
            java.lang.String r12 = "UTF-8"
            java.lang.String r9 = "java/io/IOException"
            java.lang.String r6 = "FileUtil"
            java.lang.String r8 = "1"
            java.lang.String r7 = "reafi"
            java.lang.String r5 = "c.mi.me.min1.ubasicbase.uc.ut.FileUtil"
            r13 = 0
            if (r14 == 0) goto Lb0
            java.io.File r0 = new java.io.File
            r0.<init>(r14)
            boolean r0 = r0.exists()
            if (r0 == 0) goto Lb0
            r4 = 1
            r3 = 0
            java.io.FileInputStream r10 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c java.io.FileNotFoundException -> L7b
            r10.<init>(r14)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5c java.io.FileNotFoundException -> L7b
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            java.io.ByteArrayOutputStream r11 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            r11.<init>()     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
        L2a:
            int r1 = r10.read(r2)     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            r0 = -1
            if (r1 != r0) goto L41
            r10.close()     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            r11.close()     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            java.lang.String r2 = new java.lang.String     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            byte[] r0 = r11.toByteArray()     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            r2.<init>(r0, r12)     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            goto L45
        L41:
            r11.write(r2, r3, r1)     // Catch: java.io.IOException -> L56 java.io.FileNotFoundException -> L58 java.lang.Throwable -> L9c
            goto L2a
        L45:
            r10.close()     // Catch: java.io.IOException -> L49
            goto L55
        L49:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r9, r8)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r3] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r6, r0)
            return r2
        L55:
            return r2
        L56:
            r1 = move-exception
            goto L5e
        L58:
            r1 = move-exception
            goto L7d
        L5a:
            r2 = move-exception
            goto L9e
        L5c:
            r1 = move-exception
            r10 = r13
        L5e:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r9, r8)     // Catch: java.lang.Throwable -> L9c
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L9c
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r6, r0)     // Catch: java.lang.Throwable -> L9c
            if (r10 == 0) goto Lb0
            r10.close()     // Catch: java.io.IOException -> L6e
            goto L7a
        L6e:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r9, r8)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r3] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r6, r0)
            return r13
        L7a:
            return r13
        L7b:
            r1 = move-exception
            r10 = r13
        L7d:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r0, r8)     // Catch: java.lang.Throwable -> L9c
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L9c
            r0[r3] = r1     // Catch: java.lang.Throwable -> L9c
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r6, r0)     // Catch: java.lang.Throwable -> L9c
            if (r10 == 0) goto Lb0
            r10.close()     // Catch: java.io.IOException -> L8f
            goto L9b
        L8f:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r9, r8)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r3] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r6, r0)
            return r13
        L9b:
            return r13
        L9c:
            r2 = move-exception
            r13 = r10
        L9e:
            if (r13 == 0) goto Laf
            r13.close()     // Catch: java.io.IOException -> La4
            throw r2
        La4:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r7, r9, r8)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r0[r3] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.w(r6, r0)
        Laf:
            throw r2
        Lb0:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C491680J9v.LJIIIIZZ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static boolean LJIIIZ(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        r3 = 0;
        if (str2 == null) {
            return false;
        }
        byte[] bytes = str2.getBytes();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str, false);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            e = e;
        } catch (IOException e2) {
            e = e2;
        }
        try {
            fileOutputStream.write(bytes);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.mi.me.min1.ubasicbase.uc.ut.FileUtil", "wrfi", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.w("FileUtil", e3);
            }
            r3 = 1;
        } catch (FileNotFoundException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.ut.FileUtil", "wrfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
            BdpLogger.w("FileUtil", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                    return false;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.mi.me.min1.ubasicbase.uc.ut.FileUtil", "wrfi", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.w("FileUtil", e5);
                    return false;
                }
            }
            return r3;
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.ut.FileUtil", "wrfi", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.w("FileUtil", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                    return false;
                } catch (IOException e7) {
                    CatcherTrace.reportThrowable(e7, "c.mi.me.min1.ubasicbase.uc.ut.FileUtil", "wrfi", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.w("FileUtil", e7);
                    return false;
                }
            }
            return r3;
        } catch (Throwable th2) {
            th = th2;
            try {
                fileOutputStream.close();
                throw th;
            } catch (IOException e8) {
                CatcherTrace.reportThrowable(e8, "c.mi.me.min1.ubasicbase.uc.ut.FileUtil", "wrfi", "java/io/IOException", ProfileManager.VERSION);
                Object[] objArr = new Object[1];
                objArr[r3] = e8;
                BdpLogger.w("FileUtil", objArr);
                throw th;
            }
        }
        return r3;
    }
}
