package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0H0B, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H0B {
    public static void LIZ() {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/aweme_monitor");
        File file = new File(StringBuilderCache.release(sb));
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }
}
