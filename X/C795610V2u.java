package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795610V2u {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, C795620V2v params) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZLLL("enter_from", params.LIZ);
        c793650Uy0.LIZLLL("enter_method", params.LIZIZ);
        c793650Uy0.LIZLLL("verify_method", params.LIZJ);
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        Boolean bool = params.LIZLLL;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (zBooleanValue) {
                str = "success";
            } else {
                str = "fail";
            }
            c793650Uy0.LIZLLL("status", str);
            if (!zBooleanValue) {
                c793650Uy0.LIZJ(params.LJ, "error_code");
                c793650Uy0.LIZLLL("fail_info", params.LJFF);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountFindPasswordMobUtils", "com.ss.android.ugc.aweme.account.utils.AccountFindPasswordMobUtils", "mobFindPassword", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/utils/AccountFindPasswordMobUtils$FindPasswordParams;)V", "0");
    }
}
