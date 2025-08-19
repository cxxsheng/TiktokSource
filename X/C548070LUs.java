package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548070LUs {
    public static final /* synthetic */ int LIZ = 0;

    public static File LIZ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        if (context != null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "smart_chapter_extract_dir/audio");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "smart_chapter_extract_dir/frame");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
