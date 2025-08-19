package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJC {
    public static String LIZ(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        Intrinsics.checkExpressionValueIsNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("LocalABCache");
        sb.append(str2);
        sb.append("data");
        sb.append(str2);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
