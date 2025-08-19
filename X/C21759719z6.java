package X;

import O.O;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: X.19z6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21759719z6 {
    public static final String LIZ = File.separator;

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        try {
            File file = new File(str);
            if (file.exists() && !file.isDirectory()) {
                return false;
            }
            if (!file.exists()) {
                return file.mkdirs();
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEFileUtils", "mkdirs", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean LIZJ(File file) {
        if (!file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        for (File file2 : fileArrListFiles) {
            if (!LIZJ(file2)) {
                return false;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static boolean LIZLLL(String str, String str2) {
        if (str != null && str.length() != 0 && str2.length() != 0) {
            if (str.equals(str2)) {
                return true;
            }
            try {
                File file = new File(str);
                if (!file.exists() || !file.isFile()) {
                    return false;
                }
                File file2 = new File(str2);
                if (file2.exists() && (!file2.isFile() || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2))) {
                    return false;
                }
                return file.renameTo(file2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEFileUtils", "ren3fi", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return false;
    }

    public static boolean LIZ(String str, String str2) {
        if (str2 != null) {
            try {
                File file = new File(str);
                if (!file.exists() || !file.isFile()) {
                    return false;
                }
                File file2 = new File(str2);
                if (file2.exists()) {
                    return true;
                }
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        byte[] bArr = new byte[1024];
                        for (int i = fileInputStream.read(bArr, 0, 1024); i > 0; i = fileInputStream.read(bArr, 0, 1024)) {
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        fileInputStream.close();
                        return true;
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEFileUtils", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.ie.effecteditor.ut.EEFileUtils", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                                    th.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            fileOutputStream.close();
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        CatcherTrace.reportThrowable(th5, "c.b.ie.effecteditor.ut.EEFileUtils", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            try {
                                fileInputStream.close();
                                throw th6;
                            } catch (Throwable th7) {
                                CatcherTrace.reportThrowable(th7, "c.b.ie.effecteditor.ut.EEFileUtils", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                                th5.addSuppressed(th7);
                                throw th6;
                            }
                        }
                    } catch (Throwable th8) {
                        fileInputStream.close();
                        throw th8;
                    }
                }
            } catch (Throwable th9) {
                CatcherTrace.reportThrowable(th9, "c.b.ie.effecteditor.ut.EEFileUtils", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th9);
            }
        }
        return false;
    }

    public static boolean LJ(Bitmap bitmap, Bitmap.CompressFormat compressFormat, String str) {
        if (bitmap != null && !bitmap.isRecycled() && str != null) {
            try {
                File file = new File(str);
                if (file.exists()) {
                    return true;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    bitmap.compress(compressFormat, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return true;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEFileUtils", "sabit", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.ie.effecteditor.ut.EEFileUtils", "sabit", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        fileOutputStream.close();
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.b.ie.effecteditor.ut.EEFileUtils", "sabit", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                return false;
            }
        }
        return false;
    }

    public static boolean LJFF(File file, ZipOutputStream zipOutputStream, String str) {
        try {
            if (file.isFile()) {
                new StringBuilder();
                zipOutputStream.putNextEntry(new ZipEntry(O.C(str, file.getName())));
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    for (int i = fileInputStream.read(bArr, 0, 1024); i > 0; i = fileInputStream.read(bArr, 0, 1024)) {
                        zipOutputStream.write(bArr, 0, i);
                    }
                    return true;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ie.effecteditor.ut.EEFileUtils", "zipFileOrDirectory", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.ie.effecteditor.ut.EEFileUtils", "zipFileOrDirectory", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } finally {
                        fileInputStream.close();
                    }
                }
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return false;
            }
            for (File file2 : fileArrListFiles) {
                new StringBuilder();
                LJFF(file2, zipOutputStream, O.C(str, file.getName(), LIZ));
            }
            return true;
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.ie.effecteditor.ut.EEFileUtils", "zipFileOrDirectory", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
            return false;
        }
    }
}
