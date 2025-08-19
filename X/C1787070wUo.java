package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: X.0wUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787070wUo {
    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.FileUtils", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static long LIZLLL(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return file.length() / 1024;
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.io.File r7) {
        /*
            boolean r0 = r7.exists()
            r6 = 1
            if (r0 == 0) goto L3b
            java.io.File[] r5 = r7.listFiles()
            if (r5 == 0) goto L33
            int r4 = r5.length
            r3 = 1
            r2 = 0
        L10:
            if (r2 >= r4) goto L31
            r1 = r5[r2]
            boolean r0 = r1.isDirectory()
            if (r0 == 0) goto L26
            if (r3 == 0) goto L2f
            boolean r0 = LIZJ(r1)
            if (r0 == 0) goto L2f
        L22:
            r3 = 1
        L23:
            int r2 = r2 + 1
            goto L10
        L26:
            if (r3 == 0) goto L2f
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r1)
            if (r0 == 0) goto L2f
            goto L22
        L2f:
            r3 = 0
            goto L23
        L31:
            if (r3 == 0) goto L3a
        L33:
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7)
            if (r0 == 0) goto L3a
            return r6
        L3a:
            r6 = 0
        L3b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1787070wUo.LIZJ(java.io.File):boolean");
    }

    public static long LJ(File file) {
        long jLJ = 0;
        if (file == null) {
            return 0L;
        }
        if (file.isDirectory() && file.listFiles() != null) {
            for (File file2 : file.listFiles()) {
                jLJ += LJ(file2);
            }
            return jLJ;
        }
        return file.length() / 1024;
    }

    public static String LIZIZ(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.FileUtils", "convertStreamToString", "java/lang/Exception", ProfileManager.VERSION);
                    SplashAdLogger splashAdLogger = SplashAdLogger.DEFAULT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Exception:");
                    sb2.append(e);
                    splashAdLogger.e("FileUtils", StringBuilderCache.release(sb2));
                }
            } catch (Throwable th) {
                LIZ(bufferedReader);
                throw th;
            }
        }
        LIZ(bufferedReader);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    public static boolean LJFF(String str, String str2) throws Throwable {
        ?? fileOutputStream;
        ZipInputStream zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(new FileInputStream(str));
                boolean z = true;
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream2.getNextEntry();
                        if (nextEntry != null) {
                            String name = nextEntry.getName();
                            if (name == null || !name.contains("..")) {
                                if (nextEntry.isDirectory()) {
                                    if (name != null && name.length() > 0) {
                                        String strSubstring = name.substring(0, name.length() - 1);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str2);
                                        sb.append(File.separator);
                                        sb.append(strSubstring);
                                        new File(StringBuilderCache.release(sb)).mkdirs();
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(str2);
                                    sb2.append(File.separator);
                                    sb2.append(name);
                                    File file = new File(StringBuilderCache.release(sb2));
                                    if (!file.exists()) {
                                        file.getParentFile().mkdirs();
                                        file.createNewFile();
                                    }
                                    try {
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            try {
                                                byte[] bArr = new byte[1024];
                                                while (true) {
                                                    int i = zipInputStream2.read(bArr);
                                                    if (i == -1) {
                                                        break;
                                                    }
                                                    fileOutputStream.write(bArr, 0, i);
                                                    fileOutputStream.flush();
                                                }
                                                LIZ(fileOutputStream);
                                            } catch (Throwable th) {
                                                th = th;
                                                zipInputStream = fileOutputStream;
                                                LIZ(zipInputStream);
                                                throw th;
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.FileUtils", "unZipFolder", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            LIZ(fileOutputStream);
                                            z = false;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        fileOutputStream = 0;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            }
                        } else {
                            LIZ(zipInputStream2);
                            return z;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        zipInputStream = zipInputStream2;
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.FileUtils", "unZipFolder", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        LIZ(zipInputStream);
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        zipInputStream = zipInputStream2;
                        LIZ(zipInputStream);
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }
}
