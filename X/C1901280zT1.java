package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: X.0zT1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901280zT1 {
    public static void LIZ(File file) {
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        if (file2.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    } else if (file2.isDirectory()) {
                        LIZ(file2);
                    }
                }
            }
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            return;
        }
        if (file.exists() && file.isFile() && file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static File LIZIZ(Context context, String str) {
        boolean z;
        if (context != null) {
            String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
            boolean zEquals = false;
            if (!"mounted".equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState) && !"mounted_ro".equals(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                try {
                    zEquals = "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.FileUtils", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (zEquals) {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, str);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && !fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                        fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
                    }
                    return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static synchronized void LIZJ(String str, String str2) {
        FileWriter fileWriter;
        String str3;
        String str4;
        String str5;
        String str6;
        File parentFile;
        if (str == null) {
            return;
        }
        if (str2 == null) {
            return;
        }
        File file = new File(str);
        FileWriter fileWriter2 = null;
        try {
            if (!file.exists() && ((parentFile = file.getParentFile()) == null || parentFile.exists() || parentFile.mkdirs())) {
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.FileUtils", "makeSureFileExist", "java/io/IOException", ProfileManager.VERSION);
                    ExceptionUtil.handleException(e);
                }
            }
            fileWriter = new FileWriter(file, true);
        } catch (IOException e2) {
            e = e2;
            fileWriter = null;
        }
        try {
            fileWriter.write(str2);
            fileWriter.flush();
            try {
                fileWriter.close();
            } catch (IOException e3) {
                e = e3;
                str3 = "c.b.a.mon1.uti.FileUtils";
                str4 = "wrfi";
                str5 = "java/io/IOException";
                str6 = ProfileManager.VERSION;
                CatcherTrace.reportThrowable(e, str3, str4, str5, str6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } catch (IOException e4) {
            e = e4;
            try {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.uti.FileUtils", "wrfi", "java/io/IOException", ProfileManager.VERSION);
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                    } catch (IOException e5) {
                        e = e5;
                        str3 = "c.b.a.mon1.uti.FileUtils";
                        str4 = "wrfi";
                        str5 = "java/io/IOException";
                        str6 = ProfileManager.VERSION;
                        CatcherTrace.reportThrowable(e, str3, str4, str5, str6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } catch (Throwable th) {
                th = th;
                fileWriter2 = fileWriter;
                fileWriter = fileWriter2;
                if (fileWriter == null) {
                }
                try {
                    fileWriter.close();
                } catch (IOException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.a.mon1.uti.FileUtils", "wrfi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                    throw th;
                }
            }
        }
    }
}
