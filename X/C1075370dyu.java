package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0dyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075370dyu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme) {
        String uid;
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("to_status", 2);
        eventMapBuilderNewBuilder.appendParam("speed_method", "long_press");
        eventMapBuilderNewBuilder.appendParam("speed_position", "page_show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelMultiSpeedMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelMultiSpeedMobHelper", "mobChangeSpeedMode", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LIZIZ(long j, Context context, Aweme aweme) {
        String uid;
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("to_status", 2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "side_long_press");
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        eventMapBuilderNewBuilder.appendParam("duration", j);
        String str = ProfileManager.VERSION;
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", ProfileManager.VERSION);
        if (!FeedPinchService.INSTANCE.isPinchStableView(context, "homepage_mediumvideo")) {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_mode_play_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelMultiSpeedMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelMultiSpeedMobHelper", "mobSpeedModePlayTime", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;JLandroid/content/Context;)V", "0");
    }
}
