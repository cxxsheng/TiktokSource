package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VOO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VOO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String clickType, int i, boolean z, boolean z2, String errorMsg, int i2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZ(i, "source");
        c793650Uy0.LJFF("click_type", clickType);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        c793650Uy0.LJFF("status", str);
        if (z2) {
            str2 = "yes";
        } else {
            str2 = "no";
        }
        c793650Uy0.LJFF("is_pass", str2);
        c793650Uy0.LIZ(i2, "error_code");
        c793650Uy0.LJFF("fail_info", errorMsg);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_certification_window_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountCertificationMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountCertificationMobHelper", "mobCertificationResult", "(ILjava/lang/String;ZZILjava/lang/String;)V", "0");
    }
}
