package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0R9P, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R9P {
    @JvmStatic
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(C542850LAq.LJII("_cover.png"));
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ()).getPath());
        sb.append(File.separator);
        return StringBuilderCache.release(sb);
    }
}
