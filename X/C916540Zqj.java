package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C916540Zqj {
    public static C916590Zqo LIZIZ() {
        return BottomGuideWidget.C.getValue();
    }

    public static String LIZ(Room room) {
        EpisodeMod episodeMod;
        if (room != null) {
            if (!room.isMediaRoom()) {
                PaidLiveData paidLiveData = room.paidLiveData;
                if (paidLiveData != null && paidLiveData.paidType == 1) {
                    return UGCMonitor.EVENT_COMMENT;
                }
                EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
                if (episodeExtraInfo != null && (episodeMod = episodeExtraInfo.mod) != null && episodeMod.episodeStage > 0) {
                    return UGCMonitor.EVENT_COMMENT;
                }
            } else {
                return UGCMonitor.EVENT_COMMENT;
            }
        }
        int i = LIZIZ().LIZJ;
        int i2 = BottomGuideWidget.B;
        if (i == 1) {
            return "interact";
        }
        if (i == 2) {
            return UGCMonitor.EVENT_COMMENT;
        }
        if (i == 3) {
            return "like";
        }
        return "";
    }

    public static void LIZJ(Aweme aweme, VHPreviewContext vHPreviewContext, int i, HashMap extra) {
        Room room;
        String ownerUserIdString;
        Long lValueOf;
        String str;
        Object requestId;
        Object objValueOf;
        Object obj;
        boolean z;
        String str2;
        String str3;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo2;
        String str4;
        PaidLiveData paidLiveData;
        EpisodeExtraInfo episodeExtraInfo3;
        EpisodeMod episodeMod2;
        EpisodeExtraInfo episodeExtraInfo4;
        EpisodeExtraInfo episodeExtraInfo5;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Integer numValueOf = null;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            room = AwemeUtilsKt.toRoom(liveRoom);
        } else {
            room = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        if (vHPreviewContext != null) {
            str = vHPreviewContext.j;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            requestId = 0;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        String str5 = "";
        if (room == null || (episodeExtraInfo5 = room.episodeExtra) == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(episodeExtraInfo5.id);
        }
        eventMapBuilderNewBuilder.appendParam("vs_episode_id", objValueOf);
        if (room == null || (episodeExtraInfo4 = room.episodeExtra) == null || (obj = episodeExtraInfo4.groupId) == null) {
            obj = "";
        }
        eventMapBuilderNewBuilder.appendParam("vs_ep_group_id", obj);
        if (room != null && room.isMediaRoom()) {
            z = true;
        } else {
            z = false;
        }
        String str6 = "0";
        if (!z && (room == null || (((paidLiveData = room.paidLiveData) == null || paidLiveData.paidType != 1) && ((episodeExtraInfo3 = room.episodeExtra) == null || (episodeMod2 = episodeExtraInfo3.mod) == null || episodeMod2.episodeStage <= 0)))) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_vs", str2);
        if (room != null && (episodeExtraInfo2 = room.episodeExtra) != null && (str4 = episodeExtraInfo2.seasonId) != null) {
            str5 = str4;
        }
        eventMapBuilderNewBuilder.appendParam("vs_season_id", str5);
        if (room != null && (episodeExtraInfo = room.episodeExtra) != null && (episodeMod = episodeExtraInfo.mod) != null) {
            numValueOf = Integer.valueOf(episodeMod.episodeStage);
        }
        eventMapBuilderNewBuilder.appendParam("vs_episode_stage", numValueOf);
        if (room != null && (numLIZIZ2 = C916400ZqV.LIZIZ(room)) != null && numLIZIZ2.intValue() == 2) {
            str3 = "portrait";
        } else {
            str3 = "landscape";
        }
        eventMapBuilderNewBuilder.appendParam("vs_screen_type", str3);
        if (room != null && (numLIZIZ = C916400ZqV.LIZIZ(room)) != null && numLIZIZ.intValue() == 2) {
            str6 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("vs_is_portraid_content", str6);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extra);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        int i2 = BottomGuideWidget.B;
        if (i == 1) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_preview_guide_show", mapBuilder, "com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget", "com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget$Companion", "logBottomGuide", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/bytedance/livesdk/preview/viewmodel/VHPreviewContext;ILjava/util/HashMap;)V", "0");
        } else if (i == 2) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_preview_guide_click", mapBuilder, "com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget", "com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget$Companion", "logBottomGuide", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/bytedance/livesdk/preview/viewmodel/VHPreviewContext;ILjava/util/HashMap;)V", "0");
        } else {
            if (i != 3) {
                return;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_preview_guide_close", mapBuilder, "com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget", "com.ss.android.ugc.aweme.feed.widget.bottomguide.BottomGuideWidget$Companion", "logBottomGuide", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/bytedance/livesdk/preview/viewmodel/VHPreviewContext;ILjava/util/HashMap;)V", "0");
        }
    }
}
