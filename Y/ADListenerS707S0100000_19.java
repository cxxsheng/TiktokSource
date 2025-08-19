package Y;

import X.C07LF;
import X.C806930VeK;
import X.C856560XcB;
import X.C856600XcF;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ug.legacy.material.MaterialRetryGuideDialog;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.business.ban.BannedDialogActivity;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.modifymobile.DYUnbindMobileActivity;
import com.ss.android.ugc.aweme.account.business.popview.LoginAndContactGuideDialog;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.live.LiveDummyTransparentActivity;
import com.ss.android.ugc.aweme.mobile.v3.ui.EditGenderAndAgeAfterLoginFragment;
import com.ss.android.ugc.aweme.profile.ui.SwitchAccountTransitionActivity;
import com.ss.android.ugc.aweme.setting.ui.SettingAccountAndSafetyActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ADListenerS707S0100000_19 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
            case 13:
                onDismiss$13(this, dialogInterface);
                break;
            case 14:
                onDismiss$14(this, dialogInterface);
                break;
            case 15:
                onDismiss$15(this, dialogInterface);
                break;
            case 16:
                onDismiss$16(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onDismiss$17(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$11(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ((C856600XcF) aDListenerS707S0100000_19.l0).LIZIZ();
    }

    public static final void onDismiss$15(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ((SwitchAccountTransitionActivity) aDListenerS707S0100000_19.l0).finish();
    }

    public static final void onDismiss$17(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ((C07LF) aDListenerS707S0100000_19.l0).getClass();
    }

    public static final void onDismiss$3(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ((BaseDYLoginActivity) aDListenerS707S0100000_19.l0).finish();
    }

    public static final void onDismiss$8(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ((C856600XcF) aDListenerS707S0100000_19.l0).LIZIZ();
    }

    public static final void onDismiss$9(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ((C856600XcF) aDListenerS707S0100000_19.l0).LIZIZ();
    }

    public ADListenerS707S0100000_19(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ((MaterialRetryGuideDialog) aDListenerS707S0100000_19.l0).getOnDismiss().invoke();
    }

    public static final void onDismiss$1(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        ALog.i("MaterialNormalizePopup", "onDismiss is called.");
        ((Function0) aDListenerS707S0100000_19.l0).invoke();
    }

    public static final void onDismiss$10(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        Function0<Unit> function0 = ((C806930VeK) aDListenerS707S0100000_19.l0).LJIIJ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$12(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer observer = (Observer) aDListenerS707S0100000_19.l0;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
    }

    public static final void onDismiss$13(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        LiveDummyTransparentActivity liveDummyTransparentActivity = (LiveDummyTransparentActivity) aDListenerS707S0100000_19.l0;
        int i = LiveDummyTransparentActivity.a;
        liveDummyTransparentActivity.finish();
    }

    public static final void onDismiss$14(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        EditGenderAndAgeAfterLoginFragment editGenderAndAgeAfterLoginFragment = (EditGenderAndAgeAfterLoginFragment) aDListenerS707S0100000_19.l0;
        editGenderAndAgeAfterLoginFragment.l = null;
        editGenderAndAgeAfterLoginFragment.k = null;
        editGenderAndAgeAfterLoginFragment.xV();
    }

    public static final void onDismiss$16(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        QmiHandler.removeCallbacksAndMessages2(((SettingAccountAndSafetyActivity) aDListenerS707S0100000_19.l0).Q, null);
    }

    public static final void onDismiss$2(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        BannedDialogActivity bannedDialogActivity = (BannedDialogActivity) aDListenerS707S0100000_19.l0;
        if (bannedDialogActivity.h) {
            bannedDialogActivity.Z3();
        }
    }

    public static final void onDismiss$4(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        DYUnbindMobileActivity dYUnbindMobileActivity = (DYUnbindMobileActivity) aDListenerS707S0100000_19.l0;
        if (!dYUnbindMobileActivity.h) {
            dYUnbindMobileActivity.finish();
        }
    }

    public static final void onDismiss$5(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        Function0 function0 = (Function0) aDListenerS707S0100000_19.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$6(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        Function0 function0 = (Function0) aDListenerS707S0100000_19.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$7(ADListenerS707S0100000_19 aDListenerS707S0100000_19, DialogInterface dialogInterface) {
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
            C856560XcB c856560XcB = C856560XcB.LIZIZ;
            String str = ((LoginAndContactGuideDialog) aDListenerS707S0100000_19.l0).getStateWrapper().LIZIZ;
            if (str == null) {
                str = "LoginAndContactGuideRegistry";
            }
            c856560XcB.LIZ(str, ((LoginAndContactGuideDialog) aDListenerS707S0100000_19.l0).popViewCloseType);
        }
    }
}
