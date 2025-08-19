package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0M4h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566680M4h {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(FeedItemList feedItemList, String str) {
        List<Aweme> items;
        String strLIZIZ;
        String authorUid;
        Object reviewStatus;
        String authorUid2;
        String str2;
        String aid;
        Object objValueOf;
        String str3;
        User author;
        AwemeStatus status;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            Extra extra = feedItemList.getExtra();
            if (extra != null) {
                strLIZIZ = extra.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            for (Aweme aweme : items) {
                if (CoCreatorUtils.LJFF(aweme)) {
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    if (Intrinsics.areEqual(str, authorUid)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("private_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme));
                    String str4 = "";
                    if (aweme == null || (status = aweme.getStatus()) == null || (reviewStatus = status.getReviewStatus()) == null) {
                        reviewStatus = "";
                    }
                    jSONObject.put("review_status", reviewStatus);
                    if (aweme == null || (authorUid2 = aweme.getAuthorUid()) == null) {
                        authorUid2 = "";
                    }
                    jSONObject.put("author_id", authorUid2);
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    jSONObject.put("profile_uid", str2);
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    jSONObject.put("aweme_id", aid);
                    if (aweme == null) {
                        objValueOf = "";
                    } else {
                        objValueOf = Integer.valueOf(aweme.getAwemeType());
                    }
                    jSONObject.put("aweme_type", objValueOf);
                    String curUserId = AccountProxyService.get().userService().getCurUserId();
                    if (curUserId == null) {
                        curUserId = "";
                    }
                    jSONObject.put("uid", curUserId);
                    if (strLIZIZ != null) {
                        str4 = strLIZIZ;
                    }
                    jSONObject.put("logid", str4);
                    if (aweme != null && (author = aweme.getAuthor()) != null && author.isSecret()) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    jSONObject.put("secret", str3);
                    ApmAgent.monitorEvent("co_creator_others_page", jSONObject, null, null);
                }
            }
        }
    }
}
