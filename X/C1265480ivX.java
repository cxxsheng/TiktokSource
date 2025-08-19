package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: X.0ivX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265480ivX {
    public static void LIZ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.uti.FileSystemUtils", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(File file) {
        try {
            if (!file.exists()) {
                file.mkdirs();
            } else if (!file.isDirectory()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                file.mkdirs();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileSystemUtils", "createDirectory", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(File file) {
        File[] fileArrListFiles;
        if (file.exists()) {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    LJ(file2);
                }
            }
            try {
                FileUtils.deleteFile(file);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.uti.FileSystemUtils", "delal", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static String LJFF(File file) throws IOException {
        FileInputStream fileInputStream;
        if (file.exists() && !file.isDirectory()) {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    String str = new String(bArr, 0, fileInputStream.read(bArr, 0, length));
                    try {
                        fileInputStream.close();
                        return str;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileSystemUtils", "readUtf8File", "java/io/IOException", ProfileManager.VERSION);
                        return str;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.cr.uti.FileSystemUtils", "readUtf8File", "java/lang/Throwable", ProfileManager.VERSION);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return null;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.cr.uti.FileSystemUtils", "readUtf8File", "java/io/IOException", ProfileManager.VERSION);
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                throw th2;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.cr.uti.FileSystemUtils", "readUtf8File", "java/io/IOException", ProfileManager.VERSION);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
        return null;
    }

    public static File LIZIZ(File file, String str) {
        File file2 = new File(file, str);
        LIZJ(file2);
        return file2;
    }

    public static void LJI(File file, String str) {
        try {
            FileUtils.LJI(file, str, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileSystemUtils", "wrfi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static File LIZLLL(File file, String str) throws IOException {
        File file2 = new File(file, str);
        if (file2.isDirectory()) {
            LJ(file2);
        }
        try {
            if (!file2.exists()) {
                file2.createNewFile();
                return file2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileSystemUtils", "cfi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return file2;
    }
}
