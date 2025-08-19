package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0HPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444720HPf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(File file) throws IOException {
        if (file.exists()) {
            return;
        }
        LIZLLL(file);
        file.createNewFile();
    }

    public static boolean LJ(File file) {
        if (file != null && file.exists()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(File file) {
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
                    LIZIZ(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LIZLLL(File file) {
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

    public static void LIZ(File file, File file2) throws IOException {
        if (file == null || TextUtils.equals(file.getAbsolutePath(), file2.getAbsolutePath())) {
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            LJFF(file2, fileInputStream);
            try {
                fileInputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.hot3.com.ut.FileUtils", "cop", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
                throw th;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.hot3.com.ut.FileUtils", "cop", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                throw th;
            }
        }
    }

    public static void LJFF(File file, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        LIZJ(file);
        BufferedOutputStream bufferedOutputStream = null;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream, 4096);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = bufferedInputStream.read(bArr);
                        if (i != -1) {
                            bufferedOutputStream2.write(bArr, 0, i);
                        } else {
                            bufferedOutputStream2.flush();
                            bufferedInputStream.close();
                            fileOutputStream.close();
                            bufferedOutputStream2.close();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = bufferedOutputStream2;
                    bufferedInputStream.close();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }
}
