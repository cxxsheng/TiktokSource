package X;

import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveSDKSettingManager;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.requesttask.p0.FetchUnifiedSettingRequest;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809930VjA {
    public static Disposable LIZ;

    public static void LJI() {
        ILive live = LiveOuterService.LLLLLLIL().getLive();
        if (live != null) {
            live.updateDynamicStrategyInfo();
        }
    }

    public static void LJII() {
        LiveSDKSettingManager liveSDKSettingManager;
        if (LiveOuterService.LLLLLLIL().LLJJJJ() != null && (liveSDKSettingManager = LiveSDKSettingManager.LIZIZ) != null) {
            liveSDKSettingManager.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), false);
        }
    }

    public static void LIZIZ() {
        try {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                orNull.publishService().creationSyncService().refreshBeautyMeAccountStatus();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log4.log20", "refbeameacc1sta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIIIZZ() {
        try {
            AppLog.setUserId(Long.parseLong(AccountProxyService.userService().getCurUserId()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log4.log20", "uapplses", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        AppLog.setSessionKey(AccountProxyService.userService().getSessionKey());
    }

    public static void LIZ(String str) {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add((LegoRequest) new FetchUnifiedSettingRequest(str));
        transaction.commit();
    }

    public static void LIZJ(Bundle bundle) {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.isAppBackground()) {
            AccountLog.LIZJ("LoginUtils", "restart app in background");
            Disposable disposable = LIZ;
            if (disposable != null && !disposable.isDisposed()) {
                LIZ.dispose();
                LIZ = null;
            }
            LIZ = appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS106S0100000_19(bundle, 174));
            return;
        }
        LIZLLL(bundle);
    }

    public static void LJFF(Boolean bool) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "publish_sync_sp", 0);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putBoolean("is_setting_synced", bool.booleanValue());
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LJ(Bundle bundle) {
        boolean zLJIIIZ;
        AccountLog.LIZJ("LoginUtils", "restart app real: restartByRecreateMainActivity");
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            zLJIIIZ = TeenageModeManagerNew.LJIIIIZZ();
        } else {
            TeenageModeManager.LIZ.getClass();
            zLJIIIZ = TeenageModeManager.LJIIIZ();
        }
        if (zLJIIIZ) {
            C19512111Fk.LIZIZ.getAccountService().LJI("enter_from", "目标账号打开未成年人模式,退出切换流程", bundle.getString("previous_uid"), null);
            return;
        }
        ActivityUtil.INSTANCE.getClass();
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null) {
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            c19512111Fk.getAccountService().LJI(bundle.getString("enter_from"), "recreate MainActivity & set Bundle", bundle.getString("previous_uid"), null);
            if (bundle.getBoolean("multi_account_push")) {
                bundle.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NOTIFICATION");
                bundle.putString("route_cid", "LoginUtils_restartByRecreateMainActivity_MULTI_ACCOUNT_PUSH");
            } else if (!bundle.getBoolean("need_keep_login_page", false) && !bundle.getBoolean("need_keep_top_page", false) && !bundle.getBoolean("need_keep_kick_logout_page", false)) {
                bundle.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "USER");
                bundle.putString("route_cid", "LoginUtils_restartByRecreateMainActivity_else");
            } else {
                bundle.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
                bundle.putString("route_cid", "LoginUtils_restartByRecreateMainActivity_NEED_KEEP");
            }
            Intent intent = mainActivity.getIntent();
            if (intent != null) {
                intent.removeExtra("hp_route_config");
            }
            c19512111Fk.getAccountService().setBundle(bundle);
            int i = Build.VERSION.SDK_INT;
            if (i != 26 && i != 27) {
                mainActivity.recreate();
                return;
            } else {
                mainActivity.recreate();
                C809890Vj6.LIZ();
                return;
            }
        }
        if (!bundle.getBoolean("multi_account_push")) {
            return;
        }
        CrashlyticsWrapper.log("from push switch account");
    }

    public static void LIZLLL(Bundle bundle) {
        Serializable serializable = bundle.getSerializable("avoid_restart_data");
        if (serializable instanceof AvoidRestartData) {
            AvoidRestartData avoidRestartData = (AvoidRestartData) serializable;
            if (avoidRestartData.getAvoidRestart()) {
                AccountLog.LIZJ("LoginUtils", "restart app real: restartOthersActivity");
                List<String> keepActivity = avoidRestartData.getKeepActivities();
                boolean keepTopActivity = avoidRestartData.getKeepTopActivity();
                Intrinsics.checkNotNullParameter(keepActivity, "keepActivity");
                Activity[] activityStack = ActivityStack.getActivityStack();
                Intrinsics.checkNotNull(activityStack);
                Activity activityLIZJ = C809890Vj6.LIZJ(activityStack);
                Iterator it = ArrayIteratorKt.iterator(activityStack);
                while (it.hasNext()) {
                    Activity activity = (Activity) it.next();
                    if (!keepTopActivity || !Intrinsics.areEqual(activity, activityLIZJ)) {
                        if (!keepActivity.contains(activity.getClass().getName()) && !activity.isFinishing()) {
                            Intrinsics.checkNotNull(activity);
                            for (String str : new String[]{"show_quick_switch_account"}) {
                                activity.getIntent().removeExtra(str);
                            }
                            activity.finish();
                        }
                    }
                }
                if (avoidRestartData.getRecreateMainActivity()) {
                    bundle.putBoolean("need_keep_login_page", avoidRestartData.getKeepActivities().contains("com.ss.android.ugc.aweme.account.business.login.DYLoginActivity"));
                    bundle.putBoolean("need_keep_top_page", avoidRestartData.getKeepTopActivity());
                    bundle.putBoolean("need_keep_kick_logout_page", avoidRestartData.getKeepActivities().contains("com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity"));
                    bundle.putStringArrayList("need_keep_class_name", new ArrayList<>(avoidRestartData.getKeepActivities()));
                    LJ(bundle);
                    return;
                }
                return;
            }
        }
        if (bundle.getBoolean("switch_account_opt", false)) {
            LJ(bundle);
            return;
        }
        AccountLog.LIZJ("LoginUtils", "restart app real: restartByLaunchMainActivity");
        Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(AppContextManager.INSTANCE.getApplicationContext());
        mainActivityIntent.putExtras(bundle);
        mainActivityIntent.putExtra("route_cid", "LoginUtils_restartByLaunchMainActivity");
        mainActivityIntent.setFlags(268468224);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, mainActivityIntent);
            if (currentActivity.isFinishing()) {
                return;
            }
            currentActivity.finishAndRemoveTask();
            return;
        }
        if (ApplicationHolder.getApplication() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ApplicationHolder.getApplication(), mainActivityIntent);
    }
}
