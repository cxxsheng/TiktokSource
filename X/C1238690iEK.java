package X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.lego.landing.LandingPageLaunchActivityFinder;
import com.ss.android.ugc.aweme.lego.utils.AppMessageUtils;
import com.ss.android.ugc.aweme.legoImp.task.SmartRoutePreloadTask;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0iEK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238690iEK extends LandingPageLaunchActivityFinder {
    public static String LIZ;

    @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder
    public final int findBefore(Intent intent) {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.lego.landing.LandingPageFinder
    public final int find(Intent intent) {
        String str;
        ResolveInfo resolveInfoResolveActivity;
        ActivityInfo activityInfo;
        ComponentName component = intent.getComponent();
        int i = 0;
        if (component == null) {
            return 0;
        }
        String className = component.getClassName();
        LIZ = AppMessageUtils.getReferrerFromLaunchActivityItem(LandingPageChecker.getInstance().launchActivityItem);
        try {
            Intent intent2 = new Intent("android.intent.action.MAIN");
            intent2.addCategory("android.intent.category.HOME");
            resolveInfoResolveActivity = ApplicationHolder.getApplication().getPackageManager().resolveActivity(intent2, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.lau.lan2.LandingPageMainLaunchFinder", "getLauncherPackageName", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
            str = activityInfo.packageName;
        } else {
            str = null;
        }
        String str2 = LIZ;
        if (str2 != null && str != null) {
            if (str2.equals(str) && ("com.ss.android.ugc.aweme.main.MainActivity".equals(className) || "com.ss.android.ugc.aweme.splash.SplashActivity".equals(className))) {
                LandingPageChecker.getInstance().setIsMainLaunch(true);
                i = 102;
            } else {
                Lego.INSTANCE.commit(new SmartRoutePreloadTask(WorkType.BACKGROUND));
            }
            if (LandingPageChecker.getInstance().firstMessage != null && LandingPageChecker.getInstance().getFirstComponentIntent() != null) {
                ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0iEJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!RouteMonitor.LJJJJLL().LJIJJ()) {
                            return;
                        }
                        if (C1238690iEK.LIZ == null) {
                            C1238690iEK.LIZ = AppMessageUtils.getReferrerFromLaunchActivityItem(LandingPageChecker.getInstance().launchActivityItem);
                        }
                        ActivityInfo activityInfoFromLaunchActivityItem = AppMessageUtils.getActivityInfoFromLaunchActivityItem(LandingPageChecker.getInstance().launchActivityItem);
                        if (C1238690iEK.LIZ != null && activityInfoFromLaunchActivityItem != null) {
                            RouteMonitor.LJJJJLL().LJJIJIIJIL(LandingPageChecker.getInstance().getFirstComponentIntent(), activityInfoFromLaunchActivityItem.name, C1238690iEK.LIZ);
                        }
                    }
                });
            }
        }
        return i;
    }
}
