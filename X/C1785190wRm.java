package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0wRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785190wRm {
    public static File LIZIZ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
    }

    public static File LIZ(String str) throws IOException {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                    return file;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ut.fil2", "cfi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return file;
        }
        return null;
    }

    public static File LIZJ(Context context) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
            }
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
    }

    public static void LIZLLL(File file) {
        File[] fileArrListFiles;
        try {
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LIZLLL(file2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ut.fil2", "remdir", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
