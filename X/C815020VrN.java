package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0VrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815020VrN {
    public static int LIZIZ(VideoItemParams videoItemParams) {
        if ((!AggregatedPlayerRefactorExperiment.LJ(videoItemParams) && videoItemParams.LJJJLIIL()) || C21621719cq.LJIIZILJ(videoItemParams)) {
            return 8;
        }
        return 0;
    }

    public static void LIZ(User user, boolean z, long j) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("anchor_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(j));
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_head");
        if (z) {
            str = "live_on";
        } else {
            str = "live_off";
        }
        eventMapBuilderNewBuilder.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_status_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.helper.FeedFunctionHelper", "com.ss.android.ugc.aweme.feed.quick.helper.FeedFunctionHelper", "reportStatusChange", "(Lcom/ss/android/ugc/aweme/profile/model/User;ZJ)V", ProfileManager.VERSION);
    }
}
