package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0HPP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPP {
    public static boolean LIZLLL(File file) {
        File[] fileArrListFiles;
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                LIZLLL(file2);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static String LIZ(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            char[] cArr2 = new char[bArr.length * 2];
            int i = 0;
            for (byte b : bArr) {
                int i2 = i + 1;
                cArr2[i] = cArr[(b >>> 4) & 15];
                i = i2 + 1;
                cArr2[i2] = cArr[b & 15];
            }
            return new String(cArr2);
        }
        return "";
    }

    public static String LJ(File file) {
        BufferedInputStream bufferedInputStream;
        if (!file.exists() || !file.isFile()) {
            return "";
        }
        byte[] bArr = new byte[8192];
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                while (true) {
                    try {
                        int i = bufferedInputStream.read(bArr);
                        if (i != -1) {
                            messageDigest.update(bArr, 0, i);
                        } else {
                            String strLIZ = LIZ(messageDigest.digest());
                            try {
                                bufferedInputStream.close();
                                return strLIZ;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bdt.ut.FileUtil", "fileMd5Hex", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return strLIZ;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedInputStream2 = bufferedInputStream;
                        CatcherTrace.reportThrowable(e, "c.b.bdt.ut.FileUtil", "fileMd5Hex", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                                return "";
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.bdt.ut.FileUtil", "fileMd5Hex", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                return "";
                            }
                        }
                        return "";
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                                throw th;
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.bdt.ut.FileUtil", "fileMd5Hex", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                                throw th;
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public static File LIZIZ(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        if (inputStream != null && !file.exists()) {
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        byte[] bArr = new byte[8192];
                        fileOutputStream = new FileOutputStream(file);
                        while (true) {
                            try {
                                int i = inputStream.read(bArr);
                                if (i != -1) {
                                    fileOutputStream.write(bArr, 0, i);
                                } else {
                                    inputStream.close();
                                    fileOutputStream.close();
                                    return file;
                                }
                            } catch (Exception e) {
                                e = e;
                                fileOutputStream2 = fileOutputStream;
                                CatcherTrace.reportThrowable(e, "c.b.bdt.ut.FileUtil", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                inputStream.close();
                                fileOutputStream2.close();
                                return file;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    inputStream.close();
                                    fileOutputStream.close();
                                    throw th;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.bdt.ut.FileUtil", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    throw th;
                                }
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.bdt.ut.FileUtil", "copfi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                return file;
            }
        } else {
            return file;
        }
    }

    public static void LIZJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(str);
            if (!file2.exists()) {
                return;
            }
            try {
                ZipFile zipFile = new ZipFile(file2);
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (zipEntryNextElement.getName() != null) {
                        String name = zipEntryNextElement.getName();
                        new StringBuilder();
                        if (name.contains(O.C("..", File.separator))) {
                        }
                    }
                    if (!zipEntryNextElement.isDirectory()) {
                        File file3 = new File(str2, zipEntryNextElement.getName());
                        File parentFile = file3.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        if (file3.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                            LIZIZ(file3, zipFile.getInputStream(zipEntryNextElement));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ut.FileUtil", EC3SpecificBox.TYPE, "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
