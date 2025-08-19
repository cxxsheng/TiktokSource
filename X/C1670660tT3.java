package X;

import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayWithHaveCopyrightConfig;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.service.RelationService;

/* renamed from: X.0tT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670660tT3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null || aweme.isLive() || aweme.getAwemeType() == 68 || C21629519e6.LJJIJL(aweme)) {
            return false;
        }
        if ((aweme.isAd() && !CommonAdDataBaseUtils.LJJJJL(aweme)) || aweme.getAwemeType() == 108 || aweme.getAwemeType() == 147 || (C21629519e6.LJJLIIIJLJLI(aweme) | aweme.isStory()) || aweme.getAwemeType() == -1 || aweme.isMeteor() || aweme.isNotPaidSeries()) {
            return false;
        }
        if (C1692800u2l.LJII(aweme)) {
            return true;
        }
        if ((C1693080u3D.LIZLLL(aweme) && !C1693090u3E.LJIIJ(aweme) && C1693080u3D.LIZLLL(aweme) && !C1693080u3D.LJIIIZ(aweme)) || RelationService.INSTANCE.isRecUserBigCard(aweme) || aweme.getVideo() == null || aweme.isWithPromotionalMusic()) {
            return false;
        }
        if (BgPlayWithHaveCopyrightConfig.LIZ() && (status = aweme.getStatus()) != null && status.listenVideoStatus == 1) {
            return false;
        }
        if (aweme.getAwemeType() != 0 && aweme.getAwemeType() != 61 && ((!C1693080u3D.LJIIJJI(aweme) || C1693080u3D.LIZLLL(aweme)) && !MusicCardExtKt.LIZIZ(aweme))) {
            return false;
        }
        return true;
    }
}
