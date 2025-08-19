package X;

import android.text.TextUtils;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398360Fct {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(User user, String enterFrom) {
        String uid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!C215000lV.LIZ || ThreadUtils.isMainThread() || user == null) {
            return;
        }
        int i = 1;
        if (user.followStatusErrCode != 1 || (uid = user.getUid()) == null || uid.length() == 0 || Intrinsics.areEqual(uid, "0") || Intrinsics.areEqual(uid, GeckoXAdapter.INVALID_BUCKET_ID) || TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMUser user2 = IMProxy.get().getContactService().getUser(uid, user.getSecUid(), "user_follow_status_error", false);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        int followStatus = user.getFollowStatus();
        if (user2 != null) {
            user.setFollowStatus(user2.getFollowStatus());
        } else {
            i = 0;
        }
        user.followStatusErrCode = 0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("uid", uid);
        eventMapBuilderNewBuilder.appendParam("find_in_db", i);
        eventMapBuilderNewBuilder.appendParam("original_follow_status", followStatus);
        eventMapBuilderNewBuilder.appendParam("final_follow_status", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_status_net_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.FollowStatusErrorManager", "com.ss.android.ugc.aweme.utils.FollowStatusErrorManager", "updateFollowStatusByDB", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
    }
}
