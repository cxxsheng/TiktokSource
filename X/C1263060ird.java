package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ird, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263060ird {
    public static final /* synthetic */ int LIZ = 0;

    public static File LIZ(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dir.getAbsolutePath());
        sb.append("/info_json");
        return FileUtils.LIZJ(StringBuilderCache.release(sb), true);
    }

    public static File LIZIZ(Context context, String type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append('/');
        sb.append("raphael");
        sb.append('/');
        sb.append(type);
        File fileLIZJ = FileUtils.LIZJ(StringBuilderCache.release(sb), false);
        if (fileLIZJ != null && fileLIZJ.exists()) {
            return fileLIZJ;
        }
        return null;
    }
}
