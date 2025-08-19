package X;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.activity.OpenSchemaHostStackRelayActivity;
import com.minigame.merge.miniapp.activity.OpenSchemaRelayActivity;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapphost.placeholder.MiniGameActivity0;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0J8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491450J8y {
    public static final String[] LIZ;

    static {
        String[] strArr = new String[1];
        String name = MiniGameActivity0.class.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf >= 0) {
            name = name.substring(0, iLastIndexOf);
        }
        strArr[0] = name;
        LIZ = strArr;
    }

    public static void LIZ(Activity activity) {
        if (activity == null) {
            return;
        }
        activity.overridePendingTransition(R.anim.minigame_microapp_i_slide_no_special_over_23, R.anim.minigame_microapp_i_slide_no_special_over_23);
    }

    public static void LJIIIIZZ(Activity activity) {
        if (activity != null && (activity.getWindow().getAttributes().flags & 1024) != 1024) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), 2822);
        }
    }

    public static List<ActivityManager.AppTask> LIZIZ(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                return activityManager.getAppTasks();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.act52", "getAppTasks", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ActivityUtil", e);
            return null;
        }
    }

    public static void LIZJ(Activity activity) {
        if (activity == null) {
            return;
        }
        if (activity.getWindowManager().getDefaultDisplay().getRotation() == 3) {
            activity.overridePendingTransition(R.anim.__res_0x7f010434, R.anim.__res_0x7f010436);
        } else {
            activity.overridePendingTransition(R.anim.__res_0x7f010433, R.anim.__res_0x7f010435);
        }
    }

    public static boolean LIZLLL(Activity activity) {
        Class<?> cls = activity.getClass();
        List<ActivityManager.AppTask> listLIZIZ = LIZIZ(activity);
        boolean zEquals = true;
        zEquals = true;
        zEquals = true;
        zEquals = true;
        if (listLIZIZ != null && listLIZIZ.size() > 0) {
            try {
                Iterator<ActivityManager.AppTask> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    ComponentName componentName = it.next().getTaskInfo().topActivity;
                    if (componentName != null) {
                        zEquals = TextUtils.equals(componentName.getClassName(), cls.getName());
                        return zEquals;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.act52", "checkActivityAtStackTopOver23", "java/lang/Exception", ProfileManager.VERSION);
                Object[] objArr = new Object[2];
                objArr[0] = "tryJumpMiniApp checkTopActivity";
                objArr[zEquals ? 1 : 0] = e;
                AppBrandLogger.e("ActivityUtil", objArr);
            }
        }
        return zEquals;
    }

    public static boolean LJ(Activity activity) {
        List<ActivityManager.AppTask> listLIZIZ = LIZIZ(activity);
        if (listLIZIZ != null && listLIZIZ.size() > 0) {
            try {
                Iterator<ActivityManager.AppTask> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
                    if (taskInfo.id == activity.getTaskId()) {
                        if (taskInfo.numActivities != 1) {
                            return false;
                        }
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.act52", "isTaskSingleActivity", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("ActivityUtil", "tryJumpMiniApp checkTopActivity", e);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c A[PHI: r10
      0x009c: PHI (r10v1 android.app.ActivityManager$AppTask) = 
      (r10v0 android.app.ActivityManager$AppTask)
      (r10v0 android.app.ActivityManager$AppTask)
      (r10v3 android.app.ActivityManager$AppTask)
      (r10v0 android.app.ActivityManager$AppTask)
     binds: [B:7:0x0021, B:9:0x0027, B:35:0x009b, B:29:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(android.app.Activity r13) {
        /*
            r9 = 2
            java.lang.Object[] r1 = new java.lang.Object[r9]
            r7 = 0
            java.lang.String r0 = "moveHostActivityTaskToFront activity:"
            r1[r7] = r0
            r3 = 1
            r1[r3] = r13
            java.lang.String r6 = "ActivityUtil"
            com.tt.miniapphost.AppBrandLogger.d(r6, r1)
            if (r13 != 0) goto L1c
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "moveHostActivityTaskToFront activity == null"
            r1[r7] = r0
            com.tt.miniapphost.AppBrandLogger.e(r6, r1)
            return
        L1c:
            java.util.List r1 = LIZIZ(r13)
            r10 = 0
            if (r1 == 0) goto L9c
            int r0 = r1.size()
            if (r0 <= 0) goto L9c
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Exception -> L81
            r8.<init>()     // Catch: java.lang.Exception -> L81
            java.util.Iterator r12 = r1.iterator()     // Catch: java.lang.Exception -> L81
        L32:
            boolean r0 = r12.hasNext()     // Catch: java.lang.Exception -> L81
            if (r0 == 0) goto L67
            java.lang.Object r11 = r12.next()     // Catch: java.lang.Exception -> L81
            android.app.ActivityManager$AppTask r11 = (android.app.ActivityManager.AppTask) r11     // Catch: java.lang.Exception -> L81
            if (r11 == 0) goto L32
            android.app.ActivityManager$RecentTaskInfo r0 = r11.getTaskInfo()     // Catch: java.lang.Exception -> L81
            android.content.Intent r0 = r0.baseIntent     // Catch: java.lang.Exception -> L81
            android.content.ComponentName r0 = r0.getComponent()     // Catch: java.lang.Exception -> L81
            if (r0 == 0) goto L32
            java.lang.String r5 = r0.getClassName()     // Catch: java.lang.Exception -> L81
            if (r5 == 0) goto L32
            java.lang.String[] r4 = X.C491450J8y.LIZ     // Catch: java.lang.Exception -> L81
            int r2 = r4.length     // Catch: java.lang.Exception -> L81
            r1 = 0
        L56:
            if (r1 >= r2) goto L63
            r0 = r4[r1]     // Catch: java.lang.Exception -> L81
            boolean r0 = r5.startsWith(r0)     // Catch: java.lang.Exception -> L81
            if (r0 != 0) goto L32
            int r1 = r1 + 1
            goto L56
        L63:
            r8.add(r11)     // Catch: java.lang.Exception -> L81
            goto L32
        L67:
            int r0 = r8.size()     // Catch: java.lang.Exception -> L81
            if (r0 != r3) goto L7d
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Exception -> L81
            android.app.ActivityManager$AppTask r8 = (android.app.ActivityManager.AppTask) r8     // Catch: java.lang.Exception -> L81
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "getMatchAppTask"
            r1[r7] = r0     // Catch: java.lang.Exception -> L84
            com.tt.miniapphost.AppBrandLogger.d(r6, r1)     // Catch: java.lang.Exception -> L84
            goto L9b
        L7d:
            if (r0 <= r3) goto L9c
            r1 = 1
            goto L9d
        L81:
            r5 = move-exception
            r8 = r10
            goto L85
        L84:
            r5 = move-exception
        L85:
            java.lang.String r4 = "c.mi.me.m.uti.act52"
            java.lang.String r2 = "moveHostActivityTaskToFront"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
            java.lang.Object[] r1 = new java.lang.Object[r9]
            java.lang.String r0 = "moveHostActivityTaskToFront checkMatchTask"
            r1[r7] = r0
            r1[r3] = r5
            com.tt.miniapphost.AppBrandLogger.e(r6, r1)
        L9b:
            r10 = r8
        L9c:
            r1 = 0
        L9d:
            boolean r0 = LJII(r13, r10)
            if (r0 != 0) goto Lc7
            if (r1 != 0) goto Lc7
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "launchMoveHostFrontActivity"
            r1[r7] = r0
            com.tt.miniapphost.AppBrandLogger.i(r6, r1)
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.minigame.merge.miniapp.activity.MoveHostFrontActivity> r0 = com.minigame.merge.miniapp.activity.MoveHostFrontActivity.class
            r1.<init>(r13, r0)
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r1.addFlags(r0)
            r0 = 1073741824(0x40000000, float:2.0)
            r1.addFlags(r0)
            java.lang.String r0 = "MoveActivityToFrontSilent"
            r1.putExtra(r0, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r13, r1)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C491450J8y.LJFF(android.app.Activity):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(android.content.Context r10, android.app.ActivityManager.AppTask r11) {
        /*
            r9 = 0
            if (r11 != 0) goto L4
            return r9
        L4:
            java.lang.String r0 = "activity"
            java.lang.Object r1 = r10.getSystemService(r0)
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1
            java.lang.String r6 = "ActivityUtil"
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L46
            android.app.ActivityManager$RecentTaskInfo r2 = r11.getTaskInfo()     // Catch: java.lang.Throwable -> L2c
            int r0 = r2.id     // Catch: java.lang.Throwable -> L2c
            r1.moveTaskToFront(r0, r7)     // Catch: java.lang.Throwable -> L2c
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = "activityManager.moveTaskToFront recentTaskInfo.baseIntent:"
            r1[r9] = r0     // Catch: java.lang.Throwable -> L29
            android.content.Intent r0 = r2.baseIntent     // Catch: java.lang.Throwable -> L29
            r1[r8] = r0     // Catch: java.lang.Throwable -> L29
            com.tt.miniapphost.AppBrandLogger.i(r6, r1)     // Catch: java.lang.Throwable -> L29
            return r8
        L29:
            r5 = move-exception
            r4 = 1
            goto L2e
        L2c:
            r5 = move-exception
            r4 = 0
        L2e:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.mi.me.m.uti.act52"
            java.lang.String r0 = "moveTargetTaskToFront"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = "activityManager.moveTaskToFront"
            r1[r9] = r0
            r1[r8] = r5
            com.tt.miniapphost.AppBrandLogger.e(r6, r1)
            if (r4 != 0) goto L54
        L46:
            r11.moveToFront()
            java.lang.Object[] r1 = new java.lang.Object[r7]
            java.lang.String r0 = "matchAppTask.moveToFront targetAppTask:"
            r1[r9] = r0
            r1[r8] = r11
            com.tt.miniapphost.AppBrandLogger.i(r6, r1)
        L54:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C491450J8y.LJII(android.content.Context, android.app.ActivityManager$AppTask):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(android.app.Activity r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C491450J8y.LJI(android.app.Activity, java.lang.String):boolean");
    }

    public static void LJIIJ(final Activity activity, int i, final Intent intent) {
        Bitmap bitmap;
        if (i <= 0) {
            i = C491500J9d.LJIIIIZZ(activity);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= 10) {
                break;
            }
            synchronized (C491500J9d.LIZIZ) {
                SparseArray<WeakReference<Bitmap>> sparseArray = C491500J9d.LIZLLL;
                WeakReference<Bitmap> weakReference = sparseArray.get(i);
                if (weakReference != null) {
                    bitmap = weakReference.get();
                    AppBrandLogger.d("SnapshotManager", "gotPreloadSnapshot activity");
                    sparseArray.remove(i);
                } else {
                    bitmap = null;
                }
            }
            if (bitmap != null) {
                AppBrandLogger.i("ActivityUtil", "hasPreloadSnapshot");
                File fileLJIIIZ = C491500J9d.LJIIIZ(activity, C491500J9d.LIZIZ(bitmap));
                if (fileLJIIIZ != null) {
                    intent.putExtra("ss_file_path", fileLJIIIZ.getAbsolutePath());
                }
            } else {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.act52", "startOpenSchemaActivityWithWaitSnapshot", "java/lang/InterruptedException", ProfileManager.VERSION);
                    AppBrandLogger.e("ActivityUtil", "startOpenSchemaActivityWithSnapshot", e);
                }
                i2++;
            }
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0J90
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                C491450J8y.LIZ(activity);
            }
        }, true);
    }

    public static void LJIIIZ(final BdpAppContext bdpAppContext, final Activity activity, String str, C490470J5e c490470J5e) {
        final int iLJIIIIZZ;
        final Intent intent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startOpenSchemaActivity schema= ");
        sb.append(str);
        boolean z = false;
        AppBrandLogger.i("ActivityUtil", StringBuilderCache.release(sb));
        if (c490470J5e == null) {
            c490470J5e = C490470J5e.LJFF;
        }
        ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).setOpenedSchema(true);
        String str2 = c490470J5e.LIZJ;
        String strLJIIIZ = C485420Iu1.LJIIIZ("", GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.LAUNCH_FLAG);
        if (TextUtils.isEmpty(str2)) {
            str2 = strLJIIIZ;
        }
        if ("currentTask".equalsIgnoreCase(str2)) {
            intent = new Intent(activity, (Class<?>) OpenSchemaRelayActivity.class);
            iLJIIIIZZ = 0;
        } else {
            iLJIIIIZZ = C491500J9d.LJIIIIZZ(activity);
            intent = new Intent(activity, (Class<?>) OpenSchemaHostStackRelayActivity.class);
            intent.addFlags(268435456);
            z = true;
        }
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        intent.putExtra("schema", str);
        intent.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, activity.getClass().getName());
        intent.putExtra("ignore_multi_jump", c490470J5e.LIZIZ);
        intent.putExtra("from_app_id", appInfo.getAppId());
        intent.putExtra("from_unique_id", bdpAppContext.getUniqueId());
        intent.putExtra("from_app_name", bdpAppContext.getAppInfo().getAppName());
        intent.putExtra("from_app_icon", bdpAppContext.getAppInfo().getIcon());
        if (activity instanceof ActivityC489520J1n) {
            intent.putExtra("is_from_app_in_host_stack", ((ActivityC489520J1n) activity).isInHostStack());
        }
        intent.putExtra("is_game", appInfo.isGame());
        intent.putExtra("is_landScape", appInfo.isLandScape());
        intent.putExtra("launch_flag", str2);
        intent.putExtra("delay_time", c490470J5e.LIZLLL);
        intent.putExtra("need_turn_to_portrait", c490470J5e.LJ);
        BdpPool.runOnMain(new Runnable() { // from class: X.0J7d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsBdpTitleBar topTitleBar = ((BdpTitleBarService) bdpAppContext.getService(BdpTitleBarService.class)).getTopTitleBar();
                if (topTitleBar != null) {
                    intent.putExtra("status_bar_use_dark_resource", topTitleBar.isLightBackground());
                }
            }
        });
        if (z && c490470J5e.LIZ) {
            C0J9U.LJFF(new Runnable() { // from class: X.0J91
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C491450J8y.LJIIJ(activity, iLJIIIIZZ, intent);
                }
            }, ThreadPools.defaults(), true);
        } else {
            C0J9U.LIZLLL(new Runnable() { // from class: X.0J8z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                    C491450J8y.LIZ(activity);
                }
            }, true);
        }
    }
}
