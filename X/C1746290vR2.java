package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;

/* renamed from: X.0vR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746290vR2 {
    public static File LIZ;

    public static File LIZ() {
        if (LIZ == null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
            LIZ = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
                LIZ = FileHelper.LJIIL(contextLIZJ);
            }
            if (LIZ == null) {
                LIZ = FileHelper.getCacheDir(contextLIZJ);
            }
        }
        return LIZ;
    }
}
