package X;

import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPauseBottomWordExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.ugc.aweme.RelatedVideoInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0XdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857380XdV {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme, String str) {
        RelatedVideoInfo relatedVideoInfo;
        if (aweme == null || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode() || !ComplianceServiceProvider.businessService().isPersonalRecommendOn() || aweme.isSeriesAweme() || (((relatedVideoInfo = aweme.relatedVideoInfo) != null && relatedVideoInfo.relatedType == 1) || aweme.isCopyRightLongVideo() || aweme.isAd() || aweme.isStory() || !DetailPagePanelConfig.LIZIZ() || !DppPauseBottomWordExp.LJFF(str))) {
            return false;
        }
        if (DppPauseBottomWordExp.LIZJ() == 1) {
            C857320XdP.LIZ.getClass();
            if (!C857320XdP.LIZIZ()) {
                return false;
            }
        }
        List<Integer> allowAwemeTypes = DppPauseBottomWordExp.LJ().getAllowAwemeTypes();
        if (allowAwemeTypes == null) {
            allowAwemeTypes = CollectionsKt__CollectionsKt.arrayListOf(0, 4, 55, 61);
        }
        if (!allowAwemeTypes.contains(Integer.valueOf(aweme.getAwemeType()))) {
            return false;
        }
        return true;
    }
}
