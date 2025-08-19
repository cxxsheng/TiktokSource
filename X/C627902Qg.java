package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.02Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C627902Qg {
    public static void LIZIZ(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZIZ(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        }
    }

    public static long LIZ(String str) {
        long jLIZ;
        long j = 0;
        try {
            try {
                if (TextUtils.isEmpty(str)) {
                    return 0L;
                }
                File file = new File(str);
                if (file.exists() && file.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles == null) {
                        return 0L;
                    }
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            jLIZ = file2.length();
                        } else if (file2.isDirectory()) {
                            jLIZ = LIZ(file2.getAbsolutePath());
                        }
                        j += jLIZ;
                    }
                }
                return j;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return j;
            }
        } catch (Throwable unused) {
            return j;
        }
    }
}
