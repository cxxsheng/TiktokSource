package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.06zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1831206zb {
    public static File LIZ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/data/data/");
            sb.append(context.getPackageName());
            sb.append("/cache/");
            return new File(StringBuilderCache.release(sb));
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir;
    }
}
