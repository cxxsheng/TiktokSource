package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443730HLk {
    public static final String LIZ;

    static {
        String string;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState(), "mounted") || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()) == null || (string = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory.toString()) == null) {
            string = "";
        }
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath();
        if (absolutePath != null) {
            string = absolutePath;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append("/local_cover_pick/");
        LIZ = StringBuilderCache.release(sb);
    }
}
