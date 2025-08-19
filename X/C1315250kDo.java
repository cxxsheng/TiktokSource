package X;

import Y.ACListenerS0S2110000_28;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS219S0000000_19;
import Y.ARunnableS156S0000000_28;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.config.TeenComplianceFEConfigSettings;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment.TimeLockFragmentFactory;
import com.ss.android.ugc.aweme.compliance.protection.viewmodel.api.TeenNewUserOutApi;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSettingNew;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.condition.ConditionGroup;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.aweme.lego.condition.TeenModeCondition;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315250kDo {
    public static String LIZ = "";
    public static InterfaceC1315350kDy LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;

    public static C1315320kDv<Boolean> LIZJ() {
        C1315320kDv<Boolean> c1315320kDv;
        C1315290kDs c1315290kDsLIZ = C1315290kDs.LIZ();
        synchronized (c1315290kDsLIZ) {
            c1315320kDv = c1315290kDsLIZ.LIZ.get("UNLOCK");
        }
        return c1315320kDv;
    }

    public static long LIZIZ() {
        if (SettingsManager.getInstance().getBooleanValue("enable_use_server_date", true)) {
            TimeManager timeManager = TimeManager.INSTANCE;
            timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            long currentTime = timeManager.getCurrentTime();
            if (currentTime > 0) {
                return currentTime;
            }
        }
        return System.currentTimeMillis();
    }

    public static void LJI() {
        String str;
        int iLIZLLL;
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        if (TeenageEERefactorExp.LIZIZ()) {
            str = TeenageModeManagerNew.LJIIIZ;
        } else {
            TeenageModeManager.LIZ.getClass();
            str = TeenageModeManager.LJIIJJI;
        }
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            TeenageModeSettingNew teenageModeSettingNew = TeenageModeManagerNew.LIZIZ;
            if (teenageModeSettingNew != null) {
                iLIZLLL = teenageModeSettingNew.minorModeType();
            } else {
                iLIZLLL = -1;
            }
        } else {
            TeenageModeManager.LIZ.getClass();
            iLIZLLL = TeenageModeManager.LIZLLL();
        }
        if (TextUtils.equals(str, "")) {
            if (iLIZLLL == 1) {
                str = "kid_platform";
            } else if (iLIZLLL == 2) {
                str = "system";
            } else if (iLIZLLL == 4) {
                str = "u14";
            } else {
                str = "app_launch";
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_launch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "logTeenLaunch", "()V", ProfileManager.VERSION);
    }

    @Deprecated(message = "use TeenageModeManager#processOpenTeenModeLocal() instead")
    public static void LJIIJJI() {
        CrashlyticsWrapper.log("TimeLockHelper", "processOpenTeenModeLocal");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenDialogController.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder.appendParam("minor_mode_type", ComplianceServiceProvider.teenModeService().getMinorModeTypeStr());
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        teenageModeManager.getClass();
        eventMapBuilderNewBuilder.appendParam("enter_from", TeenageModeManager.LJIIJJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_teen_mode_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "processOpenTeenModeLocal", "()V", ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("teen_mode_time_repo", 0).storeLong("teen_mode_start_time", System.currentTimeMillis());
        if (!TimeLockRuler.isTimeLockOn() && !C818910Vxe.LIZ.LJI().getCache().booleanValue() && TeenageModeManager.LIZJ != null) {
            TeenModeSpHelper.LIZIZ(1);
            TeenageModeManager.LIZJ.setMinorMode(true);
            TeenageModeManager.LIZJ.setScreenTime(40);
            TeenageModeManager.LIZ(TeenageModeManager.LIZJ);
        }
        teenageModeManager.LJIILLIIL(1);
        Task.call(new ACallableS219S0000000_19(1), Task.UI_THREAD_EXECUTOR);
    }

    public static void LJIILIIL() {
        long jLIZ;
        String str;
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        AccountProxyService.userService().onTeenModeChanged(zIsTeenModeON);
        Context validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            validTopActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        if ((validTopActivity instanceof InterfaceC1314980kDN) && zIsTeenModeON) {
            return;
        }
        boolean z = validTopActivity instanceof IMainActivity;
        if (z && !zIsTeenModeON) {
            return;
        }
        if (TimeLockRuler.isTeenModeON()) {
            DesktopAppServiceImpl.LJIIZILJ().LJIILLIIL();
            LJI();
            LJ = true;
            jLIZ = C1305670jyM.LIZIZ.LIZ();
            str = "//teen_mode_only/main";
        } else {
            if (z) {
                C0V36.LIZ("TimeLockHelper", "already IMainActivity");
                return;
            }
            LIZLLL = false;
            LJ = false;
            if (TeenQualityServiceProxy.INSTANCE.LIZIZ()) {
                DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.TEEN_MODE_CONDITIONS, 0);
                TeenModeCondition.INSTANCE.reschedule();
            }
            jLIZ = -1;
            str = "//main";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartApp:");
        sb.append(str);
        C0V36.LIZ("TimeLockHelper", StringBuilderCache.release(sb));
        boolean z2 = TeenMonitorManager.LIZ;
        TeenMonitorManager.LIZIZ();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(validTopActivity, str);
        smartRouteBuildRoute.withParam("change_launch_session_id", jLIZ);
        smartRouteBuildRoute.addFlags(268468224);
        smartRouteBuildRoute.open();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("restartApp end:");
        sb2.append(str);
        sb2.append(",context=");
        sb2.append(validTopActivity);
        sb2.append(",currentValidActivity=");
        sb2.append(ActivityStack.getValidTopActivity());
        sb2.append(",currentTopActivity=");
        sb2.append(ActivityStack.getTopActivity());
        sb2.append(",currentApplication=");
        sb2.append(AppContextManager.INSTANCE.getApplicationContext());
        C0V36.LIZ("TimeLockHelper", StringBuilderCache.release(sb2));
        LIZ(1000);
    }

    public static void LJIIJ(Context context) {
        String strLIZIZ;
        C1315260kDp c1315260kDp = (C1315260kDp) TeenComplianceFEConfigSettings.LIZIZ.getValue();
        if (c1315260kDp == null || (strLIZIZ = c1315260kDp.LIZIZ()) == null) {
            strLIZIZ = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fgoofy%2Fdouyin%2Fprotection_tools&should_full_screen=1&hybrid_sdk_version=bullet&hide_nav_bar=1";
        }
        SmartRouter.buildRoute(context, strLIZIZ).open();
    }

    public static void LJIIL(FragmentActivity fragmentActivity) {
        int backStackEntryCount = fragmentActivity.getSupportFragmentManager().getBackStackEntryCount();
        for (int i = 0; i < backStackEntryCount; i++) {
            fragmentActivity.getSupportFragmentManager().popBackStack();
        }
    }

    public static void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartApp isBlockTimeLockPageShow=");
        C1314760kD1 c1314760kD1 = C1314760kD1.LIZIZ;
        sb.append(c1314760kD1.LJI());
        CrashlyticsWrapper.log("TimeLockHelper", StringBuilderCache.release(sb));
        if (c1314760kD1.LJI()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TimeLockHelper_checkBlockTimeLockPageShow");
            transmitHandler.postDelayed(new ARunnableS156S0000000_28(0), i);
        }
    }

    public static void LJII(String str) {
        if (TimeLockRuler.isTeenModeON() && str != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("target", str);
            eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("user_type", ComplianceServiceProvider.teenModeService().getMinorModeTypeStr());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_password_appeal", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "mobTeenAppealClick", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public static void LJIILJJIL(String str) {
        if (TextUtils.equals(str, "navigation_panel")) {
            str = "teen_mode_setting";
        }
        LIZ = str;
        if (TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
            String str2 = LIZ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            TeenageModeManagerNew.LJIIIZ = str2;
            return;
        }
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        String str3 = LIZ;
        teenageModeManager.getClass();
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        TeenageModeManager.LJIIJJI = str3;
    }

    public static void LJIILLIIL(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra("hide_nav_bar", true);
        String strLIZ = C819720Vyx.LIZ().LIZ();
        if (strLIZ == null) {
            strLIZ = "https://api.amemv.com/draft/douyin_agreement/79f8e7b6-e39d-4329-9cec-da7d38efc43a.html?hide_nav_bar=1";
        }
        intent.setData(Uri.parse(strLIZ));
        AppBaseUtils.LIZJ(context, intent);
    }

    public static void LJFF(View view) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ch__res_0x7f0a149f);
        textView.setVisibility(0);
        C1362860lSb.LIZJ(textView);
        String string = view.getContext().getString(R.string.__res_0x7f1100f2);
        String string2 = view.getContext().getString(R.string.__res_0x7f1100f5);
        SpannableString spannableString = new SpannableString(string);
        int iIndexOf = string.indexOf(string2);
        Context context = view.getContext();
        if (iIndexOf > 0 && context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f2)), iIndexOf, string2.length() + iIndexOf, 33);
            textView.setText(spannableString);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(context, 1796));
        }
    }

    public static void LJIIIZ(final Context context) {
        if (LJFF) {
            return;
        }
        LJFF = true;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_quit_page_verify_identity_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "openNewUserOutFlowActivity", "(Landroid/content/Context;)V", ProfileManager.VERSION);
        AbstractC1445805eX<TeenNewUserOutApi.GetPhoneResponse> abstractC1445805eX = new AbstractC1445805eX<TeenNewUserOutApi.GetPhoneResponse>() { // from class: X.05la
            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                DuxToast.showToast(context, "网络错误，请重试", 0);
                C1315250kDo.LJFF = false;
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                TeenNewUserOutApi.GetPhoneResponse getPhoneResponse = (TeenNewUserOutApi.GetPhoneResponse) obj;
                int i = getPhoneResponse.status_code;
                if (i == 0) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//teen_new_user_out_flow");
                    smartRouteBuildRoute.withParam("phone_number", getPhoneResponse.LJJLIIIJLJLI());
                    smartRouteBuildRoute.open();
                } else {
                    DuxToast.showToast(context, i, 0);
                }
                C1315250kDo.LJFF = false;
            }
        };
        Lazy lazy = TeenNewUserOutApi.LIZ;
        TeenNewUserOutApi.LIZ().getPhoneNumber().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(abstractC1445805eX);
    }

    public static void LJIIZILJ(int i, FragmentActivity fragmentActivity) {
        LJIIL(fragmentActivity);
        ((AbstractActivityC819310VyI) fragmentActivity).X3(TimeLockFragmentFactory.LIZJ(i), false);
    }

    public static void LJIIIIZZ(String str, String str2) {
        String strLIZ;
        String string;
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        C1315260kDp c1315260kDp = (C1315260kDp) TeenComplianceFEConfigSettings.LIZIZ.getValue();
        if (c1315260kDp == null || (strLIZ = c1315260kDp.LIZ()) == null) {
            strLIZ = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Ffalcon%2Frn%2Fteen_protection_appeal%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_teen_protection_appeal%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1";
        }
        Uri uri = Uri.parse(strLIZ);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath());
        for (String str3 : uri.getQueryParameterNames()) {
            if (!TextUtils.equals("url", str3) && !TextUtils.equals("rn_schema", str3)) {
                string = uri.getQueryParameter(str3);
            } else {
                Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter(str3)).buildUpon();
                builderBuildUpon.appendQueryParameter("enter_from", str);
                builderBuildUpon.appendQueryParameter("type", str2);
                string = builderBuildUpon.toString();
            }
            builder.appendQueryParameter(str3, string);
        }
        c2249061Cth.LJIIIZ(builder.build().toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r2.getLocalClassName().contains("OuterPayLoginContainerActivity") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        r0 = com.ss.android.ugc.aweme.compliance.common.ComplianceManager.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (com.ss.android.ugc.aweme.compliance.common.ComplianceManager.LJIILIIL() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        r4 = new java.lang.StringBuilder("showLockReal isU14 isBlockTimeLockPageShow=");
        r1 = X.C1314760kD1.LIZIZ;
        r4.append(r1.LJI());
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log("TimeLockHelper", r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r1.LJI() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        com.bytedance.router.SmartRouter.buildRoute(r2, "//teen_mode_only/u14_rest_for_time_lock_or_night").open();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0093, code lost:
    
        if ((r2 instanceof com.ss.android.ugc.aweme.base.AmeActivity) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        r4 = new android.content.Intent(r2, (java.lang.Class<?>) com.ss.android.ugc.aweme.compliance.protection.timelock.ui.TimeUnlockActivity.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        if (r13 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
    
        X.C1315250kDo.LIZIZ = r13;
        r0 = (androidx.core.app.ComponentActivity) r2;
        X.C1315290kDs.LIZ().LIZIZ("UNLOCK").LIZ(r0, r13);
        r0.getLifecycle().addObserver(new X.C1315270kDq());
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
    
        if (X.C818910Vxe.LIZ.LJI().getCache().booleanValue() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cf, code lost:
    
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log("TimeLockHelper", "showLockReal run here");
        r4 = new android.content.Intent(r2, (java.lang.Class<?>) com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerModeAppealActivity.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e3, code lost:
    
        if (android.text.TextUtils.equals(r14, "switch_account") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e5, code lost:
    
        r4.putExtra("type", 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e9, code lost:
    
        r4.putExtra("from", r14);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f1, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f2, code lost:
    
        r4.putExtra("type", 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f7, code lost:
    
        r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder();
        r3.appendParam("enter_from", "time_lock_block");
        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3("time_lock_block_show", r3.builder(), "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockHelper", "showLockReal", "(Landroid/app/Activity;Lcom/ss/android/ugc/aweme/base/ui/session/SessionCallBack;Ljava/lang/String;)Z", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILL(X.InterfaceC1315350kDy<java.lang.Boolean> r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1315250kDo.LJIILL(X.0kDy, java.lang.String):boolean");
    }

    public static void LJ(View view, String str, boolean z, String str2) {
        SpannableString spannableString;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ch__res_0x7f0a149f);
        if (z && ParentalPlatformShareManager.LIZIZ()) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cia);
        }
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.CHILD) {
            textView.setVisibility(4);
            return;
        }
        C1362860lSb.LIZJ(textView);
        String string = view.getContext().getString(R.string.__res_0x7f118b82);
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJIIJ() && !ComplianceManager.LJIIL() && TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            spannableString = new SpannableString(C817760Vvn.LJFF(R.string.__res_0x7f11b686));
        } else {
            spannableString = new SpannableString(C817760Vvn.LJFF(R.string.__res_0x7f11064a));
        }
        C1345890l1E.LJFF(spannableString, 0, spannableString.length(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060922));
        textView.setText(new SpannableStringBuilder().append((CharSequence) string).append((CharSequence) " ").append((CharSequence) spannableString));
        textView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS0S2110000_28(view, str, str2, 1));
    }

    public static void LIZLLL(View view, String str, boolean z, boolean z2, String str2) {
        SpannableString spannableString;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ch__res_0x7f0a149f);
        if (z2 && ParentalPlatformShareManager.LIZIZ()) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cia);
        }
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.CHILD) {
            textView.setVisibility(4);
            return;
        }
        C1362860lSb.LIZJ(textView);
        String string = view.getContext().getString(R.string.__res_0x7f118b81);
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJIIJ() && !ComplianceManager.LJIIL() && TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            spannableString = new SpannableString(C817760Vvn.LJFF(R.string.__res_0x7f11b686));
        } else {
            spannableString = new SpannableString(C817760Vvn.LJFF(R.string.__res_0x7f11064a));
        }
        C1345890l1E.LJFF(spannableString, 0, spannableString.length(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f0600fd));
        textView.setText(new SpannableStringBuilder().append((CharSequence) string).append((CharSequence) " ").append((CharSequence) spannableString));
        textView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS0S2110000_28(view, str, str2, z, 0));
    }
}
