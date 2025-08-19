package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0JNS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JNS {
    public static Activity LIZ;

    public static boolean LIZ(String filepath) {
        Activity activity;
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        if (TextUtils.isEmpty(filepath) || (activity = LIZ) == null) {
            return false;
        }
        Intrinsics.checkNotNull(activity);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(activity);
        Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
        String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "activity!!.filesDir!!.absolutePath");
        if (!StringsKt__StringsJVMKt.startsWith$default(filepath, absolutePath, false, 2, null)) {
            Activity activity2 = LIZ;
            Intrinsics.checkNotNull(activity2);
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(activity2, "");
            Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            String absolutePath2 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "activity!!.getExternalFilesDir(\"\")!!.absolutePath");
            if (!StringsKt__StringsJVMKt.startsWith$default(filepath, absolutePath2, false, 2, null)) {
                Activity activity3 = LIZ;
                Intrinsics.checkNotNull(activity3);
                String absolutePath3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(activity3).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "activity!!.cacheDir.absolutePath");
                if (!StringsKt__StringsJVMKt.startsWith$default(filepath, absolutePath3, false, 2, null)) {
                    Activity activity4 = LIZ;
                    Intrinsics.checkNotNull(activity4);
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(activity4);
                    Intrinsics.checkNotNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
                    String absolutePath4 = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath4, "activity!!.externalCacheDir!!.absolutePath");
                    if (!StringsKt__StringsJVMKt.startsWith$default(filepath, absolutePath4, false, 2, null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
