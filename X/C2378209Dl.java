package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mob.LVideoTipClickEvent;
import com.ss.android.ugc.aweme.mob.LVideoTipShowEvent;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2378209Dl {
    public static final C2378209Dl LIZ = new C2378209Dl();

    public final void onVideoCardShowEvent(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_card_show", (Map<String, String>) LIZ(aweme), "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "onVideoCardShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public final void onHighLightPlayEvent(Aweme aweme) {
        String str;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "aweme_feed_highlight");
        eventMapBuilderNewBuilder.appendParam("highlight_item_id", C1695730u7U.LJIIIZ(aweme));
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            str = albumInfoStruct.awemeId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_item_id", str);
        eventMapBuilderNewBuilder.appendParam("episode_item_id", aweme.getAid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("highlight_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "onHighLightPlayEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static Map LIZ(Aweme aweme) {
        int i;
        Long lValueOf;
        EpisodeInfoStructNew episodeInfoStructNew;
        AlbumInfoStruct albumInfoStruct;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            i = albumInfoStruct.groupSource;
        } else {
            i = -1;
        }
        eventMapBuilderNewBuilder.appendParam("group_source", i);
        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
        if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null) {
            lValueOf = Long.valueOf(episodeInfoStructNew.episodeType);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("episode_type", C0G0D.LJII(lValueOf));
        eventMapBuilderNewBuilder.appendParam("album_id", C2378609Dp.LJFF(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C2378609Dp.LJI(aweme));
        eventMapBuilderNewBuilder.appendParam("insert_task_id", aweme.libfinsertTaskId);
        eventMapBuilderNewBuilder.appendParam("boost_task_id", aweme.boostHistoryId);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("recommend_type", C2378609Dp.LIZLLL(aweme));
        eventMapBuilderNewBuilder.appendParam("lv_payment_status", C1695730u7U.LJIIJ(aweme));
        eventMapBuilderNewBuilder.appendParam("payment_type", String.valueOf(C1695730u7U.LJIIJJI(aweme)));
        eventMapBuilderNewBuilder.appendParam("free_type", C2379609Dz.LIZJ(aweme));
        eventMapBuilderNewBuilder.appendParam("is_lvideo_tickets", C1695730u7U.LJJIJ(aweme));
        eventMapBuilderNewBuilder.appendParam("highlight_id", C1695730u7U.LJIIIIZZ(aweme));
        eventMapBuilderNewBuilder.appendParam("highlight_item_id", C1695730u7U.LJIIIZ(aweme));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public static void LIZIZ(Aweme aweme, String introType) {
        String authorUid;
        Intrinsics.checkNotNullParameter(introType, "introType");
        LVideoTipClickEvent lVideoTipClickEvent = new LVideoTipClickEvent();
        lVideoTipClickEvent.LJJI("homepage_hot");
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        lVideoTipClickEvent.LJJ(authorUid);
        lVideoTipClickEvent.LJJIJIIJI(C1695730u7U.LJJIJLIJ(aweme));
        lVideoTipClickEvent.LJJIIJ(introType);
        lVideoTipClickEvent.LJJIIZI(AccountProxyService.userService().isLogin());
        C2378609Dp.LIZIZ(lVideoTipClickEvent, aweme);
        lVideoTipClickEvent.post();
    }

    public static void LIZJ(Aweme aweme, String introType) {
        String authorUid;
        Intrinsics.checkNotNullParameter(introType, "introType");
        LVideoTipShowEvent lVideoTipShowEvent = new LVideoTipShowEvent();
        lVideoTipShowEvent.LJJI("homepage_hot");
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        lVideoTipShowEvent.LJJ(authorUid);
        lVideoTipShowEvent.LJJIJIIJI(C1695730u7U.LJJIJLIJ(aweme));
        lVideoTipShowEvent.LJJIIJ(introType);
        lVideoTipShowEvent.LJJIIZI(AccountProxyService.userService().isLogin());
        C2378609Dp.LIZIZ(lVideoTipShowEvent, aweme);
        lVideoTipShowEvent.post();
    }

    public final void onFollowEvent(Aweme aweme, String uid) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(LIZ(aweme));
        mutableMap.put("to_user_id", uid);
        mutableMap.put("author_id", aweme.getAuthorUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "onFollowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public final void onVideoCardClickEvent(Aweme aweme, String actionType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(LIZ(aweme));
        mutableMap.put("act_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_card_click", (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "com.ss.android.ugc.aweme.feed.formatlvideo.utils.FormatFeedEventTracker", "onVideoCardClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
