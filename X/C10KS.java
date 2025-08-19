package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.10KS, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10KS {
    public final Set<String> LIZ = new LinkedHashSet();

    public static void LIZ(Aweme aweme, String str, String str2) {
        Long lValueOf;
        String str3;
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("tab_name", "familiar_recommend_tab");
        eventMapBuilderNewBuilder.appendParam("group_id", C21629519e6.LJFF(aweme));
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getDiggCount());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("like_cnt", lValueOf);
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        if (ProfileCoverDiggTintExp.LIZ()) {
            if (aweme.getUserDigg() == 1) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_liked", str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_recommend_tab_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils", "com.ss.android.ugc.aweme.social.familiarrecommend.FamiliarRecommendUtils$MobHelper$FeedListItem", "mob", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
