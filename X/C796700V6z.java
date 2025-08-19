package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0V6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796700V6z {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LIZIZ(BaseAccountFlowFragment fragment, String smsCode) {
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        if (!LIZ) {
            LIZ = true;
            if (smsCode.length() == 4) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            Intrinsics.checkNotNull(c793650Uy0);
            fragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("fill_scene", "login_phone_sms"), TuplesKt.to("is_copy", str)));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fill_verification_code", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper$TraceMob", "mobLoginInputSms", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZ(BaseAccountFlowFragment fragment, String inputRawPhoneNumber, String fillScene) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(inputRawPhoneNumber, "inputRawPhoneNumber");
        Intrinsics.checkNotNullParameter(fillScene, "fillScene");
        if (!LIZIZ) {
            LIZIZ = true;
            String str = ProfileManager.VERSION;
            if (!StringsKt__StringsJVMKt.startsWith$default(inputRawPhoneNumber, ProfileManager.VERSION, false, 2, null)) {
                str = "0";
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            Intrinsics.checkNotNull(c793650Uy0);
            fragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("fill_scene", fillScene), TuplesKt.to("fill_number_one", str)));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("fill_phone_number", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper$TraceMob", "mobLoginInputPhone", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
