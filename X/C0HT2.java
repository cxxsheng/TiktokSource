package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0HT2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HT2 {
    public static void LIZLLL(File file) throws IOException {
        if (file.exists()) {
            return;
        }
        LJ(file);
        file.createNewFile();
    }

    public static boolean LJII(File file) {
        if (file != null && file.exists()) {
            return true;
        }
        return false;
    }

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.com.ut.FileUtils", "closeSafely", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean LJI(File file) {
        if (file == null) {
            return true;
        }
        if (file.isFile()) {
            return !LJII(file);
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return true;
        }
        return false;
    }

    public static void LIZJ(File file) {
        if (file != null && file.exists()) {
            if (file.isFile()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            if (!file.isDirectory()) {
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    LIZJ(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LJ(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("it's parent file is null. ");
            sb.append(file.getAbsolutePath());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public static String LJIIIIZZ(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            Throwable th = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i != -1) {
                            byteArrayOutputStream.write(bArr, 0, i);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            fileInputStream.close();
                            return new String(byteArray);
                        }
                    }
                } finally {
                    th = th;
                }
            } finally {
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.com.ut.FileUtils", "rea", "java/io/IOException", ProfileManager.VERSION);
            throw new IllegalStateException("Failed to read file " + file, e);
        }
    }

    public static boolean LJFF(File file, File file2) {
        if (file == file2) {
            return true;
        }
        if (file != null && file2 != null) {
            return TextUtils.equals(file.getAbsolutePath(), file2.getAbsolutePath());
        }
        return false;
    }

    public static void LIZIZ(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        if (file == null || TextUtils.equals(file.getAbsolutePath(), file2.getAbsolutePath())) {
            return;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                LJIIIZ(file2, fileInputStream);
                LIZ(fileInputStream);
            } catch (Throwable th) {
                th = th;
                LIZ(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public static void LJIIJ(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        try {
            fileOutputStream = new FileOutputStream(file, false);
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.write(str.getBytes());
            fileOutputStream.flush();
            C439690H5w.LIZ(fileOutputStream);
        } catch (Throwable th2) {
            th = th2;
            C439690H5w.LIZ(fileOutputStream);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIZ(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        BufferedInputStream bufferedInputStream;
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        LIZLLL(file);
        BufferedInputStream bufferedInputStream2 = null;
        try {
            BufferedInputStream bufferedInputStream3 = new BufferedInputStream(inputStream);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 4096);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream3.read(bArr);
                            if (i != -1) {
                                bufferedOutputStream.write(bArr, 0, i);
                            } else {
                                bufferedOutputStream.flush();
                                LIZ(bufferedInputStream3);
                                LIZ(fileOutputStream);
                                LIZ(bufferedOutputStream);
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream2 = bufferedOutputStream;
                        bufferedInputStream = bufferedInputStream2;
                        bufferedInputStream2 = bufferedInputStream3;
                        LIZ(bufferedInputStream2);
                        LIZ(fileOutputStream);
                        LIZ(bufferedInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            bufferedInputStream = null;
        }
    }
}
