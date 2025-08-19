package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelContinueRefreshOpt;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203401B5j {
    public static final void LJFF() {
        boolean z = C1B5J.LIZ;
        if (!C1B5J.LIZ) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - C1B5J.LIZIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_first_screen_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobFirstScreenTime", "()V", ProfileManager.VERSION);
            C1B5J.LIZ = true;
        }
    }

    public static final void LJII() {
        if (C2384211IEu.LIZIZ.LJII()) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_list_idle", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobListIdle", "()V", ProfileManager.VERSION);
    }

    public static final void LJIILJJIL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        IMLVideoChannelService.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("sub_tab_name", C1268960j19.LIZ().LJIIIZ());
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vertical_filter_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobVerticalFilterShow", "()V", ProfileManager.VERSION);
    }

    public static final String LIZ(Aweme aweme) {
        if (aweme != null && C1BCM.LJI(aweme)) {
            return "cover_auto_play";
        }
        return null;
    }

    public static final void LJIILIIL(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_refresh_loading_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobRefreshLoading", "(I)V", ProfileManager.VERSION);
    }

    public static final void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_back_to_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobBackToTab", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJ(Aweme aweme) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam(C942350aWM.LIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobEnterPersonalDetail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }

    public static final void LJI(Aweme aweme) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        RecallReasonStruct recallReasonStruct;
        if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null && (recallReasonStruct = chanFeedVideoStruct.recallReason) != null) {
            if (Intrinsics.areEqual(recallReasonStruct.type, "fans_recommend") || Intrinsics.areEqual(recallReasonStruct.type, "friend_recommend")) {
                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                if (c2253641D2p.LJJJJJ(aweme)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
                    eventMapBuilderNewBuilder.appendParam("is_medium_video_page", ProfileManager.VERSION);
                    c2253641D2p.LJIILJJIL(aweme, eventMapBuilderNewBuilder.builder());
                }
            }
        }
    }

    public static final void LJIIIIZZ(String direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
        if (c2384211IEu.LJII()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c2384211IEu.LJIILLIIL());
            eventMapBuilderNewBuilder.appendParam("enter_method", C1689430txK.LIZ);
            eventMapBuilderNewBuilder.appendParam("direction", direction);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_mediumvideo_list_slide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "mobFeedListSlide", "(Ljava/lang/String;)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_mediumvideo");
        eventMapBuilderNewBuilder2.appendParam("direction", direction);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_slide", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobListSlide", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZLLL(Aweme aweme, int i, Boolean bool) {
        String str;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        if (i != -1) {
            if (i == 1) {
                str2 = "long_press";
            } else {
                str2 = "click";
            }
            eventMapBuilderNewBuilder.appendParam("action_type", str2);
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                str = "auto_switch_to_page";
            } else {
                str = "switch_to_page";
            }
            eventMapBuilderNewBuilder.appendParam("small_window_enter_method", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_client_hold_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobDislikePanelShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/Boolean;)V", ProfileManager.VERSION);
    }

    public static final void LJIIIZ(String clickType, Aweme aweme, int i) {
        long j;
        ChanFeedLiveStruct chanFeedLiveStruct;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null) {
            j = chanFeedLiveStruct.appointmentId;
        } else {
            j = 0;
        }
        MLVideoCommonMobExtentionsKt.LIZJ(eventMapBuilderNewBuilder, i, j, "live_cell", "large");
        MLVideoCommonMobExtentionsKt.LIZIZ(aweme, clickType, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobLiveAppointmentClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r21, java.lang.Integer r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2203401B5j.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer, java.lang.String):void");
    }

    public static final void LJIIJ(String enterMethod, int i, Aweme aweme, String cacheType) {
        long roomId;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            roomId = liveRoom.getRoomId();
        } else {
            roomId = 0;
        }
        MLVideoCommonMobExtentionsKt.LIZJ(eventMapBuilderNewBuilder, i, roomId, enterMethod, cacheType);
        eventMapBuilderNewBuilder.appendParam(C942350aWM.LIZIZ(aweme));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobLivePlayingCardShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJIIL(int i, String method, Function1 injectParams, boolean z) {
        String str;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            injectParams = AFLambdaS386S0000000_28.get$arr$(86);
        }
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(injectParams, "injectParams");
        if (!MLChannelContinueRefreshOpt.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
            eventMapBuilderNewBuilder.appendParam("refresh_method", method);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_cache", str);
            injectParams.invoke(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_mediumvideo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobRefresh", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJJI(java.lang.String r14, int r15, com.ss.android.ugc.aweme.feed.model.Aweme r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2203401B5j.LJIIJJI(java.lang.String, int, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0149  */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.Integer r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2203401B5j.LJIILL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer, java.lang.String, java.lang.String):void");
    }
}
