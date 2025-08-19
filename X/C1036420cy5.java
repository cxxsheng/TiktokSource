package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cy5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036420cy5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, User user, EventMapBuilder builder) {
        String aid;
        String authorUid;
        String strLIZ;
        String uid;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("action_type", "click");
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        builder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        builder.appendParam("author_id", authorUid);
        if (user != null && (uid = user.getUid()) != null) {
            str = uid;
        }
        builder.appendParam("from_user_id", str);
        if (user != null) {
            strLIZ = C1035290cwG.LIZ(user);
        } else {
            strLIZ = "0";
        }
        builder.appendParam("relation_tag", strLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_action_bar", builder.builder(), "com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedStatisticsUtil", "com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedStatisticsUtil", "mobMentionBottomBarClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
    }

    public static void LIZIZ(Aweme aweme, User user, EventMapBuilder builder) {
        String aid;
        String authorUid;
        String strLIZ;
        String uid;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("action_type", "show");
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        builder.appendParam("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        builder.appendParam("author_id", authorUid);
        if (user != null && (uid = user.getUid()) != null) {
            str = uid;
        }
        builder.appendParam("from_user_id", str);
        if (user != null) {
            strLIZ = C1035290cwG.LIZ(user);
        } else {
            strLIZ = "0";
        }
        builder.appendParam("relation_tag", strLIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mention_action_bar", builder.builder(), "com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedStatisticsUtil", "com.ss.android.ugc.aweme.interaction.mention.feed.ui.MentionFeedStatisticsUtil", "mobMentionBottomBarDisplay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
    }
}
