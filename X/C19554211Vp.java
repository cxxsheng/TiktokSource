package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.JvmStatic;

/* renamed from: X.11Vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19554211Vp {
    @JvmStatic
    public static final String LIZ() {
        String absolutePath = null;
        try {
            Context contextLIZ = C11XO.LIZ();
            if (contextLIZ != null) {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(contextLIZ, "BusinessTTDownload");
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
                }
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                    return null;
                }
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                return absolutePath;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.DirUtils", "getBusinessPrivatePath", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(e);
            C11W1.LJFF("TTDownload_DirUtils", "getBusinessPrivatePath", StringBuilderCache.release(sb));
        }
        return absolutePath;
    }
}
