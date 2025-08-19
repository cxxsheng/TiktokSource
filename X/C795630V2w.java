package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795630V2w {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom, String enterMethod, String verifyScene, HashMap map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(verifyScene, "verifyScene");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("enter_method", enterMethod);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("verify_scene", verifyScene);
        c793650Uy0.LJ(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_verify_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.verify.VerifyMobHelper", "com.ss.android.ugc.aweme.account.business.verify.VerifyMobHelper", "mobNotify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZJ(String enterFrom, String enterMethod, String verifyScene, HashMap map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(verifyScene, "verifyScene");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("enter_method", enterMethod);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("verify_scene", verifyScene);
        c793650Uy0.LJ(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_verify_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.verify.VerifyMobHelper", "com.ss.android.ugc.aweme.account.business.verify.VerifyMobHelper", "mobSubmit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LIZIZ(String enterFrom, String enterMethod, boolean z, int i, String str, String verifyScene, HashMap map) {
        String str2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(verifyScene, "verifyScene");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("enter_method", enterMethod);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("verify_scene", verifyScene);
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        c793650Uy0.LJFF("status", str2);
        if (!z) {
            c793650Uy0.LIZ(i, "error_code");
            if (str == null) {
                str = "";
            }
            c793650Uy0.LIZLLL("fail_info", str);
        }
        c793650Uy0.LJ(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_verify_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.verify.VerifyMobHelper", "com.ss.android.ugc.aweme.account.business.verify.VerifyMobHelper", "mobResult", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }
}
