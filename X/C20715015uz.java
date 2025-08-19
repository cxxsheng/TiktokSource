package X;

import Y.ACListenerS209S0000000_42;
import Y.ACListenerS539S0100000_10;
import android.app.Activity;
import android.app.AppOpsManager;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.ILiveWallPaperService;
import com.bytedance.android.ug.legacy.wallpaper.LiveWallPaperServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20715015uz {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append("fallback.mp4");
        return StringBuilderCache.release(sb);
    }

    public static boolean LJFF() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.uti.UseLiveWallPaperSetting", "gva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (SettingsManager.getInstance().getIntValue("use_live_wallpaper_v2", 0) != 0) {
            return false;
        }
        return true;
    }

    public static String LIZIZ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir);
            sb.append("/LiveWallpaper");
            sb.append("/");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static String LIZLLL() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        if (Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()));
            sb.append(File.separator);
            sb.append("livewalldp");
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = new File(StringBuilderCache.release(sb));
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext());
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
                return "";
            }
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
    }

    public static boolean LJII() {
        Boolean boolValueOf = Boolean.FALSE;
        ILiveWallPaperService iLiveWallPaperServiceLIZLLL = LiveWallPaperServiceImpl.LIZLLL();
        if (iLiveWallPaperServiceLIZLLL != null) {
            boolValueOf = Boolean.valueOf(iLiveWallPaperServiceLIZLLL.LIZ());
        }
        boolean z = false;
        if (boolValueOf.booleanValue()) {
            return false;
        }
        if (RomUtils.isHuaweiRom() && Build.VERSION.SDK_INT >= 26) {
            z = true;
        }
        return !z;
    }

    public static boolean LJ(Aweme aweme) {
        Video video = aweme.getVideo();
        if (video == null) {
            return true;
        }
        int width = video.getWidth();
        int height = video.getHeight();
        if (width == 0 || height == 0 || aweme.getAwemeType() == 2) {
            return true;
        }
        return false;
    }

    public static String LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append("livewallpaper-release");
            sb.append(".apk");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static void LJIIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            File file = new File(str);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.uti.liv97", "remplufi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean LJIILIIL(Activity activity) {
        Object objCreateFailure;
        boolean z;
        String string;
        int i;
        if (activity != null && !activity.isFinishing()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("live_wall_paper_setting_before_check_permission", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "mobWallpaperBeforeCheckPermission", "()V", ProfileManager.VERSION);
            ILiveWallPaperService iLiveWallPaperServiceLIZLLL = LiveWallPaperServiceImpl.LIZLLL();
            if (iLiveWallPaperServiceLIZLLL == null || Boolean.valueOf(iLiveWallPaperServiceLIZLLL.LIZ()).booleanValue()) {
                Boolean boolValueOf = Boolean.valueOf(C442370HGe.LJIIIZ());
                C439870H6o.LIZ.getClass();
                if (C439870H6o.LIZIZ == null) {
                    try {
                        C439870H6o.LIZIZ = C439870H6o.LIZJ();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.rom2.miu4", "initHyperVersion", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    String str = C439870H6o.LIZIZ;
                    if (str == null) {
                        str = "";
                    }
                    C439870H6o.LIZIZ = str;
                }
                Boolean boolValueOf2 = Boolean.valueOf(StringExtKt.isNotNullOrEmpty(C439870H6o.LIZIZ));
                if (boolValueOf.booleanValue() && boolValueOf2.booleanValue()) {
                    C439870H6o.LIZ.getClass();
                    try {
                        Object systemService = activity.getSystemService("appops");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
                        AppOpsManager appOpsManager = (AppOpsManager) systemService;
                        String packageName = activity.getApplicationContext().getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        int i2 = activity.getApplicationInfo().uid;
                        Class<?> cls = appOpsManager.getClass();
                        Class<?> cls2 = Integer.TYPE;
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("checkOpNoThrow", cls2, cls2, String.class), appOpsManager, new Object[]{10045, Integer.valueOf(i2), packageName});
                        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                            string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString();
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, "0")) {
                            i = 1;
                        } else if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        objCreateFailure = Integer.valueOf(i);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.rom2.miu4", "checkLiveWallpaperPermission", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        objCreateFailure = -2;
                    }
                    if (((Number) objCreateFailure).intValue() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!Boolean.valueOf(z).booleanValue()) {
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
                        duxAlertDialogBuilder.title("开启动态壁纸服务");
                        duxAlertDialogBuilder.message("设置动态壁纸，需前往系统设置，为抖音打开「动态壁纸服务」权限");
                        duxAlertDialogBuilder.LJIIIZ("知道了", new ACListenerS209S0000000_42(5));
                        duxAlertDialogBuilder.LJIILJJIL("去设置", new ACListenerS539S0100000_10(activity, 1));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean LJI(Context context, String str) {
        try {
            WallpaperInfo wallpaperInfo = WallpaperManager.getInstance(context).getWallpaperInfo();
            if (wallpaperInfo != null) {
                String packageName = wallpaperInfo.getPackageName();
                if (LJII()) {
                    return C0I89.LIZ.equals(packageName);
                }
                return packageName.equals(str);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.uti.liv97", "islivwalrun1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void LJIIIIZZ(int i, String str) {
        String str2;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("message", str);
        TerminalMonitor.monitorStatusRate("livewall_paper_download", i, eventJsonBuilderNewBuilder.build());
        if (!TextUtils.isEmpty(str)) {
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder2.addValuePair("message", str);
            C1271630j5S.monitorCommonLog("type_livewall_paper_download", "", eventJsonBuilderNewBuilder2.build());
        }
        if (i == 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("live_wall_paper_download_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "monitorWallpaperDownloadResult", "(ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJIIIZ(int i, String str) {
        String str2;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("message", str);
        TerminalMonitor.monitorStatusRate("livewall_paper_setting", i, eventJsonBuilderNewBuilder.build());
        if (!TextUtils.isEmpty(str)) {
            EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder2.addValuePair("message", str);
            C1271630j5S.monitorCommonLog("type_livewallpaper_setting", "", eventJsonBuilderNewBuilder2.build());
        }
        if (i == 0) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("live_wall_paper_setting_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "monitorWallpaperSettingResult", "(ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIL(final android.app.Activity r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20715015uz.LJIIL(android.app.Activity, java.lang.String):boolean");
    }

    public static void LJIIJJI(String str, String str2, boolean z) {
        String str3;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("enter_from", str2);
        MobClick mobClickObtain = MobClick.obtain();
        if (z) {
            str3 = "set_success";
        } else {
            str3 = "set_fail";
        }
        mobClickObtain.setEventName(str3);
        mobClickObtain.setLabelName("wall_paper");
        mobClickObtain.setValue(str);
        mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
    }
}
