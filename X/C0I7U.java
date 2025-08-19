package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I7U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7U {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context, String soName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(soName, "soName");
        StringBuilder sb = StringBuilderCache.get();
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "llvm_pgo");
        if (!file.exists()) {
            file.mkdirs();
        }
        sb.append(file.getAbsolutePath());
        sb.append('/');
        sb.append(soName);
        sb.append(".profile");
        return StringBuilderCache.release(sb);
    }
}
