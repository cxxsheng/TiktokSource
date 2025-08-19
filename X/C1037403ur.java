package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1037403ur {
    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dy_gold_coin_repo_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static C1107600eot LIZ() {
        C1107600eot c1107600eot = null;
        if (!AccountProxyService.userService().isLogin()) {
            return null;
        }
        if (!TextUtils.isEmpty(CrowdIncentiveService.LIZ().getString("crowd_incentive_conf", "")) && CrowdIncentiveService.LIZJ()) {
            return null;
        }
        try {
            c1107600eot = (C1107600eot) GsonUtil.fromJson(LIZIZ().getString("save_coin_conf_new", ""), C1107600eot.class);
            if (c1107600eot != null) {
                c1107600eot.LJJIIZ = true;
                return c1107600eot;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.pen1.coi7", "getCoinConfFromRepo$coin_release", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return c1107600eot;
    }

    public static void LIZJ(C1107600eot c1107600eot) {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        if (LIZ() == null && c1107600eot == null) {
            return;
        }
        try {
            if (c1107600eot == null) {
                LIZIZ().erase("save_coin_conf_new");
            } else if (Intrinsics.areEqual(c1107600eot.LJIJ(), "pendant")) {
                LIZIZ().storeString("save_coin_conf_new", GsonUtil.toJson(c1107600eot));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.pen1.coi7", "saveCoinConf$coin_release", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CoinSpeedExperimentOpen", "saveCoinConf e:" + e);
        }
    }
}
