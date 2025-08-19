package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5619020w {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, User user, String enterFrom, String actionType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        String groupIdForMob = aweme.getGroupIdForMob();
        if (groupIdForMob == null) {
            groupIdForMob = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
        String string = Integer.valueOf(user.getFollowStatus()).toString();
        if (string == null) {
            string = "0";
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_feed_video_cover", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.mention.list.mob.MentionListMobHelper", "com.ss.android.ugc.aweme.interaction.mention.list.mob.MentionListMobHelper", "mobMentionVideoCover", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
