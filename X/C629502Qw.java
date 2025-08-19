package X;

import com.GlobalProxyLancet;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C629502Qw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNull(file);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            } else if (file2.isDirectory()) {
                LIZ(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
