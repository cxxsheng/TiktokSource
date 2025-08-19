package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.privacy.PrivacyType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253521D2d {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme, String mEventType) {
        RelationDynamicLabel relationLabel;
        List<RelationLabelUser> userList;
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        if (!C01BI.LIZ()) {
            CrashlyticsWrapper.log("FamiliarRecommendTagManager", "cannot show reason: !FamiliarRecommendToFriendsShowTagExperiment.enabled()");
            return false;
        }
        if (aweme != null) {
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() && C1074420dxN.LIZ(aweme)) {
                C1074420dxN.LIZIZ(PrivacyType.CLOSE_PERSONAL_RECOMMEND.getValue(), aweme);
            }
            if (TeenModeServiceProxy.INSTANCE.isTeenModeON() && C1074420dxN.LIZ(aweme)) {
                C1074420dxN.LIZIZ(PrivacyType.OPEN_TEEN_MODE.getValue(), aweme);
            }
            if (C1074420dxN.LIZ(aweme) && (relationLabel = aweme.getRelationLabel()) != null && (userList = relationLabel.getUserList()) != null && (!(userList instanceof Collection) || !userList.isEmpty())) {
                Iterator<T> it = userList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    RelationLabelUser relationLabelUser = (RelationLabelUser) it.next();
                    if (relationLabelUser.getFollowStatus() != 2 && !TextUtils.equals(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId())) {
                        C1074420dxN.LIZIZ(PrivacyType.USER_NOT_FRIEND.getValue(), aweme);
                        break;
                    }
                }
            }
        }
        if (C1678280tfL.LIZ()) {
            return true;
        }
        CrashlyticsWrapper.log("FamiliarRecommendTagManager", "cannot show reason: !haveFamiliarRecommendSupervisePreCheck");
        return false;
    }
}
