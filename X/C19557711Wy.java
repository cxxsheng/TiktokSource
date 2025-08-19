package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* renamed from: X.11Wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19557711Wy {
    public static void LIZJ() {
        List<DownloadInfo> unCompletedDownloadAppInfos = AppDownloader.getInstance().getUnCompletedDownloadAppInfos(C11XO.LIZ());
        if (unCompletedDownloadAppInfos != null && unCompletedDownloadAppInfos.size() > 0) {
            for (int i = 0; i < unCompletedDownloadAppInfos.size(); i++) {
                DownloadInfo downloadInfo = unCompletedDownloadAppInfos.get(i);
                File file = new File(downloadInfo.getTempPath(), downloadInfo.getTempName());
                long jLastModified = file.lastModified();
                long jOptInt = DownloadSetting.obtain(downloadInfo.getId()).optInt("download_file_expire_hours", 0) * 3600000;
                if (jOptInt <= 0) {
                    jOptInt = 604800000;
                }
                if (file.isFile() && file.exists() && System.currentTimeMillis() - jLastModified >= jOptInt) {
                    LIZLLL(file);
                    Downloader.getInstance(C11XO.LIZ()).clearDownloadData(downloadInfo.getId());
                }
            }
        }
    }

    public static void LIZIZ() {
        PackageInfo packageArchiveInfo;
        List<DownloadInfo> successedDownloadInfosWithMimeType = Downloader.getInstance(C11XO.LIZ()).getSuccessedDownloadInfosWithMimeType("application/vnd.android.package-archive");
        if (successedDownloadInfosWithMimeType != null && !successedDownloadInfosWithMimeType.isEmpty()) {
            for (int i = 0; i < successedDownloadInfosWithMimeType.size(); i++) {
                DownloadInfo downloadInfo = successedDownloadInfosWithMimeType.get(i);
                if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getTargetFilePath())) {
                    File file = new File(downloadInfo.getTargetFilePath());
                    if (file.exists()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                        long jOptInt = DownloadSetting.obtain(downloadInfo.getId()).optInt("download_complete_file_expire_hours", 0) * 3600000;
                        if (jOptInt <= 0) {
                            jOptInt = 604800000;
                        }
                        if (jCurrentTimeMillis < jOptInt) {
                            Context contextLIZ = C11XO.LIZ();
                            String targetFilePath = downloadInfo.getTargetFilePath();
                            if (contextLIZ != null && targetFilePath != null && !TextUtils.isEmpty(targetFilePath)) {
                                try {
                                    File file2 = new File(targetFilePath);
                                    if (file2.exists() && (packageArchiveInfo = contextLIZ.getPackageManager().getPackageArchiveInfo(file2.getAbsolutePath(), 0)) != null) {
                                        String strLJ = C11ZL.LJ(packageArchiveInfo);
                                        int i2 = packageArchiveInfo.versionCode;
                                        try {
                                            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(contextLIZ.getPackageManager(), strLJ, 0);
                                            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && i2 <= packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                                                LIZLLL(file);
                                            }
                                        } catch (PackageManager.NameNotFoundException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "isapkins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                                        }
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ut.ToolUtils", "isapkins3", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                            }
                        } else {
                            LIZLLL(file);
                        }
                    }
                }
            }
        }
    }

    public static void LIZ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) != null) {
            try {
                LJ(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.opt.ClearSpaceUtil", "clearAppCacheDir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZLLL(File file) throws IOException {
        FileOutputStream fileOutputStream;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(ProfileManager.VERSION.getBytes());
                    fileOutputStream.close();
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.opt.ClearSpaceUtil", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.opt.ClearSpaceUtil", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Throwable th) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.g.do.add1.opt.ClearSpaceUtil", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th2) {
            throw th2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void LJ(String str) {
        String strRelease;
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str2 : list) {
            if (str2 != null) {
                String str3 = File.separator;
                if (str.endsWith(str3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str2);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(str3);
                    sb2.append(str2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                File file2 = new File(strRelease);
                if (file2.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                if (file2.isDirectory()) {
                    LJ(strRelease);
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
