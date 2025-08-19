package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jYF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289480jYF {
    public static final List<InterfaceC2221041Bpb> LIZ = new ArrayList();

    public static void LJ(InterfaceC2221041Bpb interfaceC2221041Bpb) {
        List<InterfaceC2221041Bpb> list = LIZ;
        synchronized (list) {
            ((ArrayList) list).add(interfaceC2221041Bpb);
        }
    }

    public static File LIZ(String str) throws IOException {
        boolean z;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        File parentFile = file.getParentFile();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(parentFile.getFreeSpace());
        sb.append(" ");
        sb.append(1024L);
        StringBuilderCache.release(sb);
        if (parentFile.getFreeSpace() < 1024) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.sto1.StorageManager", "cfi", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return file;
    }

    public static File LIZJ(Context context) {
        File[] externalCacheDirs;
        C1289450jYC c1289450jYCLIZ = C1289450jYC.LIZ(context);
        if (c1289450jYCLIZ != null && c1289450jYCLIZ.LIZJ()) {
            try {
                externalCacheDirs = context.getExternalCacheDirs();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sto1.StorageManager", "getSdCardCacheDir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                externalCacheDirs = null;
            }
            File fileLIZIZ = LIZIZ(externalCacheDirs, context);
            if (fileLIZIZ != null) {
                return fileLIZIZ;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                new StringBuilder();
                File file = new File(O.C(c1289450jYCLIZ.LIZLLL, "/Android/data/", context.getPackageName(), "/cache"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (!file.exists()) {
                    return null;
                }
                return file;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sto1.StorageManager", "getSdCardCacheDir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return null;
    }

    public static File LIZLLL(Context context) {
        File[] externalFilesDirs;
        C1289450jYC c1289450jYCLIZ = C1289450jYC.LIZ(context);
        if (c1289450jYCLIZ != null && c1289450jYCLIZ.LIZJ() && !TextUtils.isEmpty(c1289450jYCLIZ.LIZLLL)) {
            try {
                externalFilesDirs = context.getExternalFilesDirs(null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sto1.StorageManager", "getSdCardFilesDir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                externalFilesDirs = null;
            }
            File fileLIZIZ = LIZIZ(externalFilesDirs, context);
            if (fileLIZIZ != null) {
                return fileLIZIZ;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
                new StringBuilder();
                File file = new File(O.C(c1289450jYCLIZ.LIZLLL, "/Android/data/", context.getPackageName(), "/files"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                if (!file.exists()) {
                    return null;
                }
                return file;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sto1.StorageManager", "getSdCardFilesDir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return null;
    }

    public static File LIZIZ(File[] fileArr, Context context) {
        C1289450jYC c1289450jYCLIZ;
        if (fileArr != null && (c1289450jYCLIZ = C1289450jYC.LIZ(context)) != null && c1289450jYCLIZ.LIZJ() && !TextUtils.isEmpty(c1289450jYCLIZ.LIZLLL)) {
            for (File file : fileArr) {
                if (file != null && file.getPath() != null && file.getPath().contains(c1289450jYCLIZ.LIZLLL)) {
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    if (file.exists()) {
                        return file;
                    }
                }
            }
        }
        return null;
    }
}
