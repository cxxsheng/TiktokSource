package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0HSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445650HSu {
    public static void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LIZIZ(new File(str));
    }

    public static boolean LIZIZ(File file) {
        if (file != null && file.exists() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.isFile() || !file.exists()) {
            return false;
        }
        return true;
    }

    public static boolean LJ(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            if (file.isFile()) {
                try {
                    return file.createNewFile();
                } catch (IOException unused) {
                    return false;
                }
            }
            if (file.isDirectory()) {
                return file.mkdir();
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(File file) {
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        LIZIZ(file2);
                    } else if (file2.isDirectory()) {
                        LIZJ(file2);
                    }
                }
            }
            LIZIZ(file);
            return;
        }
        if (file.exists() && file.isFile()) {
            LIZIZ(file);
        }
    }

    public static void LJFF(File file, String str) throws Throwable {
        OutputStream bufferedOutputStream;
        if (!file.exists()) {
            return;
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        ZipFile zipFile = new ZipFile(file);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.getName().contains("..")) {
                File file3 = new File(file2, zipEntryNextElement.getName());
                if (zipEntryNextElement.isDirectory()) {
                    file3.mkdirs();
                } else {
                    LJ(file3);
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                    try {
                        try {
                            byte[] bArr = new byte[524288];
                            if (!(inputStream instanceof BufferedInputStream)) {
                                inputStream = new BufferedInputStream(inputStream, 524288);
                            }
                            if (fileOutputStream instanceof BufferedOutputStream) {
                                bufferedOutputStream = fileOutputStream;
                            } else {
                                bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 524288);
                            }
                            while (true) {
                                try {
                                    int i = inputStream.read(bArr);
                                    if (i != -1) {
                                        bufferedOutputStream.write(bArr, 0, i);
                                        bufferedOutputStream.flush();
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (IOException e) {
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    try {
                                        bufferedOutputStream.close();
                                        throw th;
                                    } catch (IOException unused3) {
                                        throw th;
                                    }
                                }
                            }
                            inputStream.close();
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException unused4) {
                            }
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = fileOutputStream;
                    }
                }
            }
        }
    }
}
