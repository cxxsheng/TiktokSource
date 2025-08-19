package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689430txK {
    public static String LIZ = "click";

    public static void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
        eventMapBuilderNewBuilder.appendParam("enter_from", c2384211IEu.LJIILLIIL());
        eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", c2384211IEu.LJIILLIIL());
        eventMapBuilderNewBuilder.appendParam("is_medium_video_page", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("previous_page", c2384211IEu.LJJ());
        eventMapBuilderNewBuilder.appendParam("is_landscape_mode_entrance", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("full_screen_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "mobFullScreenEntranceClick", "()V", "0");
    }

    public static void LIZ(int i, String authorID, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(authorID, "authorID");
        if (!z) {
            str = "mediumvideo_author_show";
        } else {
            str = "mediumvideo_author_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C2384211IEu.LIZIZ.LJIILLIIL());
        eventMapBuilderNewBuilder.appendParam("author_id", authorID);
        eventMapBuilderNewBuilder.appendParam("rank", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "mobAuthorShowOrClick", "(Ljava/lang/String;IZ)V", "0");
    }

    public static void LIZJ(int i, Aweme aweme, boolean z) {
        String str;
        String first;
        String second;
        int duration;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Pair<String, String> pairLIZIZ = C1689420txJ.LIZIZ(aweme);
        if (!z) {
            str = "history_watch_video_show";
        } else {
            str = "history_watch_video_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C2384211IEu.LIZIZ.LJIILLIIL());
        String str2 = "";
        if (pairLIZIZ == null || (first = pairLIZIZ.getFirst()) == null) {
            first = "";
        }
        eventMapBuilderNewBuilder.appendParam("data_type", first);
        if (pairLIZIZ == null || (second = pairLIZIZ.getSecond()) == null) {
            second = "";
        }
        eventMapBuilderNewBuilder.appendParam("id", second);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        eventMapBuilderNewBuilder.appendParam("item_duration", String.valueOf(duration / 1000));
        String strValueOf = String.valueOf(aweme.getAwemeType());
        if (strValueOf != null) {
            str2 = strValueOf;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", str2);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(aweme.getRequestId());
        if (strLIZIZ == null) {
            strLIZIZ = aweme.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("rank", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "mobHistoryShowOrClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;IZ)V", "0");
    }
}
