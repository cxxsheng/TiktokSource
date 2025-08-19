package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VMW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VMW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LIZ(1, "is_account_reveal_failure");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("passport_user_mixed_uid", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.MobAccountUserSyncHelper", "com.ss.android.ugc.aweme.account.utils.MobAccountUserSyncHelper", "mobUserMixedUidWhenCorrectError", "()V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VMW.LIZ(java.lang.String):void");
    }

    public static void LIZIZ(String sdkUid, String accountUid, String str, String reason, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(sdkUid, "sdkUid");
        Intrinsics.checkNotNullParameter(accountUid, "accountUid");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("sdk_uid", sdkUid);
        c793650Uy0.LJFF("account_uid", accountUid);
        c793650Uy0.LJFF(MiPushCommandMessage.KEY_REASON, reason);
        c793650Uy0.LIZ(1, "has_fetched_user");
        if (z) {
            str2 = "success";
        } else {
            str2 = "request_user_error";
        }
        c793650Uy0.LJFF("result", str2);
        if (str == null) {
            str = "unknown";
        }
        c793650Uy0.LJFF("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_user_correct_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.MobAccountUserSyncHelper", "com.ss.android.ugc.aweme.account.utils.MobAccountUserSyncHelper", "mobUserCorrectResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }
}
