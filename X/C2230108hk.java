package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2230108hk {
    public static final void LIZIZ(InterfaceC1659530tB6 feedContext) {
        String string;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        long j = C2229908hi.LIZ(feedContext.getFragmentP()).d;
        if (j <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String msg = "stopRecordTime, with onPausePlay, duration = " + jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2229908hi.LIZ(feedContext.getFragmentP()).d = 0L;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", feedContext.getFeedParamP().getEventType());
        Aweme currentItem = feedContext.feedDataContext().getCurrentItem();
        if (currentItem != null) {
            linkedHashMap.put("group_id", currentItem.getAid());
            linkedHashMap.put("author_id", currentItem.getAuthorUid());
        }
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
        ISimPlayer iSimPlayerLLIIJLIL = feedContext.feedPlayerContext().LJIIJ().LLIIJLIL();
        if (iSimPlayerLLIIJLIL != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            string = Float.valueOf(videoInfoProvider.getSpeed()).toString();
        } else {
            string = null;
        }
        linkedHashMap.put("speed_mode", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pause_mode_play_time", linkedHashMap, "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.utils.PlayerCtrlMobExtKt", "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.utils.PlayerCtrlMobExtKt", "mobPauseModePlayTime", "(Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;)V", ProfileManager.VERSION);
    }

    public static final void LIZ(FeedVideoPlayerCtrlModeManager.ExitPlayerCtrlModeType type, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(type, "type");
        long j = C2229908hi.LIZ(feedContext.getFragmentP()).c;
        if (j <= 0) {
            return;
        }
        C2229908hi.LIZ(feedContext.getFragmentP()).c = 0L;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        String msg = "mobExitPauseMode, delta = " + jCurrentTimeMillis + ", type = " + type;
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", feedContext.getFeedParamP().getEventType());
        Aweme currentItem = feedContext.feedDataContext().getCurrentItem();
        if (currentItem != null) {
            linkedHashMap.put("group_id", currentItem.getAid());
            linkedHashMap.put("author_id", currentItem.getAuthorUid());
        }
        linkedHashMap.put("enter_method", type.getType());
        linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_pause_mode", linkedHashMap, "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.utils.PlayerCtrlMobExtKt", "com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.utils.PlayerCtrlMobExtKt", "mobExitPauseMode", "(Lcom/ss/android/ugc/aweme/feed/plato/core/IFeedContext;Lcom/ss/android/ugc/aweme/feed/plato/business/mlvideo/playermode/FeedVideoPlayerCtrlModeManager$ExitPlayerCtrlModeType;)V", ProfileManager.VERSION);
    }
}
