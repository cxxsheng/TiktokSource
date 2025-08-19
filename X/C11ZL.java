package X;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11ZL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZL {
    public static final Object[] LIZ = new Object[0];
    public static final Object[] LIZIZ = new Object[73];
    public static PackageInfo LIZJ;
    public static PackageManager LIZLLL;

    public static long LIZIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104021, statFs)) {
            return statFs.getTotalBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104021, statFs, objArr)) {
            return statFs.getTotalBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1351048475);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long totalBytes = statFs.getTotalBytes();
        heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, Long.valueOf(totalBytes), extraInfo, true);
        return totalBytes;
    }

    public static String LIZJ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-439216368);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static long LIZLLL(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-774839120);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static String LJ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1292715931);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static List LJFF(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(20);
        }
        Object[] objArr = {20};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(20);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(161054560);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(20);
    }

    public static String LJI(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(161054560);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static List LJII(PackageManager packageManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        Object[] objArr = {intent, Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(1741510985);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
    }

    public static List LJIIIIZZ(ActivityManager activityManager, int i) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(306204359);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(i);
    }

    public static boolean LJJIII() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return true;
        }
        return false;
    }

    public static long LJIILL() {
        try {
            return LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C11XO.LIZ()), 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "getExternalAvailableSpaceBytes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }

    public static long LJIJI() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static boolean LIZ() {
        if (C11ZP.LIZJ()) {
            if (!C11ZP.LIZ("android.permission.READ_MEDIA_IMAGES") && !C11ZP.LIZ("android.permission.READ_MEDIA_AUDIO") && !C11ZP.LIZ("android.permission.READ_MEDIA_VIDEO")) {
                return false;
            }
            return true;
        }
        return C11ZP.LIZ("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static void LJJIIJZLJL() {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19564011Zj interfaceC19564011Zj = (InterfaceC19564011Zj) C19565611Zz.LIZIZ(InterfaceC19564011Zj.class);
        if (interfaceC19564011Zj != null) {
            try {
                if (!interfaceC19564011Zj.hasPermissions(C11XO.LIZ(), Arrays.asList("android.permission.REORDER_TASKS"))) {
                    ActivityManager activityManager = (ActivityManager) C11XO.LIZ().getSystemService("activity");
                    for (ActivityManager.RunningTaskInfo runningTaskInfo : LJFF(activityManager)) {
                        if (C11XO.LIZ().getPackageName().equals(LJI(runningTaskInfo.topActivity))) {
                            activityManager.moveTaskToFront(runningTaskInfo.id, 1);
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "tryMoveAppToFront", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean LJJIIZ() {
        ApplicationInfo applicationInfo;
        try {
            if (LIZLLL == null) {
                LIZLLL = C11XO.LIZ().getPackageManager();
            }
            if (LIZJ == null) {
                LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(LIZLLL, C11XO.LIZ().getPackageName(), 0);
            }
            PackageInfo packageInfo = LIZJ;
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                if (applicationInfo.targetSdkVersion < 30) {
                    return false;
                }
                return true;
            }
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIILLIIL(null, "bdal_get_application_info_failed", null);
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "whetherNeedOptScopedStoragePermission", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LJJIIZI() {
        ActivityManager activityManager = (ActivityManager) C11XO.LIZ().getSystemService("activity");
        PackageManager packageManager = C11XO.LIZ().getPackageManager();
        List listLJIIIIZZ = LJIIIIZZ(activityManager, 1);
        if (listLJIIIIZZ != null) {
            try {
                if (listLJIIIIZZ.size() > 0) {
                    Iterator it = LJIIIIZZ(activityManager, ((ActivityManager.RunningTaskInfo) listLJIIIIZZ.get(0)).numActivities).iterator();
                    while (it.hasNext()) {
                        if (packageManager.getActivityInfo(((ActivityManager.RunningTaskInfo) it.next()).topActivity, 128).launchMode == 2) {
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "whetherTopActivitySingleTask", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static JSONObject LJIIIZ(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        C11UP.LIZ(jSONObject, jSONObject2);
        return jSONObject2;
    }

    public static boolean LJJIFFI(C11UI c11ui) {
        if (c11ui == null) {
            return false;
        }
        if (LJIILLIIL(c11ui.LJJI, c11ui.LJFF, c11ui.LJJIFFI).LIZ != 1) {
            return false;
        }
        return true;
    }

    public static boolean LJJII(C11XA c11xa) {
        if (c11xa == null) {
            return false;
        }
        C11UI c11ui = c11xa.LIZ;
        if (LJIILLIIL(c11ui.LJJI, c11ui.LJFF, c11ui.LJJIFFI).LIZ != 1) {
            return false;
        }
        return true;
    }

    public static PackageInfo LJIIJJI(C11XA c11xa) {
        DownloadInfo downloadInfo;
        if (c11xa == null || (downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF)) == null) {
            return null;
        }
        try {
            return AppDownloadUtils.parseApkFile(C11XO.LIZ(), downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.ut.ToolUtils", "getApkFilePackageInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static long LJIJJ(File file) {
        long jLIZIZ = -1;
        if (file == null) {
            return -1L;
        }
        try {
            jLIZIZ = LIZIZ(new StatFs(file.getAbsolutePath()));
            return jLIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.ut.ToolUtils", "getTotalSpaceBytes", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jLIZIZ;
        }
    }

    public static String LJIIZILJ(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (j >= 1073741824) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j / 1073741824);
            sb.append("G");
            return StringBuilderCache.release(sb);
        }
        if (j >= Config.DEFAULT_MAX_FILE_LENGTH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j / Config.DEFAULT_MAX_FILE_LENGTH);
            sb2.append("M");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(decimalFormat.format(j / 1048576.0f));
        sb3.append("M");
        return StringBuilderCache.release(sb3);
    }

    public static boolean LJIL(String str) {
        File file;
        long jLIZ;
        Context contextLIZ = C11XO.LIZ();
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (TextUtils.isEmpty(str) || !LJJI(contextLIZ, str)) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29 && contextLIZ.getApplicationInfo().targetSdkVersion >= 29 && c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("get_ext_dir_mode") == 1) {
                file = LJIILJJIL(contextLIZ, str);
            } else {
                String path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("android/data/");
                sb.append(str);
                file = new File(path, StringBuilderCache.release(sb));
            }
            if (!file.exists()) {
                return false;
            }
            if (!file.exists()) {
                jLIZ = 0;
            } else {
                jLIZ = C02RE.LIZ(file, file.lastModified(), 0);
            }
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(contextLIZ.getPackageManager(), str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                if (LIZLLL(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo) < jLIZ) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "isAppActivatedByPKG", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }

    public static JSONObject LJIILIIL(C11XA c11xa) throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (c11xa == null) {
            return jSONObject;
        }
        try {
            C11UP.LIZ(c11xa.LIZ.LJIIIZ, jSONObject);
            C11UP.LIZ(c11xa.LIZIZ.LJIILIIL, jSONObject);
            jSONObject.putOpt("ttdownloader", 1);
            jSONObject.putOpt("download_url", c11xa.LIZ.LJIIJ);
            jSONObject.putOpt(Constants.PACKAGE_NAME, c11xa.LIZ.LJFF);
            jSONObject.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("rom_name", RomUtils.getName());
            jSONObject.putOpt("rom_version", RomUtils.getVersion());
            int i3 = 5;
            if (c11xa.LIZJ.LIZIZ == 4) {
                i = 5;
            } else {
                i = c11xa.LIZ.LJJJIL;
            }
            jSONObject.putOpt("funnel_type", Integer.valueOf(i));
            jSONObject.putOpt("os", RomUtils.getOs());
            jSONObject.putOpt("call_scene", Integer.valueOf(c11xa.LIZ.LJJIJIL));
            jSONObject.putOpt("download_scene", Integer.valueOf(c11xa.LIZIZ.LJIIIIZZ));
            jSONObject.putOpt("download_mode", Integer.valueOf(c11xa.LIZJ.LIZIZ));
            if (c11pa != null && c11pa.getTTDownloaderAdSettings().length() > 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("settings_enable", Integer.valueOf(i2));
            C11XB.LJ(jSONObject);
            C11XB.LIZLLL(c11xa, jSONObject);
            if (c11xa.LIZJ.LIZIZ != 4) {
                i3 = c11xa.LIZ.LJJJIL;
            }
            if (i3 == 2) {
                C11XB.LJIIL(jSONObject);
            }
            if (RomUtils.isHarmony()) {
                C11XB.LJIIIZ(jSONObject);
            } else {
                C11XB.LJIILJJIL(jSONObject);
            }
            if (RomUtils.isMiui()) {
                C11XB.LJIIJJI(jSONObject);
            }
            c11xa.LIZIZ();
            C11XB.LIZJ(c11xa, jSONObject);
            if (c11xa.LIZIZ.LJIIIIZZ == 0) {
                C11XB.LJIIIIZZ(c11xa, jSONObject);
            }
            C11XB.LJII(jSONObject);
            if (C11X4.LJIILIIL(c11xa).optInt("disable_tag_and_refer_in_ad_extra_data", 0) == 1) {
                jSONObject.remove("tag");
                jSONObject.remove("refer");
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "gbasj", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "getBaseJson");
        }
        return jSONObject;
    }

    public static long LJIIL(File file, long j) {
        if (file == null) {
            return j;
        }
        try {
            j = DownloadUtils.getAvailableSpaceBytes(file.getAbsolutePath());
            return j;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "getAvailableSpaceBytes", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return j;
        }
    }

    public static String LJIJ(C11XA c11xa, String str) {
        JSONObject jSONObject = c11xa.LIZ.LJIIIZ;
        if (jSONObject != null) {
            return C11UP.LIZIZ(str, c11xa.LIZIZ.LIZ, jSONObject.optString("tag"), "embeded_ad");
        }
        return C11UP.LIZIZ(str, c11xa.LIZIZ.LIZ, "embeded_ad");
    }

    public static int LJIJJLI(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
                }
                return -1;
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "gvecod", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static File LJIILJJIL(Context context, String str) {
        String parent = null;
        File parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getParentFile();
        if (parentFile != null) {
            parent = parentFile.getParent();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(parent);
        sb.append(File.separator);
        sb.append(str);
        File file = new File(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getExtDir: file.toString()-->");
        sb2.append(file.toString());
        Logger.d("ToolUtils", StringBuilderCache.release(sb2));
        return file;
    }

    public static boolean LJJI(Context context, String str) {
        boolean z;
        boolean z2;
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (context == null) {
            context = C11XO.LIZ();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) != null) {
            z = true;
        } else {
            z = false;
        }
        if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("fix_app_installed_check", 1) == 1) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 != z) {
                    try {
                        C1303280juV.LIZ.getClass();
                        C19555011Vx.LJ(false, true, "app installed incorrect");
                        return z2;
                    } catch (Exception e2) {
                        e = e2;
                        z = z2;
                        CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
                        C1303280juV.LIZ.monitorException(true, false, e, e.getMessage());
                        return z;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        return z;
    }

    public static void LJJIIJ(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject != null && !TextUtils.isEmpty(str)) {
            try {
                jSONObject.putOpt(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "safpu", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static JSONObject LJIIJ(C11Z1 c11z1, C11Z4 c11z4, C11UM c11um) {
        JSONObject jSONObject = new JSONObject();
        if (c11um instanceof C11UI) {
            jSONObject = C11UP.LIZLLL(jSONObject, ((C11UI) c11um).LIZIZ());
        }
        if (c11z1 instanceof C11XE) {
            jSONObject = C11UP.LIZLLL(jSONObject, ((C11XE) c11z1).LIZJ());
        }
        if (c11z4 instanceof C11XF) {
            return C11UP.LIZLLL(jSONObject, ((C11XF) c11z4).LIZ());
        }
        return jSONObject;
    }

    public static C19563311Zc LJIILLIIL(int i, String str, String str2) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        C19563311Zc c19563311Zc = new C19563311Zc();
        if (TextUtils.isEmpty(str)) {
            return c19563311Zc;
        }
        try {
            if (LIZLLL == null) {
                LIZLLL = C11XO.LIZ().getPackageManager();
            }
            if (LJJI(C11XO.LIZ(), str) && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(LIZLLL, str, 0)) != null) {
                int i2 = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
                c19563311Zc.LIZIZ = i2;
                c19563311Zc.LIZ = 1;
                if (!LJJ(i2, i, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, str2)) {
                    c19563311Zc.LIZ = 2;
                    return c19563311Zc;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "getInstalledAppInfo", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return c19563311Zc;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ut.ToolUtils", "getInstalledAppInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return c19563311Zc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r2 >= r4.length) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        if (java.lang.Integer.parseInt(r4[r2]) > 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
    
        r2 = r2 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJ(int r8, int r9, java.lang.String r10, java.lang.String r11) {
        /*
            r7 = 1
            if (r9 != 0) goto La
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 == 0) goto Lf
            return r7
        La:
            if (r9 <= 0) goto Lf
            if (r8 < r9) goto Lf
            return r7
        Lf:
            java.lang.String r1 = "\\."
            r6 = 0
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L73
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L73
            boolean r0 = r10.equals(r11)     // Catch: java.lang.Exception -> L67
            if (r0 != 0) goto L66
            java.lang.String[] r5 = r10.split(r1)     // Catch: java.lang.Exception -> L67
            java.lang.String[] r4 = r11.split(r1)     // Catch: java.lang.Exception -> L67
            int r1 = r5.length     // Catch: java.lang.Exception -> L67
            int r0 = r4.length     // Catch: java.lang.Exception -> L67
            int r3 = java.lang.Math.min(r1, r0)     // Catch: java.lang.Exception -> L67
            r2 = 0
        L33:
            if (r2 >= r3) goto L47
            r0 = r5[r2]     // Catch: java.lang.Exception -> L67
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L67
            r0 = r4[r2]     // Catch: java.lang.Exception -> L67
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L67
            int r1 = r1 - r0
            if (r1 != 0) goto L64
            int r2 = r2 + 1
            goto L33
        L47:
            r1 = r2
        L48:
            int r0 = r5.length     // Catch: java.lang.Exception -> L67
            if (r1 >= r0) goto L56
            r0 = r5[r1]     // Catch: java.lang.Exception -> L67
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L67
            if (r0 > 0) goto L66
            int r1 = r1 + 1
            goto L48
        L56:
            int r0 = r4.length     // Catch: java.lang.Exception -> L67
            if (r2 >= r0) goto L66
            r0 = r4[r2]     // Catch: java.lang.Exception -> L67
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L67
            if (r0 > 0) goto L73
            int r2 = r2 + 1
            goto L56
        L64:
            if (r1 <= 0) goto L73
        L66:
            return r7
        L67:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.do.ut.ToolUtils"
            java.lang.String r2 = "com13ve"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L73:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11ZL.LJJ(int, int, java.lang.String, java.lang.String):boolean");
    }
}
