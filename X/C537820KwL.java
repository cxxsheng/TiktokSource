package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0KwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537820KwL {
    public static void LIZ(String str) {
        File[] fileArrListFiles;
        File file = new File(str);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    public static long LIZIZ(File... fileArr) {
        long length;
        long j = 0;
        for (File file : fileArr) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (int i = 0; i < fileArrListFiles.length; i++) {
                        if (fileArrListFiles[i].isDirectory()) {
                            length = LIZIZ(fileArrListFiles[i]);
                        } else {
                            length = fileArrListFiles[i].length();
                        }
                        j += length;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dat26", "gfol2si", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return j;
    }
}
