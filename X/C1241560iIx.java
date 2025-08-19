package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.0iIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241560iIx {
    public static String LIZ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath(), "ALOG");
            if (!file.exists()) {
                file.mkdir();
            }
            return file.getAbsolutePath();
        }
        return null;
    }
}
