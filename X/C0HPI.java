package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: X.0HPI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPI {
    public static boolean LIZ(File file, ZipInputStream zipInputStream) {
        try {
            try {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                file.mkdirs();
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        if (!name.contains("../")) {
                            String absolutePath = file.getAbsolutePath();
                            if (new File(absolutePath, name).getCanonicalPath().startsWith(new File(absolutePath).getCanonicalPath())) {
                                if (nextEntry.isDirectory()) {
                                    new File(file, name.substring(0, name.length() - 1)).mkdirs();
                                } else {
                                    File file2 = new File(file, name);
                                    file2.getParentFile().mkdirs();
                                    file2.createNewFile();
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i = zipInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, i);
                                        fileOutputStream.flush();
                                    }
                                    fileOutputStream.close();
                                }
                            } else {
                                try {
                                    zipInputStream.close();
                                    return false;
                                } catch (IOException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.ut.FileUtils", "unzfi", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    return false;
                                }
                            }
                        } else {
                            try {
                                zipInputStream.close();
                                return false;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.u.a.ed.ba.ut.FileUtils", "unzfi", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                return false;
                            }
                        }
                    } else {
                        try {
                            zipInputStream.close();
                            return true;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.u.a.ed.ba.ut.FileUtils", "unzfi", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            return true;
                        }
                    }
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.u.a.ed.ba.ut.FileUtils", "unzfi", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    zipInputStream.close();
                    return false;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.u.a.ed.ba.ut.FileUtils", "unzfi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    return false;
                }
            }
        } catch (Throwable th) {
            try {
                zipInputStream.close();
                throw th;
            } catch (IOException e6) {
                CatcherTrace.reportThrowable(e6, "c.s.u.a.ed.ba.ut.FileUtils", "unzfi", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                throw th;
            }
        }
    }
}
