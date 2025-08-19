package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0it1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263920it1 {
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C1263930it2.LIZ) {
            return;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("had_clear_keva_");
        sb.append("config_center_repo");
        sb.append(".flag");
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
        if (file.exists()) {
            return;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("keva/repo/");
        sb2.append("config_center_repo");
        sb2.append('/');
        sb2.append("config_center_repo");
        sb2.append(".blk");
        File file2 = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir2, StringBuilderCache.release(sb2));
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("config_center_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        if (file2.exists() && file2.length() / 1048576 > C1263930it2.LIZIZ) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
            file.createNewFile();
        }
    }
}
