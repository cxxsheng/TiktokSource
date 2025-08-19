package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1830506zU {
    public static final ArrayList<String> LIZ(String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        ArrayList<String> arrayList = new ArrayList<>();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, dir);
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                for (File file2 : fileArrListFiles) {
                    arrayList.add(file2.getAbsolutePath());
                }
                return arrayList;
            }
            file.mkdirs();
        }
        return arrayList;
    }
}
