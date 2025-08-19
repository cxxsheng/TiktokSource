package X;

import com.GlobalProxyLancet;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C628102Qi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        Intrinsics.checkNotNull(file2);
                        if (file2.isFile() && file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    } else if (file2.isDirectory()) {
                        Intrinsics.checkNotNull(file2);
                        LIZ(file2);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }
}
