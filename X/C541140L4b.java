package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0L4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541140L4b {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()));
        sb.append(File.separator);
        sb.append("playlist");
        return StringBuilderCache.release(sb);
    }
}
