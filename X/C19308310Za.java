package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19308310Za {
    public Integer LIZ;
    public Integer LIZIZ;

    public final void LIZIZ(User user, boolean z) {
        if (user != null) {
            int followStatus = user.getFollowStatus();
            Integer num = this.LIZ;
            if (num != null && followStatus == num.intValue()) {
                int followerStatus = user.getFollowerStatus();
                Integer num2 = this.LIZIZ;
                if (num2 != null && followerStatus == num2.intValue()) {
                    return;
                }
            }
            this.LIZ = Integer.valueOf(user.getFollowStatus());
            this.LIZIZ = Integer.valueOf(user.getFollowerStatus());
            LIZ(user, "follow_entrance_show", z);
        }
    }

    public static void LIZ(User user, String str, boolean z) {
        int followStatus;
        if (user == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
        String uid = user.getUid();
        String str2 = "";
        if (uid == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (!C19315810an.LIZIZ(user) && C19315810an.LJIIJ(user)) {
            followStatus = 3;
        } else if (C19315810an.LJIIIIZZ(user)) {
            followStatus = 0;
        } else {
            followStatus = user.getFollowStatus();
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        if (!C19315810an.LIZJ(user) && !C19315810an.LJIIIZ(user)) {
            if (C19315810an.LIZIZ(user)) {
                str2 = "followed";
            } else if (C19315810an.LJIIIIZZ(user)) {
                str2 = "requested";
            } else if (C19315810an.LJFF(user)) {
                str2 = "follow";
            }
        } else {
            str2 = "mutual_follow";
        }
        eventMapBuilderNewBuilder.appendParam("type", str2);
        eventMapBuilderNewBuilder.appendParam("is_small_screen", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.header.UserProfileBtnMobHelper", "com.ss.android.ugc.aweme.profile.ui.header.UserProfileBtnMobHelper", "tryMobFollowBtn", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Z)V", "0");
    }
}
