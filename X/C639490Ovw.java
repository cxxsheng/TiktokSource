package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ovw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639490Ovw {
    public static String LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "cutsame_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
