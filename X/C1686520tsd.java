package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686520tsd {
    public static final void LIZJ(Aweme aweme, String str) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_player_release", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobPlayerRelease", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJ(Aweme aweme, String str) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        eventMapBuilderNewBuilder.appendParam("is_in_channel", Boolean.valueOf(C1292660jdN.LIZ()));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_video_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobVideoFinish", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJII(Aweme aweme, String str) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        eventMapBuilderNewBuilder.appendParam("is_in_channel", Boolean.valueOf(C1292660jdN.LIZ()));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_video_play_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobVideoPlayError", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZIZ(Aweme aweme, Integer num, String str) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        eventMapBuilderNewBuilder.appendParam("invoke_reason", num);
        eventMapBuilderNewBuilder.appendParam("is_in_channel", Boolean.valueOf(C1292660jdN.LIZ()));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_invoke_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobInvokePlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/Integer;)V", ProfileManager.VERSION);
    }

    public static final void LIZLLL(String str, Aweme aweme, int i) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, i);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_unbind_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobUnbindError", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    public static final void LJFF(Aweme aweme, long j, String str) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        eventMapBuilderNewBuilder.appendParam("is_in_channel", Boolean.valueOf(C1292660jdN.LIZ()));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_video_pause", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobVideoPause", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;J)V", ProfileManager.VERSION);
    }

    public static final void LJI(String str, Aweme aweme, int i) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("play_type", i);
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        eventMapBuilderNewBuilder.appendParam("is_in_channel", Boolean.valueOf(C1292660jdN.LIZ()));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_video_resume", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobVideoPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    public static final void LIZ(Aweme aweme, String str, long j, Integer num) {
        String aid;
        if (IPadUIService.LIZ.getInstance().isPad()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("new_arch", Boolean.valueOf(MLChannelNewArchExp.LIZ()));
        eventMapBuilderNewBuilder.appendParam("source_id", str);
        eventMapBuilderNewBuilder.appendParam("invoke_reason", num);
        eventMapBuilderNewBuilder.appendParam("is_in_channel", Boolean.valueOf(C1292660jdN.LIZ()));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            eventMapBuilderNewBuilder.appendParam("diff_id", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_outflow_invoke_pause", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelPlayableCardMobKt", "mobInvokePause", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;JLjava/lang/Integer;)V", ProfileManager.VERSION);
    }
}
