package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03k6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C970703k6 {
    @JvmStatic
    public static final void LIZ(Aweme aweme, String enterFrom, boolean z) {
        String str;
        String uid;
        Long lValueOf;
        String aid;
        String requestId;
        Long first;
        Pair<Long, Long> pair;
        Pair<Long, Long> pair2;
        User author;
        IRoom room;
        User author2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z) {
            str = "livesdk_live_video_other_people_show";
        } else {
            str = "livesdk_live_video_other_people_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Long second = null;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid);
        if (aweme != null && (author = aweme.getAuthor()) != null && (room = author.getRoom()) != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_at");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        if (aweme != null && (pair2 = aweme.liveAtRoomUserId) != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", first);
        if (aweme != null && (pair = aweme.liveAtRoomUserId) != null) {
            second = pair.getSecond();
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", second);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.liveat.LiveAtMobUtil", "com.ss.android.ugc.aweme.live.liveat.LiveAtMobUtil", "mobLiveAt", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
