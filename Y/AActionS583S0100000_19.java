package Y;

import X.C0V4D;
import X.C0V4E;
import X.C0V4F;
import X.C0V4G;
import X.C0V5M;
import X.C0VA9;
import X.C0VBW;
import X.C0VBY;
import X.C0X1W;
import X.C794840Uzv;
import X.C794850Uzw;
import X.C821200W3f;
import X.RunnableC796380V5t;
import android.app.Dialog;
import android.text.Editable;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MediatorLiveData;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.services.scheduling.ServiceConfigurationProvider;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.lark.LarkAuthCodeLoginFragment;
import com.ss.android.ugc.aweme.account.business.login.open.DouyinOpenViewModel;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.modifymobile.UnbindSafePhoneFragment;
import com.ss.android.ugc.aweme.account.business.network.errorhandler.HighRiskPhoneChangeBindErrorHandler;
import com.ss.android.ugc.aweme.account.business.onekey.AccountOneKeyLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyLogicFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindHalfScreenFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyForceBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.password.AccountOverseasSetPasswordFragment;
import com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment;
import com.ss.android.ugc.aweme.account.business.password.UpdatePasswordFragment;
import com.ss.android.ugc.aweme.account.business.password.VerifyPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailFindPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.EmailPasswordLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.AccountPhonePasswordContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.FindPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.ResetPasswordByTicketFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.VerifyUnreliableDeviceFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.FindPasswordPadDialog;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputSmsFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog;
import com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment;
import com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyLoginPadFragment;
import com.ss.android.ugc.aweme.account.business.qrsms.QrSmsLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView$notifyTick$1;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.verify.VerifyInputCodeFragment;
import com.ss.android.ugc.aweme.account.business.verify.VerifyPhonePasswordFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class AActionS583S0100000_19 implements Action {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void run$100(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((Function0) aActionS583S0100000_19.l0).invoke();
    }

    public static final /* synthetic */ void run$16(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((Function0) aActionS583S0100000_19.l0).invoke();
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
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
            case 31:
                run$31(this);
                break;
            case 32:
                run$32(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                run$33(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                run$34(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                run$35(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                run$36(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                run$37(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                run$38(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                run$39(this);
                break;
            case 40:
                run$40(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                run$41(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                run$42(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                run$43(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                run$44(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                run$45(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                run$46(this);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                run$47(this);
                break;
            case 48:
                run$48(this);
                break;
            case 49:
                run$49(this);
                break;
            case 50:
                run$50(this);
                break;
            case 51:
                run$51(this);
                break;
            case 52:
                run$52(this);
                break;
            case 53:
                run$53(this);
                break;
            case 54:
                run$54(this);
                break;
            case 55:
                run$55(this);
                break;
            case 56:
                run$56(this);
                break;
            case 57:
                run$57(this);
                break;
            case 58:
                run$58(this);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                run$59(this);
                break;
            case 60:
                run$60(this);
                break;
            case 61:
                run$61(this);
                break;
            case BaseNotice.CREATOR /* 62 */:
                run$62(this);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                run$63(this);
                break;
            case 64:
                run$64(this);
                break;
            case 65:
                run$65(this);
                break;
            case 66:
                run$66(this);
                break;
            case 67:
                run$67(this);
                break;
            case 68:
                run$68(this);
                break;
            case 69:
                run$69(this);
                break;
            case 70:
                run$70(this);
                break;
            case 71:
                run$71(this);
                break;
            case 72:
                run$72(this);
                break;
            case 73:
                run$73(this);
                break;
            case 74:
                run$74(this);
                break;
            case 75:
                run$75(this);
                break;
            case 76:
                run$76(this);
                break;
            case 77:
                run$77(this);
                break;
            case 78:
                run$78(this);
                break;
            case 79:
                run$79(this);
                break;
            case 80:
                run$80(this);
                break;
            case 81:
                run$81(this);
                break;
            case 82:
                run$82(this);
                break;
            case 83:
                run$83(this);
                break;
            case 84:
                run$84(this);
                break;
            case 85:
                run$85(this);
                break;
            case 86:
                run$86(this);
                break;
            case 87:
                run$87(this);
                break;
            case 88:
                run$88(this);
                break;
            case 89:
                run$89(this);
                break;
            case 90:
                run$90(this);
                break;
            case 91:
                run$91(this);
                break;
            case 92:
                run$92(this);
                break;
            case 93:
                run$93(this);
                break;
            case 94:
                run$94(this);
                break;
            case 95:
                run$95(this);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                run$96(this);
                break;
            case 97:
                run$97(this);
                break;
            case 98:
                run$98(this);
                break;
            case 99:
                run$99(this);
                break;
            case 100:
                run$100(this);
                break;
            case 101:
                run$101(this);
                break;
        }
    }

    public static final void run$0(AActionS583S0100000_19 aActionS583S0100000_19) {
        Disposable disposable = ((ServiceConfigurationProvider) aActionS583S0100000_19.l0).LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$1(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ((Dialog) ((LarkAuthCodeLoginFragment) aActionS583S0100000_19.l0).T.getValue());
    }

    public static final void run$101(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((FavoriteGenericEffectViewModel) aActionS583S0100000_19.l0).p = FavoriteGenericEffectViewModel.LoadingEvent.NONE;
    }

    public static final void run$17(AActionS583S0100000_19 aActionS583S0100000_19) {
        Function0<Unit> function0 = ((C794850Uzw) aActionS583S0100000_19.l0).LJIIJ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$19(AActionS583S0100000_19 aActionS583S0100000_19) {
        Function0<Unit> function0 = ((C794840Uzv) aActionS583S0100000_19.l0).LJII;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$21(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((OneKeyBindAfterThirdPartyLoginFragment) aActionS583S0100000_19.l0).U);
    }

    public static final void run$22(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((OneKeyBindFragment) aActionS583S0100000_19.l0).S);
    }

    public static final void run$23(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((OneKeyBindHalfScreenFragment) aActionS583S0100000_19.l0).R);
    }

    public static final void run$24(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((OneKeyForceBindFragment) aActionS583S0100000_19.l0).S);
    }

    public static final void run$25(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((C0VBY) aActionS583S0100000_19.l0).f2329O);
    }

    public static final void run$26(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((C0VBY) aActionS583S0100000_19.l0).f2329O);
    }

    public static final void run$30(AActionS583S0100000_19 aActionS583S0100000_19) {
        OneKeyLoginPadDialog oneKeyLoginPadDialog = (OneKeyLoginPadDialog) aActionS583S0100000_19.l0;
        oneKeyLoginPadDialog.interceptByOneKeyReq = false;
        C0X1W.LIZ(oneKeyLoginPadDialog.oneKeyLoginLoadingDialog);
    }

    public static final void run$31(AActionS583S0100000_19 aActionS583S0100000_19) {
        OneKeyLoginPadDialog oneKeyLoginPadDialog = (OneKeyLoginPadDialog) aActionS583S0100000_19.l0;
        if (!oneKeyLoginPadDialog.interceptByOneKeyReq) {
            C0X1W.LIZ(oneKeyLoginPadDialog.oneKeyLoginLoadingDialog);
        }
    }

    public static final void run$32(AActionS583S0100000_19 aActionS583S0100000_19) {
        OneKeyLoginPadDialog oneKeyLoginPadDialog = (OneKeyLoginPadDialog) aActionS583S0100000_19.l0;
        if (!oneKeyLoginPadDialog.interceptByOneKeyReq) {
            C0X1W.LIZ(oneKeyLoginPadDialog.oneKeyLoginLoadingDialog);
        }
    }

    public static final void run$34(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0VBW c0vbw = (C0VBW) aActionS583S0100000_19.l0;
        if (!c0vbw.e) {
            c0vbw.c.setValue(AccountActionState.NORMAL);
        }
    }

    public static final void run$39(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((C0VBY) aActionS583S0100000_19.l0).f2329O);
    }

    public static final void run$42(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = ((AccountOverseasSetPasswordFragment) aActionS583S0100000_19.l0).S;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$43(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = ((AccountOverseasSetPasswordFragment) aActionS583S0100000_19.l0).S;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$48(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = ((AccountOverseasEmailFindPasswordFragment) aActionS583S0100000_19.l0).M;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$49(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((AccountOverseasEmailFindPasswordFragment) aActionS583S0100000_19.l0).T);
    }

    public static final void run$50(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((AccountOverseasEmailInputCodeContainerFragment) aActionS583S0100000_19.l0).T);
    }

    public static final void run$51(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = ((AccountOverseasEmailInputEmailContainerFragment) aActionS583S0100000_19.l0).T;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$52(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((EmailPasswordLoginFragmentV2) aActionS583S0100000_19.l0).P0);
    }

    public static final void run$53(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = ((AccountOverseasEmailInputCodeContainerFragment) aActionS583S0100000_19.l0).M;
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$59(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonTW = ((AccountPhonePasswordContainerFragment) aActionS583S0100000_19.l0).tW();
        if (duxAccountActionButtonTW != null) {
            duxAccountActionButtonTW.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$64(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((AccountSmsInputCodeContainerFragment) aActionS583S0100000_19.l0).H0);
    }

    public static final void run$65(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((AccountSmsInputCodeContainerFragment) aActionS583S0100000_19.l0).H0);
    }

    public static final void run$68(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((BaseSmsLoginInputSmsLogic) aActionS583S0100000_19.l0).T);
    }

    public static final void run$69(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((BaseSmsLoginInputSmsLogic) aActionS583S0100000_19.l0).T);
    }

    public static final void run$74(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonUW = ((AccountSmsInputCodeContainerFragment) aActionS583S0100000_19.l0).uW();
        if (duxAccountActionButtonUW != null) {
            duxAccountActionButtonUW.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$75(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonUW = ((AccountSmsInputCodeContainerFragment) aActionS583S0100000_19.l0).uW();
        if (duxAccountActionButtonUW != null) {
            duxAccountActionButtonUW.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$78(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((SmsLoginInputSmsPadDialog) aActionS583S0100000_19.l0).sendCodeLoadingDialog);
    }

    public static final void run$8(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((UnbindSafePhoneFragment) aActionS583S0100000_19.l0).L);
    }

    public static final void run$85(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ(((QrSmsLoginPadDialog) aActionS583S0100000_19.l0).getSendCodeLoadingDialog());
    }

    public static final void run$87(AActionS583S0100000_19 aActionS583S0100000_19) {
        C0X1W.LIZ((Dialog) ((AccountQrSmsLoginContainerFragment) aActionS583S0100000_19.l0).P2.getValue());
    }

    public static final void run$91(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((TrustedEnvViewModel) aActionS583S0100000_19.l0).c.setValue(AccountActionState.NORMAL);
    }

    public static final void run$97(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((TaskCompletionSource) aActionS583S0100000_19.l0).LIZJ(new Pair(Boolean.FALSE, null));
    }

    public static final void run$98(AActionS583S0100000_19 aActionS583S0100000_19) {
        Function0<Unit> function0 = ((C821200W3f) aActionS583S0100000_19.l0).LJI;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$99(AActionS583S0100000_19 aActionS583S0100000_19) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) aActionS583S0100000_19.l0, null);
    }

    public static final void run$10(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4D) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$11(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4D) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$12(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4D) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$13(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4D) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$14(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((ModifyMobileInputPhoneFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$15(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((ModifyMobileInputPhoneFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        ((ModifyMobileInputPhoneFragment) aActionS583S0100000_19.l0).hideLoading();
    }

    public static final void run$2(AActionS583S0100000_19 aActionS583S0100000_19) {
        AccountLog.LIZJ("DouyinOpenViewModel", "share login finish");
        ((DouyinOpenViewModel) aActionS583S0100000_19.l0).d.setValue(Boolean.FALSE);
        ((DouyinOpenViewModel) aActionS583S0100000_19.l0).c = false;
    }

    public static final void run$20(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((DuxAccountActionButton) ((BaseOneKeyLogicFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.one_key_login)).setState(AccountActionState.NORMAL);
        BaseOneKeyLogicFragment baseOneKeyLogicFragment = (BaseOneKeyLogicFragment) aActionS583S0100000_19.l0;
        baseOneKeyLogicFragment.Z = false;
        C0X1W.LIZ(baseOneKeyLogicFragment.W);
    }

    public static final void run$27(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonOW;
        AccountOneKeyLoginContainerFragment accountOneKeyLoginContainerFragment = (AccountOneKeyLoginContainerFragment) aActionS583S0100000_19.l0;
        if (!accountOneKeyLoginContainerFragment.L0 && (duxAccountActionButtonOW = accountOneKeyLoginContainerFragment.oW()) != null) {
            duxAccountActionButtonOW.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$28(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonOW;
        AccountOneKeyLoginContainerFragment accountOneKeyLoginContainerFragment = (AccountOneKeyLoginContainerFragment) aActionS583S0100000_19.l0;
        if (!accountOneKeyLoginContainerFragment.L0 && (duxAccountActionButtonOW = accountOneKeyLoginContainerFragment.oW()) != null) {
            duxAccountActionButtonOW.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$29(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonOW = ((AccountOneKeyLoginContainerFragment) aActionS583S0100000_19.l0).oW();
        if (duxAccountActionButtonOW != null) {
            duxAccountActionButtonOW.setState(AccountActionState.NORMAL);
        }
        ((AccountOneKeyLoginContainerFragment) aActionS583S0100000_19.l0).L0 = false;
    }

    public static final void run$3(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4D) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$33(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((C0VBW) aActionS583S0100000_19.l0).c.setValue(AccountActionState.NORMAL);
        ((C0VBW) aActionS583S0100000_19.l0).e = false;
    }

    public static final void run$35(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((C0VBW) aActionS583S0100000_19.l0).c.setValue(AccountActionState.NORMAL);
        ((C0VBW) aActionS583S0100000_19.l0).e = false;
    }

    public static final void run$4(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4D) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$40(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((DuxAccountActionButton) ((UpdatePasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.NORMAL);
    }

    public static final void run$41(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((DuxAccountActionButton) ((UpdatePasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.NORMAL);
    }

    public static final void run$44(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((SetPasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.iqu);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$45(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((SetPasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.iqu);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$46(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((VerifyPasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$47(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((VerifyPasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$5(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((DuxAccountActionButton) ((C0V4D) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.NORMAL);
    }

    public static final void run$55(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((SafeMobileBindFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$56(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BasePhonePasswordLogic) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$57(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((FindPasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$58(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((VerifyUnreliableDeviceFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id._3___res_0x7f0ac48c);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$6(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((ModifyMobileInputPhoneFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        ((ModifyMobileInputPhoneFragment) aActionS583S0100000_19.l0).hideLoading();
    }

    public static final void run$60(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((ResetPasswordByTicketFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$61(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((FindPasswordPadDialog) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.iqu);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$62(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((PhonePasswordLoginPadDialog) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$63(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((ResetPasswordByTicketFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$66(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseSmsLoginInputSmsLogic) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        ((BaseSmsLoginInputSmsLogic) aActionS583S0100000_19.l0).refreshClickableViews(0);
    }

    public static final void run$67(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseSmsLoginInputSmsLogic) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        ((BaseSmsLoginInputSmsLogic) aActionS583S0100000_19.l0).refreshClickableViews(0);
    }

    public static final void run$7(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((DuxAccountActionButton) ((ModifyMobileInputPhoneFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_v_res_0x7f0a786e)).setState(AccountActionState.NORMAL);
    }

    public static final void run$70(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((PhoneSmsBindAfterThirdPartyLoginFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$71(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((PhoneSmsBindInputPhoneFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$72(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((PhoneSmsBindInputSmsFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$73(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((PhoneSmsForceBindFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$76(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4G) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$77(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((SmsLoginInputSmsPadDialog) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$79(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((DuxAccountActionButton) ((UpSmsLoginFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.kib)).setEnabled(true);
    }

    public static final void run$80(AActionS583S0100000_19 aActionS583S0100000_19) {
        View view_$_findCachedViewById = ((UpSmsLoginFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.kib);
        final UpSmsLoginFragment upSmsLoginFragment = (UpSmsLoginFragment) aActionS583S0100000_19.l0;
        TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0V1Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0X1W.LIZ(upSmsLoginFragment.M);
            }
        });
    }

    public static final void run$81(AActionS583S0100000_19 aActionS583S0100000_19) {
        View view_$_findCachedViewById = ((UpSmsLoginFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.kib);
        final UpSmsLoginFragment upSmsLoginFragment = (UpSmsLoginFragment) aActionS583S0100000_19.l0;
        TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0V1Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0X1W.LIZ(upSmsLoginFragment.M);
            }
        });
    }

    public static final void run$82(AActionS583S0100000_19 aActionS583S0100000_19) {
        View view_$_findCachedViewById = ((UpSmsLoginFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.kib);
        final UpSmsLoginFragment upSmsLoginFragment = (UpSmsLoginFragment) aActionS583S0100000_19.l0;
        TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0V1f
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0X1W.LIZ(upSmsLoginFragment.M);
            }
        });
    }

    public static final void run$84(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((QrSmsLoginPadDialog) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.ynd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$86(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonYW = ((AccountQrSmsLoginContainerFragment) aActionS583S0100000_19.l0).yW();
        if (duxAccountActionButtonYW != null) {
            duxAccountActionButtonYW.setState(AccountActionState.NORMAL);
        }
        ((AccountQrSmsLoginContainerFragment) aActionS583S0100000_19.l0).XW();
    }

    public static final void run$88(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButtonYW = ((AccountQrSmsLoginContainerFragment) aActionS583S0100000_19.l0).yW();
        if (duxAccountActionButtonYW != null) {
            duxAccountActionButtonYW.setState(AccountActionState.NORMAL);
        }
        ((AccountQrSmsLoginContainerFragment) aActionS583S0100000_19.l0).XW();
    }

    public static final void run$89(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((SubAccountMobileBindFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$9(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4F) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$90(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((CreateSubAccountFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.bgz);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$92(AActionS583S0100000_19 aActionS583S0100000_19) {
        ((DuxAccountActionButton) ((TwiceAccountConfirmFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.r_k_res_0x7f0a7863)).setState(AccountActionState.NORMAL);
    }

    public static final void run$94(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((C0V4E) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$95(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((VerifyPhonePasswordFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$96(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((VerifyInputCodeFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$18(AActionS583S0100000_19 aActionS583S0100000_19) {
        ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = (ModifyMobileInputPhoneFragment) ((HighRiskPhoneChangeBindErrorHandler) aActionS583S0100000_19.l0).LIZ;
        if (modifyMobileInputPhoneFragment != null) {
            AccountActionState state = AccountActionState.NORMAL;
            Intrinsics.checkNotNullParameter(state, "state");
            View view_$_findCachedViewById = modifyMobileInputPhoneFragment._$_findCachedViewById(R.id.r_v_res_0x7f0a786e);
            if (view_$_findCachedViewById != null) {
                TimonTransmit.android_view_View_post(view_$_findCachedViewById, new RunnableC796380V5t(modifyMobileInputPhoneFragment, state));
            }
        }
    }

    public static final void run$36(AActionS583S0100000_19 aActionS583S0100000_19) {
        BaseOneKeyLogicFragment baseOneKeyLogicFragment = (BaseOneKeyLogicFragment) aActionS583S0100000_19.l0;
        if (!baseOneKeyLogicFragment.Z) {
            C0X1W.LIZ(baseOneKeyLogicFragment.W);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseOneKeyLogicFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.one_key_login);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.NORMAL);
            }
        }
    }

    public static final void run$37(AActionS583S0100000_19 aActionS583S0100000_19) {
        BaseOneKeyLogicFragment baseOneKeyLogicFragment = (BaseOneKeyLogicFragment) aActionS583S0100000_19.l0;
        if (!baseOneKeyLogicFragment.Z) {
            C0X1W.LIZ(baseOneKeyLogicFragment.W);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseOneKeyLogicFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.one_key_login);
            if (duxAccountActionButton != null) {
                duxAccountActionButton.setState(AccountActionState.NORMAL);
            }
        }
    }

    public static final void run$38(AActionS583S0100000_19 aActionS583S0100000_19) {
        BaseOneKeyLogicFragment baseOneKeyLogicFragment = (BaseOneKeyLogicFragment) aActionS583S0100000_19.l0;
        if (!baseOneKeyLogicFragment.Z) {
            C0X1W.LIZ(baseOneKeyLogicFragment.W);
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseOneKeyLogicFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.one_key_login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$54(AActionS583S0100000_19 aActionS583S0100000_19) {
        MediatorLiveData<String> mediatorLiveData;
        Editable text;
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((BaseEmailPasswordLogic) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setState(AccountActionState.NORMAL);
        }
        BaseEmailPasswordLogic baseEmailPasswordLogic = (BaseEmailPasswordLogic) aActionS583S0100000_19.l0;
        C0V5M c0v5m = baseEmailPasswordLogic.T;
        if (c0v5m != null && (mediatorLiveData = c0v5m.b) != null) {
            EditText editTextPW = baseEmailPasswordLogic.pW();
            if (editTextPW != null) {
                text = editTextPW.getText();
            } else {
                text = null;
            }
            mediatorLiveData.setValue(String.valueOf(text));
        }
    }

    public static final void run$83(AActionS583S0100000_19 aActionS583S0100000_19) {
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) ((PushVerifyLoginPadFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.u97);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(true);
        }
        DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) ((PushVerifyLoginPadFragment) aActionS583S0100000_19.l0)._$_findCachedViewById(R.id.u97);
        if (duxAccountActionButton2 != null) {
            duxAccountActionButton2.setState(AccountActionState.NORMAL);
        }
    }

    public static final void run$93(AActionS583S0100000_19 aActionS583S0100000_19) {
        AccountCountDownView accountCountDownView = (AccountCountDownView) aActionS583S0100000_19.l0;
        accountCountDownView.f.LIZ(new AccountCountDownView$notifyTick$1(accountCountDownView, 0));
        AccountCountDownView accountCountDownView2 = (AccountCountDownView) aActionS583S0100000_19.l0;
        accountCountDownView2.e = true;
        ((TextView) accountCountDownView2.LIZ(R.id.u4)).setText(accountCountDownView2.b);
        C0VA9.LIZIZ((TextView) accountCountDownView2.LIZ(R.id.u4));
        accountCountDownView2.LIZ(R.id.u4).setVisibility(0);
        accountCountDownView2.LIZ(R.id.e9m).setVisibility(8);
        TextView textView = accountCountDownView2.f8448m;
        if (textView != null) {
            ViewExtensionsKt.makeGone(textView);
        }
    }

    public AActionS583S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AActionS583S0100000_19(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
