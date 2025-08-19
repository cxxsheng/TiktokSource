package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444710HPe {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (dir.isDirectory()) {
            for (String str : dir.list()) {
                if (!LIZ(new File(dir, str))) {
                    return false;
                }
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(dir);
    }

    public static void LIZIZ(File dir, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (!dir.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(" listDir:");
            sb.append(dir.getPath());
            sb.append(" not exist");
            C19802412Tb.LIZIZ("FileUtils", StringBuilderCache.release(sb));
            return;
        }
        if (dir.isDirectory()) {
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    Intrinsics.checkNotNull(file);
                    LIZIZ(file, tag);
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(tag);
        sb2.append(" listDir, file ");
        sb2.append(dir.getPath());
        sb2.append(':');
        sb2.append(dir.length());
        C19802412Tb.LIZ("FileUtils", StringBuilderCache.release(sb2));
    }
}
