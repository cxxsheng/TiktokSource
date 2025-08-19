package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Set;

/* renamed from: X.0HJG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJG {
    public static void LIZ(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        int length = fileArrListFiles.length;
        for (int i = 0; i < length; i++) {
            if (fileArrListFiles[i].isDirectory()) {
                LJ(fileArrListFiles[i].getAbsolutePath());
            } else if (fileArrListFiles[i].isFile()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
            }
        }
    }

    public static long LIZLLL(File file) {
        long length;
        long j = 0;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ima.IESFileUtils", "getDirectorySize", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!file.exists() && file.isDirectory()) {
            return 0L;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                length = LIZLLL(file2);
            } else if (file2.isFile()) {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public static void LJ(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    LJ(fileArrListFiles[i].getAbsolutePath());
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String LIZJ(Context context) {
        if (context != null) {
            String path = null;
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context) != null) {
                    path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getPath();
                } else {
                    File dir = context.getDir(O.C("/data/data/", context.getPackageName(), "/cache/"), 0);
                    if (dir != null) {
                        path = dir.getPath();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ima.IESFileUtils", "getCacheDirPath", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (!StringUtils.isEmpty(path)) {
                return path;
            }
            throw new NullPointerException("Cannot Create Cache Dir");
        }
        throw new NullPointerException("Context is NUll");
    }

    public static void LIZIZ(String str, Set<String> set) {
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        int length = fileArrListFiles.length;
        for (int i = 0; i < length; i++) {
            if (fileArrListFiles[i].isDirectory()) {
                LJFF(fileArrListFiles[i].getAbsolutePath(), set);
            } else if (fileArrListFiles[i].isFile()) {
                String name = fileArrListFiles[i].getName();
                if (set == null || !set.contains(name)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                }
            }
        }
    }

    public static void LJFF(String str, Set<String> set) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length;
            for (int i = 0; i < length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    LJFF(fileArrListFiles[i].getAbsolutePath(), set);
                } else {
                    String name = fileArrListFiles[i].getName();
                    if (set == null || !set.contains(name)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    }
                }
            }
        }
    }
}
