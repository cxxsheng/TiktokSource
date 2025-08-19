package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Imw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481030Imw {
    public static final File LIZ;

    static {
        File file = new File(C481050Imy.LJIIJ());
        LIZ = file;
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static void LIZ(File file) {
        File[] files = file.listFiles();
        if (files != null && files.length != 0) {
            Intrinsics.checkNotNullExpressionValue(files, "files");
            for (File file2 : files) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "file.name");
                    if (!StringsKt__StringsJVMKt.endsWith$default(name, ".tp", false, 2, null)) {
                        SharedPreferences sharedPreferences = C472390IXq.LIZ;
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                        ArrayList arrayListLIZ = C472390IXq.LIZ(name2);
                        if (arrayListLIZ != null) {
                            for (int size = arrayListLIZ.size() - 1; -1 < size; size--) {
                                String path = file2.getParentFile().getPath();
                                Intrinsics.checkNotNullExpressionValue(path, "file.parentFile.path");
                                String name3 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name3, "file.name");
                                Object obj = arrayListLIZ.get(size);
                                Intrinsics.checkNotNullExpressionValue(obj, "links[i]");
                                C481040Imx c481040Imx = new C481040Imx(path, name3, (String) obj);
                                if (!c481040Imx.LJ()) {
                                    c481040Imx.LIZJ().delete();
                                    String str = c481040Imx.LIZIZ;
                                    String path2 = c481040Imx.LIZJ().getPath();
                                    Intrinsics.checkNotNullExpressionValue(path2, "linkFile.path");
                                    C481040Imx.LIZIZ(str, path2);
                                }
                            }
                            if (arrayListLIZ.size() <= 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Remove file from disk 2 ");
                                sb.append(file2.getPath());
                                BdpLogger.i("SharedFilesystem", StringBuilderCache.release(sb));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Remove file from disk 1 ");
                            sb2.append(file2.getPath());
                            BdpLogger.i("SharedFilesystem", StringBuilderCache.release(sb2));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                } else {
                    LIZ(file2);
                }
            }
        }
    }
}
