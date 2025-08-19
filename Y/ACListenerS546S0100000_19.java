package Y;

import X.AbstractC819390VyQ;
import X.C0V18;
import X.C0V7F;
import X.C0V9H;
import X.C0V9I;
import X.C0VHL;
import X.C0VHP;
import X.C0VHQ;
import X.C0VI4;
import X.C0VI5;
import X.C0VMG;
import X.C0VP4;
import X.C0VS1;
import X.C0VS5;
import X.C0VS7;
import X.C0VT1;
import X.C0X1W;
import X.C1008460cEz;
import X.C19818512Zg;
import X.C793650Uy0;
import X.C796520V6h;
import X.C799350VHe;
import X.C799570VIa;
import X.C800460VLl;
import X.C801700VQf;
import X.C802760VUh;
import X.C802770VUi;
import X.C803060VVl;
import X.C808130VgG;
import X.C808140VgH;
import X.C808260VgT;
import X.C808270VgU;
import X.C821790W5m;
import X.C821810W5o;
import X.InterfaceC808240VgR;
import X.InterfaceC821830W5q;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.TaskCompletionSource;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.ban.BannedDialogActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.lark.LarkAuthCodeLoginFragment;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeWrapActivity;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.errorhandler.AccountRemovalInProgressErrorHandler;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog;
import com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment;
import com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenFrontierManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.mobile.EditProfileActivityV3;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import com.ss.android.ugc.aweme.setting.ui.action.PrivacyPrivateAccountItemAction;
import com.ss.android.ugc.vcd.migration.AuthHotsoonFragment;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class ACListenerS546S0100000_19 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
            case 24:
                onClick$24(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, dialogInterface, i);
                break;
            case 26:
                onClick$26(this, dialogInterface, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, dialogInterface, i);
                break;
            case 28:
                onClick$28(this, dialogInterface, i);
                break;
            case 29:
                onClick$29(this, dialogInterface, i);
                break;
            case 30:
                onClick$30(this, dialogInterface, i);
                break;
            case 31:
                onClick$31(this, dialogInterface, i);
                break;
            case 32:
                onClick$32(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, dialogInterface, i);
                break;
            case 40:
                onClick$40(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS546S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((BannedDialogActivity) aCListenerS546S0100000_19.l0).Y3();
    }

    public static final void onClick$2(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((BannedDialogActivity) aCListenerS546S0100000_19.l0).Y3();
    }

    public static final void onClick$3(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((BannedDialogActivity) aCListenerS546S0100000_19.l0).X3();
    }

    public static final void onClick$4(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((BannedDialogActivity) aCListenerS546S0100000_19.l0).X3();
    }

    public static final void onClick$10(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((Runnable) aCListenerS546S0100000_19.l0).run();
        dialogInterface.dismiss();
    }

    public static final void onClick$14(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        C799350VHe.LIZ((FragmentActivity) aCListenerS546S0100000_19.l0, "https://aweme.snssdk.com/falcon/douyin_falcon/certification/?type=rebindPhone", "", true);
    }

    public static final void onClick$15(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        C799350VHe.LIZ((FragmentActivity) aCListenerS546S0100000_19.l0, "https://aweme.snssdk.com/falcon/douyin_falcon/certification/?type=rebindPhone", "", true);
    }

    public static final void onClick$16(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((AccountRemovalInProgressErrorHandler) aCListenerS546S0100000_19.l0).LIZ.GV();
    }

    public static final void onClick$18(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        C0X1W.LIZ((Dialog) dialogInterface);
        ((C0V7F) aCListenerS546S0100000_19.l0).LIZ.GV();
    }

    public static final void onClick$38(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((PrivacyPrivateAccountItemAction) aCListenerS546S0100000_19.l0).LIZJ(true);
    }

    public static final void onClick$44(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((Activity) ((Context) aCListenerS546S0100000_19.l0)).finish();
    }

    public static final void onClick$45(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        View.OnClickListener onClickListener = ((C0VP4) aCListenerS546S0100000_19.l0).LIZIZ;
        if (onClickListener != null) {
            onClickListener.onClick(null);
        }
    }

    public static final void onClick$46(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        View.OnClickListener onClickListener = ((C0VP4) aCListenerS546S0100000_19.l0).LIZIZ;
        if (onClickListener != null) {
            onClickListener.onClick(null);
        }
    }

    public static final void onClick$5(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        FragmentActivity activity = ((LarkAuthCodeLoginFragment) aCListenerS546S0100000_19.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$6(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        FragmentActivity activity = ((LarkAuthCodeLoginFragment) aCListenerS546S0100000_19.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$0(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        AccountManagerActivity accountManagerActivity = (AccountManagerActivity) aCListenerS546S0100000_19.l0;
        accountManagerActivity.getClass();
        C800460VLl.LIZIZ().LIZIZ(accountManagerActivity, "show_no_un_bind", null, null);
    }

    public static final void onClick$11(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) aCListenerS546S0100000_19.l0, "logout", null, null);
        dialogInterface.dismiss();
    }

    public static final void onClick$12(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) aCListenerS546S0100000_19.l0, "logout", null, null);
        dialogInterface.dismiss();
    }

    public static final void onClick$13(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) aCListenerS546S0100000_19.l0, "logout", null, null);
        dialogInterface.dismiss();
    }

    public static final void onClick$20(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        MobClickCombiner.onEvent(((C0VI4) aCListenerS546S0100000_19.l0).LIZ.getContext(), "login", "login_pop_cancel");
        ((C0VI4) aCListenerS546S0100000_19.l0).LIZ.GV();
    }

    public static final void onClick$22(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        Dialog dialog;
        C799570VIa c799570VIa = (C799570VIa) aCListenerS546S0100000_19.l0;
        if (dialogInterface instanceof Dialog) {
            dialog = (Dialog) dialogInterface;
        } else {
            dialog = null;
        }
        c799570VIa.getClass();
        C0X1W.LIZ(dialog);
        c799570VIa.LJ = false;
        c799570VIa.LIZ.GV();
    }

    public static final void onClick$23(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        Dialog dialog;
        C799570VIa c799570VIa = (C799570VIa) aCListenerS546S0100000_19.l0;
        if (dialogInterface instanceof Dialog) {
            dialog = (Dialog) dialogInterface;
        } else {
            dialog = null;
        }
        c799570VIa.getClass();
        C0X1W.LIZ(dialog);
        c799570VIa.LJ = false;
        c799570VIa.LIZ.GV();
    }

    public static final void onClick$24(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((OneKeyBindAfterThirdPartyLoginFragment) aCListenerS546S0100000_19.l0).mobCancel();
        FragmentActivity activity = ((OneKeyBindAfterThirdPartyLoginFragment) aCListenerS546S0100000_19.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$25(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((PhoneSmsBindAfterThirdPartyLoginFragment) aCListenerS546S0100000_19.l0).mobCancel();
        FragmentActivity activity = ((PhoneSmsBindAfterThirdPartyLoginFragment) aCListenerS546S0100000_19.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$33(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        C0VS7 c0vs7 = ((C0VS1) aCListenerS546S0100000_19.l0).LJI;
        if (c0vs7 != null) {
            ((C0VS5) c0vs7).LIZ.a.countDown();
        }
    }

    public static final void onClick$35(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        new C821790W5m();
        C821790W5m.LIZ("shake_24h_status", 1, new C821810W5o(aCListenerS546S0100000_19));
        TrackerAttributionWrapper.LIZLLL("shake_24h_keep_click", "com.ss.android.ugc.aweme.face2face.ui.Face2FaceSaveLocationDialog", "com.ss.android.ugc.aweme.face2face.ui.Face2FaceSaveLocationDialog$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public static final void onClick$36(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        TrackerAttributionWrapper.LIZLLL("shake_24h_refuse_click", "com.ss.android.ugc.aweme.face2face.ui.Face2FaceSaveLocationDialog", "com.ss.android.ugc.aweme.face2face.ui.Face2FaceSaveLocationDialog$2", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        ((InterfaceC821830W5q) aCListenerS546S0100000_19.l0).LIZ();
    }

    public static final void onClick$40(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aCListenerS546S0100000_19.l0;
        settingAccountAndSafetyActivity.getClass();
        ((C0VMG) AccountProxyService.bindService()).LJIIJ(settingAccountAndSafetyActivity, "setting_page");
        SettingAccountAndSafetyActivity.k4(1, "second", "delete");
    }

    public static final void onClick$41(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        ((SettingAccountAndSafetyActivity) aCListenerS546S0100000_19.l0).getClass();
        dialogInterface.dismiss();
        SettingAccountAndSafetyActivity.k4(1, "second", "cancel");
    }

    public static final void onClick$47(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        C0VT1 c0vt1 = (C0VT1) aCListenerS546S0100000_19.l0;
        c0vt1.LIZJ();
        C1008460cEz.LIZIZ().LIZ(c0vt1.e, new ACallableS219S0000000_19(12), 0);
    }

    public static final void onClick$7(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        if (dialogInterface instanceof Dialog) {
            C0X1W.LIZ((Dialog) dialogInterface);
        } else {
            dialogInterface.dismiss();
        }
        ((AuthorizeWrapActivity) aCListenerS546S0100000_19.l0).finish();
    }

    public static final void onClick$9(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        MobClickCombiner.onEvent((AuthorizeWrapActivity) aCListenerS546S0100000_19.l0, "login", "login_pop_cancel");
        ((AuthorizeWrapActivity) aCListenerS546S0100000_19.l0).finish();
    }

    public static final void onClick$19(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        MobClickCombiner.onEvent(((C0VI4) aCListenerS546S0100000_19.l0).LIZ.getContext(), "login", "login_pop_confirm");
        Bundle arguments = ((C0VI4) aCListenerS546S0100000_19.l0).LIZ.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        BaseAccountFlowFragment baseAccountFlowFragment = ((C0VI4) aCListenerS546S0100000_19.l0).LIZ;
        arguments.putInt("next_page_need_to_jump", Step.FIND_PASSWORD.getValue());
        baseAccountFlowFragment.notifyResult(arguments, 1);
    }

    public static final void onClick$27(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((UnusableCheckFragment) aCListenerS546S0100000_19.l0).ZV(4);
        dialog.dismiss();
        ((UnusableCheckFragment) aCListenerS546S0100000_19.l0).cW();
        UnusableCheckFragment unusableCheckFragment = (UnusableCheckFragment) aCListenerS546S0100000_19.l0;
        NetworkHelper.LJJJJIZL(unusableCheckFragment, unusableCheckFragment.getParams(), ((UnusableCheckFragment) aCListenerS546S0100000_19.l0).R, Step.UNUSABLE_CHECK);
    }

    public static final void onClick$29(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("popup_type", ((C803060VVl) aCListenerS546S0100000_19.l0).LJFF());
        eventMapBuilder.appendParam("click_type", "exit");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_bind_popup_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask", "com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask$showBindPhoneDialog$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public static final void onClick$34(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) throws JSONException {
        dialogInterface.dismiss();
        C19818512Zg.onEvent((TeenagerSettingsActivity) aCListenerS546S0100000_19.l0, "log_out_popup", "cancel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("status", "cancel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.TeenagerSettingsActivity$showLogoutDialog$builder$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        TeenFrontierManager.a.LIZ("logout dialog negative", false);
    }

    public static final void onClick$37(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        EditProfileActivityV3 editProfileActivityV3ZV = ((AbstractC819390VyQ) aCListenerS546S0100000_19.l0).zV();
        if (editProfileActivityV3ZV != null) {
            editProfileActivityV3ZV.Z3(((AbstractC819390VyQ) aCListenerS546S0100000_19.l0).getString(R.string.__res_0x7f11541a), true);
        }
        AccountProxyService.userService().queryUser(((AbstractC819390VyQ) aCListenerS546S0100000_19.l0).f, "BaseEditFragment_showRetryDialog");
        dialogInterface.dismiss();
    }

    public static final void onClick$39(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        SettingAccountAndSafetyActivity settingAccountAndSafetyActivity = (SettingAccountAndSafetyActivity) aCListenerS546S0100000_19.l0;
        ((C0VMG) settingAccountAndSafetyActivity.L.bindService()).LJ(settingAccountAndSafetyActivity, "setting_page", null, new C796520V6h(), true);
        dialogInterface.dismiss();
        SettingAccountAndSafetyActivity.k4(1, "second", "confirm");
    }

    public static final void onClick$43(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        C0VHP c0vhp = C0VHQ.LIZ;
        C0VHL c0vhl = (C0VHL) aCListenerS546S0100000_19.l0;
        c0vhp.LJIIJ(c0vhl.LIZIZ, c0vhl.LJFF, "", false);
        Runnable runnable = ((C0VHL) aCListenerS546S0100000_19.l0).LJI;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void onClick$17(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        C0V7F c0v7f = (C0V7F) aCListenerS546S0100000_19.l0;
        boolean z = false;
        if (c0v7f.LIZJ != Scene.MODIFY_PHONE) {
            Bundle arguments = c0v7f.LIZ.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            BaseAccountFlowFragment baseAccountFlowFragment = ((C0V7F) aCListenerS546S0100000_19.l0).LIZ;
            arguments.putBoolean("can_back_to_last_page", false);
            z = true;
            arguments.putBoolean("before_jump_finish_current", true);
            arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
            baseAccountFlowFragment.notifyResult(arguments, 1);
        }
        C0X1W.LIZ((Dialog) dialogInterface);
        if (!z) {
            ((C0V7F) aCListenerS546S0100000_19.l0).LIZ.GV();
        }
    }

    public static final void onClick$21(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        boolean z;
        Dialog dialog;
        C799570VIa c799570VIa = (C799570VIa) aCListenerS546S0100000_19.l0;
        if (c799570VIa.LIZLLL != Scene.MODIFY_PHONE) {
            Bundle arguments = c799570VIa.LIZ.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            BaseAccountFlowFragment baseAccountFlowFragment = ((C799570VIa) aCListenerS546S0100000_19.l0).LIZ;
            arguments.putBoolean("can_back_to_last_page", false);
            z = true;
            arguments.putBoolean("before_jump_finish_current", true);
            arguments.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
            baseAccountFlowFragment.notifyResult(arguments, 1);
        } else {
            z = false;
        }
        C799570VIa c799570VIa2 = (C799570VIa) aCListenerS546S0100000_19.l0;
        if (dialogInterface instanceof Dialog) {
            dialog = (Dialog) dialogInterface;
        } else {
            dialog = null;
        }
        c799570VIa2.getClass();
        C0X1W.LIZ(dialog);
        c799570VIa2.LJ = false;
        if (!z) {
            c799570VIa2.LIZ.GV();
        }
    }

    public static final void onClick$26(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        String strLIZJ;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", ((SmsLoginInputSmsPadDialog) aCListenerS546S0100000_19.l0).getEnterFrom());
        c793650Uy0.LJFF("enter_method", ((SmsLoginInputSmsPadDialog) aCListenerS546S0100000_19.l0).getEnterMethod());
        c793650Uy0.LJFF("confirm_content", "find_account");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sms_waiting_popup_confirm", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog", "com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog$checkPhoneNumberState$1$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        Context context = ((SmsLoginInputSmsPadDialog) aCListenerS546S0100000_19.l0).getContext();
        C0V9I c0v9iLIZ = C0V9H.LIZ();
        if (c0v9iLIZ == null || (strLIZJ = c0v9iLIZ.LIZJ()) == null) {
            strLIZJ = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Faccount_rebind_auth_verify%2F%3Faid%3D1128%26hide_nav_bar%3D1%26enter_from%3Dsms_login_failed%26append_common_params%3D1%26disable_pop_gesture%3D1";
        }
        SmartRouter.buildRoute(context, strLIZJ).open();
    }

    public static final void onClick$28(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        String strLJ;
        String str;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        C803060VVl c803060VVl = ((PassportRemindFeedDialogTask) aCListenerS546S0100000_19.l0).j;
        if (c803060VVl != null) {
            strLJ = c803060VVl.LJ();
        } else {
            strLJ = null;
        }
        if (Intrinsics.areEqual(strLJ, "default")) {
            str = "left_right";
        } else {
            str = "up_down_3_button";
        }
        eventMapBuilder.appendParam("layout", str);
        eventMapBuilder.appendParam("enter_type", "cancel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bind_notify_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask", "com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask$show$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
    }

    public static final void onClick$31(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        String strLIZLLL;
        String str;
        C802770VUi c802770VUiLIZ;
        C802760VUh c802760VUhLIZJ;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        C0V18 c0v18 = ((C801700VQf) aCListenerS546S0100000_19.l0).b;
        if (c0v18 != null && (c802770VUiLIZ = c0v18.LIZ()) != null && (c802760VUhLIZJ = c802770VUiLIZ.LIZJ()) != null) {
            strLIZLLL = c802760VUhLIZJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (Intrinsics.areEqual(strLIZLLL, "default")) {
            str = "left_right";
        } else {
            str = "up_down_3_button";
        }
        eventMapBuilder.appendParam("layout", str);
        eventMapBuilder.appendParam("enter_type", "cancel");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bind_notify_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor$cancelClickListener$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        TaskCompletionSource<Boolean> taskCompletionSource = ((C801700VQf) aCListenerS546S0100000_19.l0).a;
        if (taskCompletionSource != null) {
            taskCompletionSource.LIZJ(Boolean.FALSE);
        }
    }

    public static final void onClick$42(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        final String strLJ;
        String strLJ2;
        AuthHotsoonFragment authHotsoonFragment = (AuthHotsoonFragment) aCListenerS546S0100000_19.l0;
        authHotsoonFragment.getClass();
        User curUser = C808130VgG.LIZ().getCurUser();
        final String nickname = curUser.getNickname();
        final String strLIZIZ = C808260VgT.LIZIZ(curUser.getAvatarThumb());
        C808270VgU c808270VgUVV = authHotsoonFragment.vV();
        if (c808270VgUVV == null || (strLJ = c808270VgUVV.LJ()) == null) {
            strLJ = "";
        }
        C808140VgH c808140VgH = new C808140VgH(nickname, strLIZIZ, strLJ) { // from class: X.0VgE
            public final String LJII;
            public final String LJIIIIZZ;
            public final String LJIIIZ;

            @Override // X.C808140VgH, X.AbstractC808160VgJ, com.ss.android.ugc.sdk.communication.msg.base.Msg
            public final void LIZIZ(Bundle bundle) {
                super.LIZIZ(bundle);
                bundle.putString("vcd_uid", this.LJII);
                bundle.putString("vcd_username", this.LJIIIIZZ);
                bundle.putString("vcd_avatar_url", this.LJIIIZ);
            }

            {
                super("", nickname, strLIZIZ);
                this.LJII = strLJ;
                this.LJIIIIZZ = nickname;
                this.LJIIIZ = strLIZIZ;
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Jumping to hotsoon uid: ");
        C808270VgU c808270VgUVV2 = authHotsoonFragment.vV();
        if (c808270VgUVV2 != null) {
            strLJ2 = c808270VgUVV2.LJ();
        } else {
            strLJ2 = null;
        }
        sb.append(strLJ2);
        sb.append(", nickname: ");
        sb.append(curUser.getNickname());
        StringBuilderCache.release(sb);
        Object value = authHotsoonFragment.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((InterfaceC808240VgR) value).LIZ(c808140VgH, authHotsoonFragment);
    }

    public static final void onClick$8(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        MobClickCombiner.onEvent((AuthorizeWrapActivity) aCListenerS546S0100000_19.l0, "login", "login_pop_confirm");
        String str = String.format(C0VI5.LIZ, Arrays.copyOf(new Object[]{AppLog.getServerDeviceId()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((AuthorizeWrapActivity) aCListenerS546S0100000_19.l0, "//webview/");
        smartRouteBuildRoute.withParam("url", str);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.open();
        ((AuthorizeWrapActivity) aCListenerS546S0100000_19.l0).finish();
    }

    public static final void onClick$30(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        String strLIZLLL;
        String str;
        C802770VUi c802770VUiLIZ;
        C802760VUh c802760VUhLIZJ;
        C802770VUi c802770VUiLIZ2;
        C802760VUh c802760VUhLIZJ2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        C0V18 c0v18 = ((C801700VQf) aCListenerS546S0100000_19.l0).b;
        String strLIZLLL2 = null;
        if (c0v18 != null && (c802770VUiLIZ2 = c0v18.LIZ()) != null && (c802760VUhLIZJ2 = c802770VUiLIZ2.LIZJ()) != null) {
            strLIZLLL = c802760VUhLIZJ2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (Intrinsics.areEqual(strLIZLLL, "default")) {
            str = "left_right";
        } else {
            str = "up_down_3_button";
        }
        eventMapBuilder.appendParam("layout", str);
        eventMapBuilder.appendParam("enter_type", "direct_logout");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bind_notify_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor$abandonClickListener$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        C801700VQf c801700VQf = (C801700VQf) aCListenerS546S0100000_19.l0;
        TaskCompletionSource<Boolean> taskCompletionSource = c801700VQf.a;
        if (taskCompletionSource != null) {
            C0V18 c0v182 = c801700VQf.b;
            if (c0v182 != null && (c802770VUiLIZ = c0v182.LIZ()) != null && (c802760VUhLIZJ = c802770VUiLIZ.LIZJ()) != null) {
                strLIZLLL2 = c802760VUhLIZJ.LIZLLL();
            }
            taskCompletionSource.LIZJ(Boolean.valueOf(Intrinsics.areEqual(strLIZLLL2, "can_cancel")));
        }
    }

    public static final void onClick$32(ACListenerS546S0100000_19 aCListenerS546S0100000_19, DialogInterface dialogInterface, int i) {
        String strLIZLLL;
        String str;
        C802770VUi c802770VUiLIZ;
        C802760VUh c802760VUhLIZJ;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        C0V18 c0v18 = ((C801700VQf) aCListenerS546S0100000_19.l0).b;
        if (c0v18 != null && (c802770VUiLIZ = c0v18.LIZ()) != null && (c802760VUhLIZJ = c802770VUiLIZ.LIZJ()) != null) {
            strLIZLLL = c802760VUhLIZJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (Intrinsics.areEqual(strLIZLLL, "default")) {
            str = "left_right";
        } else {
            str = "up_down_3_button";
        }
        eventMapBuilder.appendParam("layout", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bind_notify_confirm", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor", "com.ss.android.ugc.aweme.account.service.interceptor.PassportBlockedInterceptor$confirmClickListener$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        if (!AccountProxyService.userService().getCurUser().isPhoneBinded()) {
            ((C0VMG) AccountProxyService.bindService()).LIZIZ(AppMonitor.INSTANCE.getCurrentActivity(), "user_logout", new Bundle(), (C801700VQf) aCListenerS546S0100000_19.l0);
            return;
        }
        TaskCompletionSource<Boolean> taskCompletionSource = ((C801700VQf) aCListenerS546S0100000_19.l0).a;
        if (taskCompletionSource != null) {
            taskCompletionSource.LIZJ(Boolean.FALSE);
        }
    }
}
