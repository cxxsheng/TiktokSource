package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* renamed from: X.0I85, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I85 {
    public static String LIZIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append("/jarvis/anr");
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(File file) {
        if (file != null && file.exists()) {
            try {
                if (file.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    return;
                }
                if (file.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.anr3", "del", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static boolean LIZJ(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        ZipOutputStream zipOutputStream;
        ?? r7 = 0;
        File[] fileArr = null;
        zipOutputStream = null;
        ZipOutputStream zipOutputStream2 = null;
        r7 = 0;
        try {
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    zipOutputStream = new ZipOutputStream(fileOutputStream);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                fileArr = fileArrListFiles;
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        FileInputStream fileInputStream = new FileInputStream(file3);
                        zipOutputStream.putNextEntry(new ZipEntry(file3.getName()));
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i >= 0) {
                                zipOutputStream.write(bArr, 0, i);
                            }
                        }
                        fileInputStream.close();
                    }
                    FileUtils.LIZIZ(zipOutputStream);
                    FileUtils.LIZIZ(fileOutputStream);
                    return true;
                }
            }
            FileUtils.LIZIZ(zipOutputStream);
            r7 = fileArr;
        } catch (IOException e3) {
            e = e3;
            zipOutputStream2 = zipOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ja.anr3", "zdirtfi", "java/io/IOException", ProfileManager.VERSION);
            ALog.e("JarvisTrace", "zip files failed", e);
            FileUtils.LIZIZ(zipOutputStream2);
            r7 = zipOutputStream2;
            FileUtils.LIZIZ(fileOutputStream);
            return false;
        } catch (Throwable th3) {
            th = th3;
            r7 = zipOutputStream;
            FileUtils.LIZIZ(r7);
            FileUtils.LIZIZ(fileOutputStream);
            throw th;
        }
        FileUtils.LIZIZ(fileOutputStream);
        return false;
    }
}
