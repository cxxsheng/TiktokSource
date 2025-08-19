package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0HMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444080HMt {
    public static long LIZ(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        File file = new File(str);
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    length += LIZ(file2.getAbsolutePath());
                } catch (OutOfMemoryError e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.FileUtils", "gfisi", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return 0L;
                } catch (StackOverflowError e2) {
                    CatcherTrace.reportThrowable(e2, "c.aw.sto1.FileUtils", "gfisi", "java/lang/StackOverflowError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return 0L;
                }
            }
        }
        return length;
    }

    public static void LIZIZ(File file) {
        File[] fileArrListFiles;
        try {
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            if (fileArrListFiles.length == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZIZ(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.FileUtils", "remdir", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
