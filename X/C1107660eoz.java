package X;

import O.O;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107660eoz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Boolean bool, String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        CampaignLogger.INSTANCE.i("CoinTechEventHelper", O.C("startTaskDone reqFrom:", reqFrom));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("occasion", reqFrom);
        c793650Uy0.LIZJ(bool, "can_retry");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_tech_task_done_req", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinTask", "startTaskDone", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    public static void LIZ(C1033403uD c1033403uD, Boolean bool) {
        String str;
        if (c1033403uD == null) {
            str = "fail";
        } else if (c1033403uD.LIZLLL() != 0) {
            str = "status_code_not_0";
        } else if (c1033403uD.LIZIZ().LIZIZ()) {
            str = "need_retry";
        } else if (Intrinsics.areEqual(c1033403uD.LIZIZ().LIZ(), Boolean.TRUE)) {
            str = "coin_stop_user";
        } else {
            String strLJI = c1033403uD.LIZ().LJI();
            if (strLJI != null && strLJI.length() != 0) {
                if (c1033403uD.LIZ().LJFF() != null && c1033403uD.LIZ().LJFF().longValue() > 0) {
                    str = "success";
                } else {
                    str = "unknown";
                }
            } else {
                str = "next_token_null";
            }
        }
        CampaignLogger.INSTANCE.i("CoinTechEventHelper", "endGetTask result:".concat(str));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("result", str);
        c793650Uy0.LIZJ(bool, "can_retry");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_tech_task_start_callback", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinTask", "endGetTask", "(Lcom/ss/android/ugc/campaign/coin/task/CoinTaskResponse;Ljava/lang/Boolean;)V", "0");
    }

    public static void LIZIZ(C1033403uD c1033403uD, Boolean bool) {
        String str;
        if (c1033403uD == null) {
            str = "fail";
        } else if (c1033403uD.LIZLLL() != 0) {
            str = "status_code_not_0";
        } else if (c1033403uD.LIZIZ().LIZIZ()) {
            str = "need_retry";
        } else {
            String strLJI = c1033403uD.LIZ().LJI();
            if (strLJI != null && strLJI.length() != 0) {
                Integer numLIZJ = c1033403uD.LIZ().LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() > 0) {
                    if (c1033403uD.LIZ().LJFF() != null && c1033403uD.LIZ().LJFF().longValue() > 0) {
                        str = "success";
                    } else {
                        str = "unknown";
                    }
                } else {
                    str = "gold_amount_illegal";
                }
            } else {
                str = "next_token_null";
            }
        }
        CampaignLogger.INSTANCE.i("CoinTechEventHelper", "endTaskDone result:".concat(str));
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("result", str);
        c793650Uy0.LIZJ(bool, "can_retry");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_tech_task_done_callback", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.CoinTechEventHelper", "com.ss.android.ugc.campaign.tech.CoinTechEventHelper$CoinTask", "endTaskDone", "(Lcom/ss/android/ugc/campaign/coin/task/CoinTaskResponse;Ljava/lang/Boolean;)V", "0");
    }
}
