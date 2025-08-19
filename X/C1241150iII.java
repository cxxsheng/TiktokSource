package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241150iII {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    Intrinsics.checkNotNull(file2);
                    LIZJ(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void LIZ(long j, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        LIZIZ(j, path, null);
    }

    public static void LIZIZ(long j, String path, List list) {
        Intrinsics.checkNotNullParameter(path, "path");
        File[] fileArrListFiles = new File(path).listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.exists() && file.isFile() && (list == null || !list.contains(file.getName()))) {
                    if (System.currentTimeMillis() - file.lastModified() >= j) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delCacheDirFiles: ");
                        sb.append(file.getName());
                        splashAdLogger.i("SplashAdFileUtils", StringBuilderCache.release(sb));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }
        }
    }
}
