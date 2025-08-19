package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0Kt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535760Kt1 {
    public static File LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getAbsolutePath());
        sb2.append('/');
        sb2.append("im_interactive_resource");
        sb.append(StringBuilderCache.release(sb2));
        sb.append('/');
        sb.append(str);
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
