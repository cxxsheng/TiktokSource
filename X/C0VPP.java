package X;

import Y.ACListenerS546S0100000_19;
import Y.ADListenerS707S0100000_19;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.sdk.account.dialog.AccountButtonStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VPP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPP implements C0VP5 {
    public static final C0VPP LIZ = new C0VPP();

    public static ButtonStyleController.TextColorType LIZIZ(AccountButtonStyle accountButtonStyle) {
        int i = C0VPQ.LIZ[accountButtonStyle.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4) {
                return ButtonStyleController.TextColorType.Negative;
            }
            throw new NoWhenBranchMatchedException();
        }
        return ButtonStyleController.TextColorType.TextReverse;
    }

    public static int LIZJ(AccountButtonStyle accountButtonStyle) {
        int i = C0VPQ.LIZ[accountButtonStyle.ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return 1;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return 0;
    }

    @Override // X.C0VP5
    public final boolean LIZ(C07LF dialogParams) {
        DuxButton positiveButton;
        DuxButton negativeButton;
        Intrinsics.checkNotNullParameter(dialogParams, "dialogParams");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof Context) && currentActivity != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(currentActivity);
            String str = dialogParams.LIZ;
            if (str != null) {
                duxAlertDialogBuilder.title(str);
            }
            String str2 = dialogParams.LIZIZ;
            if (str2 != null) {
                duxAlertDialogBuilder.message(str2);
            }
            C0VP4 c0vp4 = dialogParams.LIZJ;
            if (c0vp4 != null) {
                duxAlertDialogBuilder.LJIIJ(c0vp4.LIZ, new ACListenerS546S0100000_19(c0vp4, 45), LIZIZ(c0vp4.LIZJ));
            }
            C0VP4 c0vp42 = dialogParams.LIZLLL;
            if (c0vp42 != null) {
                duxAlertDialogBuilder.positiveButton(c0vp42.LIZ, new ACListenerS546S0100000_19(c0vp42, 46), LIZIZ(c0vp42.LIZJ));
            }
            duxAlertDialogBuilder.cancelable(dialogParams.LJ);
            duxAlertDialogBuilder.onDismiss(new ADListenerS707S0100000_19(dialogParams, 17));
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            C0VP4 c0vp43 = dialogParams.LIZJ;
            if (c0vp43 != null && c0vp43.LIZJ == AccountButtonStyle.BOLD && (negativeButton = duxAlertDialogBuild.getNegativeButton()) != null) {
                negativeButton.setTypeface(negativeButton.getTypeface(), LIZJ(c0vp43.LIZJ));
            }
            C0VP4 c0vp44 = dialogParams.LIZLLL;
            if (c0vp44 != null && (positiveButton = duxAlertDialogBuild.getPositiveButton()) != null) {
                positiveButton.setTypeface(positiveButton.getTypeface(), LIZJ(c0vp44.LIZJ));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            return true;
        }
        return false;
    }
}
