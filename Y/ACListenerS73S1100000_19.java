package Y;

import O.O;
import X.C0V9H;
import X.C0V9I;
import X.C0VMG;
import X.C1279010jHM;
import X.C793650Uy0;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ACListenerS73S1100000_19 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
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
        }
    }

    public ACListenerS73S1100000_19(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$0(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        ((AccountSmsInputCodeContainerFragment) aCListenerS73S1100000_19.l1).oW(aCListenerS73S1100000_19.s0, "btn", "back");
    }

    public static final void onClick$1(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        ((AccountSmsInputCodeContainerFragment) aCListenerS73S1100000_19.l1).oW(aCListenerS73S1100000_19.s0, "btns", "back");
    }

    public static final void onClick$3(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        ((BaseSmsLoginInputSmsLogic) aCListenerS73S1100000_19.l1).YV(aCListenerS73S1100000_19.s0, "btn", "back");
    }

    public static final void onClick$4(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        ((BaseSmsLoginInputSmsLogic) aCListenerS73S1100000_19.l1).YV(aCListenerS73S1100000_19.s0, "btns", "back");
    }

    public static final void onClick$7(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        String str = aCListenerS73S1100000_19.s0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notify_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bond_phone_alert_bond", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bind.BindGuideUtils", "com.ss.android.ugc.aweme.bind.BindGuideUtils", "mobBond", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) ((Context) aCListenerS73S1100000_19.l1), "", null, null);
    }

    public static final void onClick$2(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        String strLIZJ;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", ((AccountSmsInputCodeContainerFragment) aCListenerS73S1100000_19.l1).getEnterFrom());
        c793650Uy0.LJFF("enter_method", ((AccountSmsInputCodeContainerFragment) aCListenerS73S1100000_19.l1).getEnterMethod());
        c793650Uy0.LJFF("confirm_content", "find_account");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sms_waiting_popup_confirm", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment", "com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment$checkPhoneNumberState$1$1$3", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        ((AccountSmsInputCodeContainerFragment) aCListenerS73S1100000_19.l1).oW(aCListenerS73S1100000_19.s0, "btns", "find_account");
        Context context = ((AccountSmsInputCodeContainerFragment) aCListenerS73S1100000_19.l1).getContext();
        C0V9I c0v9iLIZ = C0V9H.LIZ();
        if (c0v9iLIZ == null || (strLIZJ = c0v9iLIZ.LIZJ()) == null) {
            strLIZJ = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Faccount_rebind_auth_verify%2F%3Faid%3D1128%26hide_nav_bar%3D1%26enter_from%3Dsms_login_failed%26append_common_params%3D1%26disable_pop_gesture%3D1";
        }
        SmartRouter.buildRoute(context, strLIZJ).open();
    }

    public static final void onClick$5(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        String strLIZJ;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", ((BaseSmsLoginInputSmsLogic) aCListenerS73S1100000_19.l1).getEnterFrom());
        c793650Uy0.LJFF("enter_method", ((BaseSmsLoginInputSmsLogic) aCListenerS73S1100000_19.l1).getEnterMethod());
        c793650Uy0.LJFF("confirm_content", "find_account");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sms_waiting_popup_confirm", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic$checkPhoneNumberState$1$1$3", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        ((BaseSmsLoginInputSmsLogic) aCListenerS73S1100000_19.l1).YV(aCListenerS73S1100000_19.s0, "btns", "find_account");
        Context context = ((BaseSmsLoginInputSmsLogic) aCListenerS73S1100000_19.l1).getContext();
        C0V9I c0v9iLIZ = C0V9H.LIZ();
        if (c0v9iLIZ == null || (strLIZJ = c0v9iLIZ.LIZJ()) == null) {
            strLIZJ = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Faccount_rebind_auth_verify%2F%3Faid%3D1128%26hide_nav_bar%3D1%26enter_from%3Dsms_login_failed%26append_common_params%3D1%26disable_pop_gesture%3D1";
        }
        SmartRouter.buildRoute(context, strLIZJ).open();
    }

    public static final void onClick$6(ACListenerS73S1100000_19 aCListenerS73S1100000_19, DialogInterface dialogInterface, int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", aCListenerS73S1100000_19.s0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("realname_verify_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.verify.RealNameServiceImpl", "com.ss.android.ugc.aweme.verify.RealNameServiceImpl$showRealNameDialogWithIcon$1", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        if (AccountProxyService.userService().getCurUser() != null && AccountProxyService.userService().getCurUser().getBindPhone() != null) {
            String bindPhone = AccountProxyService.userService().getCurUser().getBindPhone();
            Intrinsics.checkNotNull(bindPhone);
            if (bindPhone.length() == 0) {
                ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) aCListenerS73S1100000_19.l1, null, null, null);
                return;
            }
        }
        String strC = O.C(C1279010jHM.LIZ((Activity) aCListenerS73S1100000_19.l1), "&enter_from=", O.C("awe_lite_", aCListenerS73S1100000_19.s0));
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        LiveOuterService.LLLLLLIL().LLL().LIZ(strC, new Bundle(), (Activity) aCListenerS73S1100000_19.l1);
    }
}
