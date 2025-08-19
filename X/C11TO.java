package X;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.format.Formatter;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.download.FileCacheCleanDialog;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GameResItem;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.PushInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.order.preres.GGameResItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11TO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TO {
    public static final C11TO LIZ = new C11TO();
    public static NotificationManager LIZIZ;
    public static C19545211Sd LIZJ;
    public static long LIZLLL;

    public static void LIZIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    static {
        HostProxy.getHostService().getHostAppService().registerLiveLifeCycleListener(new InterfaceC2252571CzM() { // from class: X.11TF
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.InterfaceC2252571CzM
            public final void LJ(boolean z, boolean z2) throws JSONException {
                String str;
                if (C11TG.LIZ.getValue().LIZJ() && !z && !z2 && C11TO.LIZJ != null) {
                    C11TO.LIZ.getClass();
                    Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                    C19545211Sd c19545211Sd = C11TO.LIZJ;
                    if (c19545211Sd != null) {
                        str = c19545211Sd.LJJLIIIJJIZ;
                    } else {
                        str = null;
                    }
                    if (C1278770jGy.LIZJ(appContext, str)) {
                        C11TO.LIZJ = null;
                        return;
                    }
                    C19545211Sd c19545211Sd2 = C11TO.LIZJ;
                    Intrinsics.checkNotNull(c19545211Sd2);
                    if (!C11TO.LIZLLL(c19545211Sd2.LJLJJLL.LIZIZ, Boolean.TRUE)) {
                        C11TO.LJII();
                        C19545211Sd c19545211Sd3 = C11TO.LIZJ;
                        Intrinsics.checkNotNull(c19545211Sd3);
                        C11TO.LJI(c19545211Sd3, true);
                    }
                    C11TO.LIZJ = null;
                }
            }
        });
    }

    public static void LJII() {
        Activity activityLIZLLL;
        if (C11TG.LIZ.getValue().LIZJ() && (activityLIZLLL = C19596811f1.LIZLLL()) != null) {
            HostProxy.getHostService().getHostAppService().startFileCacheClean(activityLIZLLL);
        }
    }

    public static String LIZJ(long j) {
        String fileSize = Formatter.formatFileSize(HostProxy.getHostService().getHostContext().getAppContext(), j);
        Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
        return StringsKt__StringsJVMKt.replace$default(fileSize, " ", "", false, 4, (Object) null);
    }

    public static void LIZ(C19545211Sd downloadInfo) {
        String string;
        GGameResItem gGameResItem;
        String string2;
        GameResItem gameResItem;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        if (!C11TG.LIZ.getValue().LIZJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkStorage: 游戏大小----");
        sb.append(LIZJ(downloadInfo.LJLJJLL.LIZIZ));
        LIZIZ(StringBuilderCache.release(sb));
        if (!LIZLLL(downloadInfo.LJLJJLL.LIZIZ, Boolean.FALSE)) {
            LJII();
            if (C11PK.LIZ()) {
                try {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_order_game_online", 0);
                    Map<String, ?> all = sharedPreferences.getAll();
                    if (all != null && !all.isEmpty()) {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            Object value = entry.getValue();
                            if (value != null && (string2 = value.toString()) != null && (gameResItem = (GameResItem) new Gson().fromJson(string2, GameResItem.class)) != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("上架时间：");
                                sb2.append(gameResItem.getShelvedTime());
                                sb2.append(" 当前时间：");
                                sb2.append(System.currentTimeMillis());
                                C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb2));
                                if (gameResItem.getShelvedTime() > 0 && System.currentTimeMillis() - (gameResItem.getShelvedTime() * 1000) > 604800000) {
                                    C11LO.LIZ("GPreDownloadRes", "资源超过游戏上线的7天，下载游戏时空间不足，进行下载任务的清理");
                                    if (C19535711Om.LJ(gameResItem)) {
                                        C19535711Om.LIZLLL(gameResItem, false);
                                        sharedPreferences.edit().remove(entry.getKey()).apply();
                                    }
                                }
                            }
                        }
                        return;
                    }
                    C11LO.LIZ("GPreDownloadRes", "startCheckResValid return empty");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.gameresource.pre30.gpr", "chgares4exp1andcle1", "java/lang/Exception", ProfileManager.VERSION);
                    C11LO.LIZIZ("GPreDownloadRes", "资源超过游戏上线的7天，下载游戏时空间不足，进行下载任务的清理", e);
                    return;
                }
            }
            GameCenterBase.LJIIIIZZ().getClass();
            try {
                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_order_game_online", 0);
                Map<String, ?> all2 = sharedPreferences2.getAll();
                if (all2 != null && !all2.isEmpty()) {
                    for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                        Object value2 = entry2.getValue();
                        if (value2 != null && (string = value2.toString()) != null && (gGameResItem = (GGameResItem) new Gson().fromJson(string, GGameResItem.class)) != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("上架时间：");
                            sb3.append(gGameResItem.getShelvedTime());
                            sb3.append(" 当前时间：");
                            sb3.append(System.currentTimeMillis());
                            StringBuilderCache.release(sb3);
                            if (gGameResItem.getShelvedTime() > 0 && System.currentTimeMillis() - (gGameResItem.getShelvedTime() * 1000) > 604800000 && C19535611Ol.LJ(gGameResItem)) {
                                C19535611Ol.LIZLLL(gGameResItem, false);
                                sharedPreferences2.edit().remove(entry2.getKey()).apply();
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gam1.ba.ord.pre30.gpr", "chgares4exp1andcle1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static boolean LIZLLL(long j, Boolean bool) {
        double dLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isStorageEnable: 手机剩余空间---");
        sb.append(Formatter.formatFileSize(C19596811f1.LIZLLL(), IOUtils.getAvailableBytes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath())));
        LIZIZ(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            dLIZIZ = C11TG.LIZ.getValue().LIZIZ() - 1;
        } else {
            dLIZIZ = C11TG.LIZ.getValue().LIZIZ();
        }
        if (dLIZIZ * j < IOUtils.getAvailableBytes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath())) {
            return true;
        }
        return false;
    }

    public static void LJI(final C19545211Sd downloadInfo, final boolean z) throws JSONException {
        String strRelease;
        NotificationManager notificationManager;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        C11TG c11tg = C11TG.LIZ;
        if (!c11tg.getValue().LIZJ()) {
            return;
        }
        String string = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "gamecp.SP_FILE_CACHE_CLEAN", 0).getString(downloadInfo.LJJLIIIJLLLLLLLZ, "");
        if (string == null) {
            string = "";
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        if (string.length() > 0) {
            JSONObject jSONObject = new JSONObject(string);
            longRef.element = jSONObject.optLong("click_start_time");
            if (jSONObject.optBoolean("is_clear")) {
                if (c11tg.getValue().LJI() && System.currentTimeMillis() - LIZLLL > 500) {
                    Activity activityLIZLLL = C19596811f1.LIZLLL();
                    if (activityLIZLLL != null) {
                        HostProxy.getHostService().getHostAppService().centerToast(activityLIZLLL, C826900WPd.LJIIJ(R.string.__res_0x7f11354f), 3000);
                    }
                    LIZLLL = System.currentTimeMillis();
                    return;
                }
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showFileCacheCleanTips: DownloadInfo大小---");
        sb.append(LIZJ(downloadInfo.LJLJJLL.LIZIZ));
        sb.append("---点击下载的时间：");
        sb.append(longRef.element);
        sb.append("----isFromInstall: ");
        sb.append(z);
        LIZIZ(StringBuilderCache.release(sb));
        if (System.currentTimeMillis() - longRef.element < c11tg.getValue().LJFF()) {
            final ArrayList arrayList = new ArrayList();
            final Ref.LongRef longRef2 = new Ref.LongRef();
            C19540711Qk.LIZ.LJ(HostProxy.getHostService().getHostContext().getAppContext(), "", new C11N9() { // from class: X.11TM
                @Override // X.C11N9
                public final void LIZ(JSONObject jSONObject2) {
                }

                @Override // X.C11N9
                public final void LIZIZ(List<C19545211Sd> downloadList) throws JSONException {
                    Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                    for (C19545211Sd c19545211Sd : downloadList) {
                        int i = c19545211Sd.LJJZZIII;
                        if (i == 6 || i == 3) {
                            C11TO c11to = C11TO.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("showFileCacheCleanTips: ");
                            sb2.append(C1278770jGy.LIZ(c19545211Sd.LJJJLL));
                            sb2.append(" ---- ");
                            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(HostProxy.getHostService().getHostContext().getAppContext(), "Download"));
                            sb2.append('/');
                            sb2.append(C1278770jGy.LIZ(c19545211Sd.LJJJLL));
                            String strRelease2 = StringBuilderCache.release(sb2);
                            c11to.getClass();
                            C11TO.LIZIZ(strRelease2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(HostProxy.getHostService().getHostContext().getAppContext(), "Download"));
                            sb3.append('/');
                            sb3.append(C1278770jGy.LIZ(c19545211Sd.LJJJLL));
                            File file = new File(StringBuilderCache.release(sb3));
                            if (!file.exists()) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
                                sb4.append("/ByteDownload");
                                file = new File(StringBuilderCache.release(sb4));
                            }
                            if (file.exists()) {
                                if (System.currentTimeMillis() - file.lastModified() > C11TG.LIZ.getValue().LIZ() * 24 * 60 * 60 * 1000) {
                                    arrayList.add(c19545211Sd);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("downloadedList size: ");
                                    sb5.append(arrayList.size());
                                    sb5.append("----data: ");
                                    sb5.append(arrayList);
                                    C11TO.LIZIZ(StringBuilderCache.release(sb5));
                                }
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("sysTime: ");
                                sb6.append(System.currentTimeMillis());
                                sb6.append("----lastModified: ");
                                sb6.append(file.lastModified());
                                sb6.append("----差值: ");
                                sb6.append(System.currentTimeMillis() - file.lastModified());
                                C11TO.LIZIZ(StringBuilderCache.release(sb6));
                                longRef2.element += file.length();
                            }
                        }
                    }
                    C11TO c11to2 = C11TO.LIZ;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("sum: ");
                    long j = longRef2.element;
                    c11to2.getClass();
                    sb7.append(C11TO.LIZJ(j));
                    C11TO.LIZIZ(StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("downloadedList size: ");
                    sb8.append(arrayList.size());
                    sb8.append("----data: ");
                    sb8.append(arrayList);
                    C11TO.LIZIZ(StringBuilderCache.release(sb8));
                    if (!arrayList.isEmpty()) {
                        double dLIZIZ = (downloadInfo.LJLJJLL.LIZIZ * C11TG.LIZ.getValue().LIZIZ()) - IOUtils.getAvailableBytes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                        long j2 = longRef2.element;
                        if (j2 - dLIZIZ > 0.0d) {
                            C11TO.LJFF(1, downloadInfo, j2, arrayList, Boolean.valueOf(z));
                        } else {
                            C11TO.LJFF(2, downloadInfo, j2, arrayList, Boolean.valueOf(z));
                        }
                    } else {
                        C11TO.LJFF(3, downloadInfo, longRef2.element, arrayList, Boolean.valueOf(z));
                    }
                    C11TO.LJ(longRef.element, downloadInfo.LJJLIIIJLLLLLLLZ, true);
                }
            });
            return;
        }
        if (z) {
            return;
        }
        if (C11TX.LIZ()) {
            if (!c11tg.getValue().LIZLLL()) {
                return;
            } else {
                HostProxy.getHostService().getHostAppService().showLocalInnerPush(new PushInfo(C826900WPd.LJIIJ(R.string.__res_0x7f113546), C826900WPd.LJIIJ(R.string.__res_0x7f113545), C826900WPd.LJIIJ(R.string.__res_0x7f113544), downloadInfo.LJJJLIIL, downloadInfo.LJIIJ, downloadInfo.LJJJJZI));
            }
        } else {
            if (!c11tg.getValue().LJ()) {
                return;
            }
            Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createNotificationForHigh: 游戏名---");
            sb2.append(downloadInfo.LJJJJZI);
            LIZIZ(StringBuilderCache.release(sb2));
            if (LIZIZ == null) {
                Object systemService = appContext.getSystemService("notification");
                if (systemService instanceof NotificationManager) {
                    notificationManager = (NotificationManager) systemService;
                } else {
                    notificationManager = null;
                }
                LIZIZ = notificationManager;
            }
            PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(appContext, 0, new Intent("android.settings.INTERNAL_STORAGE_SETTINGS"), 67108864);
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel("gamecp_push_channel", "抖音游戏", 4);
                notificationChannel.setShowBadge(true);
                notificationChannel.enableLights(true);
                notificationChannel.enableVibration(true);
                notificationChannel.setLockscreenVisibility(-1);
                NotificationManager notificationManager2 = LIZIZ;
                if (notificationManager2 != null) {
                    notificationManager2.createNotificationChannel(notificationChannel);
                }
            }
            if (downloadInfo.LJJJJZI.length() > 6) {
                StringBuilder sb3 = StringBuilderCache.get();
                String strSubstring = downloadInfo.LJJJJZI.substring(0, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb3.append(strSubstring);
                sb3.append("...");
                strRelease = StringBuilderCache.release(sb3);
            } else {
                strRelease = downloadInfo.LJJJJZI;
            }
            final NotificationCompat.Builder builder = new NotificationCompat.Builder(appContext, "gamecp_push_channel");
            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113549);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            String str = String.format(strLJIIJ, Arrays.copyOf(new Object[]{strRelease}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            builder.setContentTitle(str);
            builder.setContentText(C826900WPd.LJIIJ(R.string.__res_0x7f113548));
            builder.setAutoCancel(true);
            builder.setNumber(999);
            builder.setSmallIcon(HostProxy.getHostService().getHostContext().getAppIcon());
            builder.setContentIntent(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
            builder.setCategory("msg");
            builder.setVisibility(0);
            if (!NotificationManagerCompat.from(appContext).areNotificationsEnabled() && i >= 33) {
                Activity activityLIZ = C0PLD.LIZ(appContext);
                TokenCert tokenCert = C828650WVw.LIZ;
                C19717611yV c19717611yV = new C19717611yV(activityLIZ);
                c19717611yV.LIZJ = new C0WVV();
                c19717611yV.LIZ(new InterfaceC2273531Ds4() { // from class: X.11TP
                    @Override // X.InterfaceC2273531Ds4
                    public final void LIZ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                    }

                    @Override // X.InterfaceC2273531Ds4
                    public final void LIZJ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        NotificationManager notificationManager3 = C11TO.LIZIZ;
                        if (notificationManager3 != null) {
                            notificationManager3.notify(6000, builder.build());
                        }
                    }
                }, C828650WVw.LIZ, "android.permission.POST_NOTIFICATIONS");
            } else {
                NotificationManager notificationManager3 = LIZIZ;
                if (notificationManager3 != null) {
                    notificationManager3.notify(6000, builder.build());
                }
            }
        }
        LJ(longRef.element, downloadInfo.LJJLIIIJLLLLLLLZ, true);
    }

    public static void LJ(long j, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click_start_time", j);
        jSONObject.put("is_clear", z);
        KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "gamecp.SP_FILE_CACHE_CLEAN", 0).edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
    }

    public static void LJFF(int i, C19545211Sd c19545211Sd, long j, ArrayList arrayList, Boolean bool) {
        Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
        if (topActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FileCacheCleanDialog(topActivity, i, c19545211Sd, j, arrayList, bool));
        }
    }
}
