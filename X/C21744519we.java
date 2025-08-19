package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* renamed from: X.19we, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21744519we {
    public static void LIZIZ() {
        C21744719wg.LIZ = true;
        if (!C21744719wg.LIZ()) {
            try {
                C21744719wg.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.nio.DirectByteBuffer").getMethod("cleaner", new Class[0]);
                if (C21744719wg.LIZJ == null) {
                    C21744719wg.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Cleaner").getMethod("clean", new Class[0]);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void LIZ(Context context, ExecutorService executorService, long j) {
        String path;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir;
        File[] fileArrListFiles;
        if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context)) != null) {
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath(), "ttApkDiffPatch");
            path = file.getPath();
            if (file.exists() && file.isDirectory() && file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                            break;
                        }
                    } else {
                        if (file2.isDirectory() && !C21744619wf.LIZJ(file2)) {
                            break;
                        }
                    }
                }
            }
            file.mkdirs();
        } else {
            path = null;
        }
        C21743919wY c21743919wY = new C21743919wY(executorService, j);
        if (!C19586911dQ.LIZ(path)) {
            File file3 = new File(path);
            file3.mkdirs();
            if (file3.isDirectory()) {
                C21744619wf.LIZ = file3;
            }
        }
        C21744019wZ.LIZ = c21743919wY;
    }
}
