package X;

import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797470V9y {
    public static void LIZLLL(Integer num) {
        int iIntValue;
        String str;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 1) {
            str = "multi_account";
        } else {
            str = "single_account";
        }
        c793650Uy0.LIZLLL("check_process_type", str);
        if (num != null && num.intValue() > 1) {
            c793650Uy0.LIZJ(num, "unbind_account_cnt");
        }
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_check_confirm_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity", "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity$Companion", "mobTwiceAccountDialogShow", "(Ljava/lang/Integer;)V", "0");
    }

    public static void LIZ(Integer num, String clickType) {
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (num != null && num.intValue() > 1) {
            str = "multi_account";
        } else {
            str = "single_account";
        }
        c793650Uy0.LIZLLL("check_process_type", str);
        c793650Uy0.LIZLLL("click_type", clickType);
        if (Intrinsics.areEqual(clickType, "unbind")) {
            c793650Uy0.LIZJ(num, "unbind_account_cnt");
        }
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_check_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity", "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity$Companion", "mobTwiceAccountClick", "(Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void LIZIZ(Integer num, String clickType) {
        int iIntValue;
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 1) {
            str = "multi_account";
        } else {
            str = "single_account";
        }
        c793650Uy0.LIZLLL("check_process_type", str);
        if (num != null && num.intValue() > 1) {
            c793650Uy0.LIZJ(num, "unbind_account_cnt");
        }
        c793650Uy0.LIZLLL("click_type", clickType);
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_check_confirm_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity", "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity$Companion", "mobTwiceAccountDialogClick", "(Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void LIZJ(CommonRequestResponse response, Integer num) {
        int iIntValue;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(response, "response");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > 1) {
            str = "multi_account";
        } else {
            str = "single_account";
        }
        c793650Uy0.LIZLLL("check_process_type", str);
        if (num != null && num.intValue() > 1) {
            c793650Uy0.LIZJ(num, "unbind_account_cnt");
        }
        if (response.success) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        c793650Uy0.LIZLLL("status", str2);
        if (!response.success) {
            c793650Uy0.LIZ(response.error, "error_code");
            c793650Uy0.LIZLLL("fail_info", response.errorMsg);
        }
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_check_confirm_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity", "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity$Companion", "mobTwiceAccountDialogResult", "(Lcom/bytedance/sdk/account/api/response/CommonRequestResponse;Ljava/lang/Integer;)V", "0");
    }
}
