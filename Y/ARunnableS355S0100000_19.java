package Y;

import X.AbstractC802420VSz;
import X.C0X1W;
import X.C1347880l4R;
import X.C19889412l7;
import X.C20234513zg;
import X.C20234613zh;
import X.C786380UmH;
import X.C789040UqZ;
import X.C800420VLh;
import X.C802180VSb;
import X.C802210VSe;
import X.C802390VSw;
import X.C808510Vgs;
import X.C808760VhH;
import X.C809930VjA;
import X.C812270Vmw;
import X.C930890aDs;
import X.InterfaceC802200VSd;
import X.InterfaceC802400VSx;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.business.logout.LogoutManager;
import com.ss.android.ugc.aweme.account.ui.dialog.AwemeLoadingDialog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.ui.VcdTopFlowView;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.hotsoon.core.api.vcd.IHotsoonVcdService$Callback;
import com.ss.android.ugc.aweme.live.LiveFeedActivity;
import com.ss.android.ugc.aweme.login.LoginUtilsServiceImpl;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.vcd.IVcdApi;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ARunnableS355S0100000_19 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$9(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        LogoutManager.lambda$checkHotsoonOnlyBindQQ$5((Function1) aRunnableS355S0100000_19.l0);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                run$27(this);
                break;
            case 28:
                run$28(this);
                break;
            case 29:
                run$29(this);
                break;
            case 30:
                run$30(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$18(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        C809930VjA.LIZJ((Bundle) aRunnableS355S0100000_19.l0);
    }

    public static final void run$19(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        C809930VjA.LIZJ((Bundle) aRunnableS355S0100000_19.l0);
    }

    public static final void run$24(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        ((Function0) aRunnableS355S0100000_19.l0).invoke();
    }

    public static final void run$29(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        ((C812270Vmw) aRunnableS355S0100000_19.l0).getClass();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0VSv] */
    public static final void run$2(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        final AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aRunnableS355S0100000_19.l0;
        accountManagerActivity.getClass();
        C802390VSw.LIZ(new InterfaceC802400VSx() { // from class: X.0VSv
            @Override // X.InterfaceC802400VSx
            public final void onFailure(JSONObject jSONObject) {
            }

            @Override // X.InterfaceC802400VSx
            public final void LIZ(boolean z) {
                C800460VLl.LIZ().updateTTAvatarSyncState(z);
                CommonItemView commonItemView = accountManagerActivity.f;
                if (commonItemView != null) {
                    commonItemView.setChecked(z);
                }
            }
        });
    }

    public static final void run$21(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aRunnableS355S0100000_19.l0;
        settingAccountAndSafetyActivity.v4(settingAccountAndSafetyActivity.o, 8);
    }

    public static final void run$22(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aRunnableS355S0100000_19.l0;
        CommonItemView commonItemView = settingAccountAndSafetyActivity.i;
        if (commonItemView != null) {
            settingAccountAndSafetyActivity.v4(commonItemView, 8);
        }
    }

    public static final void run$25(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        C0X1W.LIZ(((AbstractC802420VSz) aRunnableS355S0100000_19.l0).a);
    }

    public static final void run$30(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        C786380UmH.LIZIZ().LIZJ(((FeedItemList) aRunnableS355S0100000_19.l0).getItems());
    }

    public static final void run$7(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        ((Function1) aRunnableS355S0100000_19.l0).invoke(Boolean.FALSE);
    }

    public static final void run$8(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        ((Function1) aRunnableS355S0100000_19.l0).invoke(Boolean.FALSE);
    }

    public static final void run$0(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aRunnableS355S0100000_19.l0;
        accountManagerActivity.e.setRightText(accountManagerActivity.getString(R.string.__res_0x7f11135b));
    }

    public static final void run$10(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        LoginUtilsServiceImpl.LJ().LIZJ((Bundle) ((Task) aRunnableS355S0100000_19.l0).getResult());
        EventBusWrapper.post(new Object() { // from class: X.0VLg
        });
    }

    public static final void run$11(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        if (TextUtils.equals(((C19889412l7) aRunnableS355S0100000_19.l0).LIZJ, "homepage_hot")) {
            C789040UqZ.LIZIZ("video_tab_feed_video_duration");
            C789040UqZ.LIZ("video_tab_feed_video_to_total");
        }
    }

    public static final void run$12(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        if (TextUtils.equals(((C19889412l7) aRunnableS355S0100000_19.l0).LIZJ, "homepage_hot")) {
            C789040UqZ.LIZIZ("video_tab_feed_ui_to_video");
            C789040UqZ.LIZ("video_tab_feed_video_duration");
        }
    }

    public static final void run$13(ARunnableS355S0100000_19 aRunnableS355S0100000_19) throws JSONException {
        if (TextUtils.equals(((C19889412l7) aRunnableS355S0100000_19.l0).LIZJ, "homepage_hot") && !C789040UqZ.LIZ) {
            C789040UqZ.LIZIZ("video_tab_feed_video_to_total");
            C789040UqZ.LIZIZ("video_tab_feed_total");
            C789040UqZ.LIZJ();
        }
    }

    public static final void run$17(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        LiveFeedActivity liveFeedActivity = (LiveFeedActivity) aRunnableS355S0100000_19.l0;
        int i = LiveFeedActivity.f;
        Intent intent = liveFeedActivity.getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("gd_label");
            if (!TextUtils.isEmpty(stringExtra)) {
                C930890aDs.LJIIL("inner_ad", stringExtra);
            }
        }
    }

    public static final void run$26(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        AbstractC802420VSz abstractC802420VSz = (AbstractC802420VSz) aRunnableS355S0100000_19.l0;
        Context context = abstractC802420VSz.b;
        abstractC802420VSz.a = AwemeLoadingDialog.show(context, context.getString(R.string.__res_0x7f116cb7));
    }

    public static final void run$27(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        InterfaceC802200VSd interfaceC802200VSd = ((C802180VSb) aRunnableS355S0100000_19.l0).LIZ.c;
        if (interfaceC802200VSd != null) {
            interfaceC802200VSd.onFailure(new C802210VSe(false, null));
        }
    }

    public static final void run$28(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        InterfaceC802200VSd interfaceC802200VSd = ((C802180VSb) aRunnableS355S0100000_19.l0).LIZ.c;
        if (interfaceC802200VSd != null) {
            interfaceC802200VSd.onSuccess(new C802210VSe(true, null));
        }
    }

    public static final void run$3(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aRunnableS355S0100000_19.l0;
        accountManagerActivity.f.setVisibility(8);
        accountManagerActivity.g.setVisibility(8);
        accountManagerActivity.l.setVisibility(8);
        accountManagerActivity.h.setVisibility(8);
    }

    public static final void run$4(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        AuthorizeActivity authorizeActivity = (AuthorizeActivity) aRunnableS355S0100000_19.l0;
        authorizeActivity.a.reset();
        DmtToast.makeNeutralToast(authorizeActivity, "操作失败").show();
    }

    public static final void run$1(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aRunnableS355S0100000_19.l0;
        accountManagerActivity.l.setVisibility(8);
        accountManagerActivity.h.setVisibility(8);
        accountManagerActivity.i.setVisibility(0);
        accountManagerActivity.j.setVisibility(0);
        accountManagerActivity.e.setLeftText(accountManagerActivity.getString(R.string.__res_0x7f118d09));
    }

    public static final void run$15(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        final C20234513zg c20234513zg = (C20234513zg) aRunnableS355S0100000_19.l0;
        c20234513zg.getClass();
        C808760VhH c808760VhHLIZIZ = ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LIZIZ();
        if (c808760VhHLIZIZ.LIZ) {
            c20234513zg.getActivity();
            new IHotsoonVcdService$Callback() { // from class: com.ss.android.ugc.aweme.feed.ui.FeedFollowFragment$10
                @Override // com.ss.android.ugc.aweme.hotsoon.core.api.vcd.IHotsoonVcdService$Callback
                public void onFailed(Throwable th) {
                }

                @Override // com.ss.android.ugc.aweme.hotsoon.core.api.vcd.IHotsoonVcdService$Callback
                public void onSuccess() {
                    C20234513zg c20234513zg2 = c20234513zg;
                    c20234513zg2.getClass();
                    c20234513zg2.TV(false, RefreshTrigger.AFTER_VCD_AUTHORIZE);
                }
            };
            c808760VhHLIZIZ.LIZ = false;
        }
    }

    public static final void run$16(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        C20234513zg c20234513zg = (C20234513zg) aRunnableS355S0100000_19.l0;
        C20234613zh c20234613zhVV = c20234513zg.VV();
        VcdTopFlowView vcdTopFlowView = c20234513zg.y;
        if (c20234613zhVV.mAdapter.getCount() == 0) {
            vcdTopFlowView.setVisibility(8);
        } else {
            if (vcdTopFlowView.getVisibility() == 0) {
                return;
            }
            IVcdApi iVcdApi = C808510Vgs.LIZJ;
            if (iVcdApi.LIZIZ()) {
                return;
            }
            iVcdApi.LJIIJ(2, new AObjectS191S0200000_19(c20234613zhVV, vcdTopFlowView, 3));
        }
    }

    public static final void run$20(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aRunnableS355S0100000_19.l0;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(settingAccountAndSafetyActivity.R, null);
        C0X1W.LIZ(settingAccountAndSafetyActivity.R);
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f115484).show();
        settingAccountAndSafetyActivity.finish();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("error_code", (Integer) 1);
        TerminalMonitor.monitorStatusRate("monitor_enter_account_safety", 1, eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$23(Y.ARunnableS355S0100000_19 r3) {
        /*
            java.lang.Object r3 = r3.l0
            com.ss.android.ugc.aweme.splash.TransitActivity r3 = (com.ss.android.ugc.aweme.splash.TransitActivity) r3
            android.content.Intent r1 = r3.getIntent()
            r2 = 0
            if (r1 == 0) goto L2e
            java.lang.Class<com.ss.android.ugc.aweme.splash.TransitActivity> r0 = com.ss.android.ugc.aweme.splash.TransitActivity.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1.setExtrasClassLoader(r0)
            java.lang.String r0 = "main"
            android.os.Parcelable r1 = r1.getParcelableExtra(r0)
            android.content.Intent r1 = (android.content.Intent) r1
            if (r1 == 0) goto L2e
            java.lang.Class<com.ss.android.ugc.aweme.splash.TransitActivity> r0 = com.ss.android.ugc.aweme.splash.TransitActivity.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1.setExtrasClassLoader(r0)
        L27:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r1)
            r3.overridePendingTransition(r2, r2)
            return
        L2e:
            com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService r0 = com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(r2)
            android.content.Intent r1 = r0.getMainActivityIntent(r3)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS355S0100000_19.run$23(Y.ARunnableS355S0100000_19):void");
    }

    public static final void run$5(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        Function1 function1 = (Function1) aRunnableS355S0100000_19.l0;
        if (TextUtils.isEmpty(AccountProxyService.userService().getCurUser().getBindPhone())) {
            C800420VLh.LIZIZ().continueWithTask(new AContinuationS668S0100000_19(function1, 7), Task.UI_THREAD_EXECUTOR);
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void run$6(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        Function1 function1 = (Function1) aRunnableS355S0100000_19.l0;
        if (TextUtils.isEmpty(AccountProxyService.userService().getCurUser().getBindPhone())) {
            C800420VLh.LIZIZ().continueWithTask(new AContinuationS668S0100000_19(function1, 8), Task.UI_THREAD_EXECUTOR);
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void run$14(ARunnableS355S0100000_19 aRunnableS355S0100000_19) {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1347880l4R c1347880l4R = (C1347880l4R) aRunnableS355S0100000_19.l0;
        Aweme awemeLJJIJLIJ = c1347880l4R.LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (str = c1347880l4R.h) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1347880l4R.a.uiManager.rootView(), R.id._4le_res_0x7f0ac675)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            HashMap map = new HashMap();
            map.put("enter_from", str);
            map.put("group_id", awemeLJJIJLIJ.getAid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ticker_entrance_show", map, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicTitlePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicTitlePresenter", "mobRunningLampShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
    }

    public ARunnableS355S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
