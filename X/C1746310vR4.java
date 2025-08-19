package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746310vR4 {
    public static String LIZIZ() {
        Context contextLIZJ = C1740710vI2.LIZJ();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = FileHelper.LJIIL(contextLIZJ)) == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = FileHelper.getCacheDir(contextLIZJ);
        }
        String strC = O.C(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.toString(), "/", C0FQE.LIZ(), "/im/resource/download/");
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append('/');
        sb.append(C0IF4.LJ(str));
        return StringBuilderCache.release(sb);
    }
}
