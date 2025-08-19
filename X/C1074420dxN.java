package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074420dxN {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        RelationDynamicLabel relationLabel;
        RelationDynamicLabel relationLabel2;
        List<RelationLabelUser> userList;
        String string;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && relationLabel.getType() == 75 && (relationLabel2 = aweme.getRelationLabel()) != null && (userList = relationLabel2.getUserList()) != null) {
            if ((userList instanceof Collection) && userList.isEmpty()) {
                return false;
            }
            for (RelationLabelUser relationLabelUser : userList) {
                if (relationLabelUser != null) {
                    string = Long.valueOf(relationLabelUser.getUid()).toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(string, AccountProxyService.userService().getCurUserId())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void LIZIZ(int i, Aweme aweme) {
        String aid;
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("privacy_type", i);
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        if (aweme != null && (requestId = aweme.getRequestId()) != null) {
            str = requestId;
        }
        eventMapBuilderNewBuilder.appendParam("log_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_recommend_privacy_map", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommend.privacy.FamiliarRecommendPrivacyMapUtils", "com.ss.android.ugc.aweme.feed.recommend.privacy.FamiliarRecommendPrivacyMapUtils", "mobPrivacyMap", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
    }
}
