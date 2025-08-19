package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667330tNg {
    public static boolean LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (C1667320tNf.LIZ(videoItemParams) || !C1679590thS.LIZ.LIZ() || videoItemParams.LJIJ() < 12 || !AccountProxyService.userService().isLogin() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return false;
        }
        QuestionCardFrequencyControl.LIZ.getClass();
        QuestionCardFrequencyControl.LJIIIZ();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || aweme.interactCard == null) {
            return false;
        }
        if (aweme.getAwemeType() != 0 && !C1671410tUG.LIZLLL(aweme)) {
            return false;
        }
        if (QuestionCardFrequencyControl.LIZLLL.contains(aweme.getAid())) {
            return true;
        }
        if (QuestionCardFrequencyControl.LJ.contains(aweme.getAid())) {
            return false;
        }
        return QuestionCardFrequencyControl.LIZIZ();
    }
}
