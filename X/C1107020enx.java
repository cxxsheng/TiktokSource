package X;

import com.bytedance.android.ug.ILegouAwemeHelperService;
import com.bytedance.android.ug.LegouAwemeHelperServiceDefault;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0enx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107020enx {
    public static final /* synthetic */ C1107020enx LIZ = new C1107020enx();

    public static String LIZ(Aweme aweme) {
        ILegouAwemeHelperService iLegouAwemeHelperServiceLIZIZ;
        Integer extraAdType;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() == 202) {
            return "non_block_opening";
        }
        if (SplashAdServices.getSplashAdService().LJIILL(aweme)) {
            return "ad_brand_opening";
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.api.ev.iv", "isantadd1aw", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!aweme.isOnTimeVideo() && !aweme.isRelieve()) {
            if (C1677560teB.LIZ(aweme)) {
                return "anti_addiction";
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouAwemeHelperService.class, false);
            if (serviceFromMap != null) {
                iLegouAwemeHelperServiceLIZIZ = (ILegouAwemeHelperService) serviceFromMap;
            } else {
                iLegouAwemeHelperServiceLIZIZ = LegouAwemeHelperServiceDefault.LIZIZ();
            }
            if (iLegouAwemeHelperServiceLIZIZ != null) {
                iLegouAwemeHelperServiceLIZIZ.LIZ();
            }
            if (aweme.isLive()) {
                return "live";
            }
            if (C1115570f1k.LIZ(aweme)) {
                return "interact";
            }
            if (aweme.isAvoidGoldPendant) {
                return "leader_new";
            }
            if (C1115570f1k.LIZLLL(aweme)) {
                return "leader";
            }
            if (C1115570f1k.LIZIZ(aweme)) {
                return "gov";
            }
            if (aweme.isStory()) {
                return "story";
            }
            if (aweme.seriesInfo != null) {
                return "playlet";
            }
            if (C1115570f1k.LJ(aweme)) {
                return "longVideo";
            }
            if (C1115570f1k.LJFF(aweme)) {
                return "multiImage";
            }
            try {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (extraAdType = awemeRawAdLIZIZ.getExtraAdType()) != null && extraAdType.intValue() == 1) {
                    if (!CommonAdDataBaseUtils.LJJJJLI(aweme)) {
                        return "dou_plus_except_gd";
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.cam.api.ev.iv", "isdouplu1adexc5gd", "java/lang/Throwable", ProfileManager.VERSION);
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.pricingType == 1) {
                return "pricing";
            }
            try {
                if (aweme.isAd()) {
                    if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
                        if (CommonAdDataBaseUtils.LJJJJLI(aweme)) {
                            return "ad";
                        }
                    } else {
                        return "ad";
                    }
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.cam.api.ev.iv", "iscuawad", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (aweme.isAd()) {
                return "all_ad";
            }
            if (C1115570f1k.LIZJ(aweme)) {
                return "landscape";
            }
            if (C1115570f1k.LJII(aweme)) {
                return "recommend_user";
            }
            if (aweme.getAwemeType() == 117) {
                return "music_card";
            }
            if (C1115570f1k.LJI(aweme)) {
                return "questionnaire";
            }
            if (C1115570f1k.LJIIIIZZ(aweme)) {
                return "search_card";
            }
            if (aweme.getAwemeType() != 121 && aweme.getAwemeType() != 123) {
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return "nearby_card";
        }
        return "anti_addiction";
    }
}
