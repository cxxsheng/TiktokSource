package X;

import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.0eag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098790eag {
    public static void LIZ(File file) {
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LIZIZ(File file) {
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        LIZ(file2);
                    } else if (file2.isDirectory()) {
                        LIZIZ(file2);
                    }
                }
            }
            LIZ(file);
            return;
        }
        if (file.exists() && file.isFile()) {
            LIZ(file);
        }
    }
}
