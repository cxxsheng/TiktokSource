package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795650V2y {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C795640V2x data) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        String str2 = data.LIZ;
        String str3 = data.LIZIZ;
        boolean z2 = data.LIZJ;
        int i = data.LIZLLL;
        String str4 = data.LJ;
        String str5 = data.LJFF;
        String str6 = data.LJI;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", str2);
        c793650Uy0.LJFF("enter_method", str3);
        if (str6.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (AccountProxyService.userService().hasCurUserSetPassword()) {
                str6 = "reset";
            } else {
                str6 = "initial";
            }
        }
        c793650Uy0.LJFF("type", str6);
        if (z2) {
            str = "success";
        } else {
            str = "fail";
        }
        c793650Uy0.LJFF("status", str);
        c793650Uy0.LIZ(i, "error_code");
        c793650Uy0.LJFF("fail_info", str4);
        if (str5.length() > 0) {
            c793650Uy0.LIZLLL(Scene.SCENE_SERVICE, str5);
        }
        c793650Uy0.LJFF("uid_type", AccountMobHelper.LIZLLL());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        String str7 = C0VIP.LIZIZ;
        if (StringUtilsKt.isNonNullOrEmpty(str7)) {
            c793650Uy0.LIZLLL("trace_id", str7);
        }
        if (AccountProxyService.userService().isBusinessAccount()) {
            c793650Uy0.LIZLLL("operator_id", AccountProxyService.userService().getOperatorUserInfo().LJ());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_password_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountPasswordMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountPasswordMobHelper", "passwordResult", "(Lcom/ss/android/ugc/aweme/account/utils/AccountPasswordMobHelper$PasswordMobResultData;)V", "0");
    }

    public static void LIZ(String enterFrom, String enterMethod, String scene, String type) {
        boolean z;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("enter_method", enterMethod);
        if (type.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (AccountProxyService.userService().hasCurUserSetPassword()) {
                type = "reset";
            } else {
                type = "initial";
            }
        }
        c793650Uy0.LJFF("type", type);
        c793650Uy0.LJFF("uid_type", AccountMobHelper.LIZLLL());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        String str = C0VIP.LIZIZ;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            c793650Uy0.LIZLLL("trace_id", str);
        }
        if (scene.length() > 0) {
            c793650Uy0.LIZLLL(Scene.SCENE_SERVICE, scene);
        }
        if (AccountProxyService.userService().isBusinessAccount()) {
            c793650Uy0.LIZLLL("operator_id", AccountProxyService.userService().getOperatorUserInfo().LJ());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_password_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountPasswordMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountPasswordMobHelper", "passwordNotify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String enterFrom, String enterMethod, String scene, String type) {
        boolean z;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("enter_method", enterMethod);
        if (type.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (AccountProxyService.userService().hasCurUserSetPassword()) {
                type = "reset";
            } else {
                type = "initial";
            }
        }
        c793650Uy0.LJFF("type", type);
        if (scene.length() > 0) {
            c793650Uy0.LIZLLL(Scene.SCENE_SERVICE, scene);
        }
        c793650Uy0.LJFF("uid_type", AccountMobHelper.LIZLLL());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        String str = C0VIP.LIZIZ;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            c793650Uy0.LIZLLL("trace_id", str);
        }
        if (AccountProxyService.userService().isBusinessAccount()) {
            c793650Uy0.LIZLLL("operator_id", AccountProxyService.userService().getOperatorUserInfo().LJ());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_password_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountPasswordMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountPasswordMobHelper", "passwordSubmit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
