package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ep3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107700ep3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        CampaignLogger.INSTANCE.i("CoinTechEventHelper", "playBonusLottie status:".concat(status));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("status", status);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_lottie_bonus_animation", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinLottie", "playBonusLottie", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("status", status);
        c793650Uy0.LJFF(MiPushMessage.KEY_EXTRA, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_lottie_loading", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinLottie", "mobLoadingLottie", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(Long l, String status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("status", status);
        c793650Uy0.LIZJ(l, "duration");
        c793650Uy0.LJFF("style_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_lottie_downloading", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinLottie", "mobDownloadingLottie", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "0");
    }
}
