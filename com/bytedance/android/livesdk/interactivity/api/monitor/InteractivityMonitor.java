package com.bytedance.android.livesdk.interactivity.api.monitor;

import X.C0C7G;
import X.C944720aaB;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class InteractivityMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes27.dex */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event AIAutoReplyMessageReceive;
        public static final Event AIAutoReplyMessageShowStatus;
        public static final Event AIAutoReplyTrackReport;
        public static final Event AIBootMessageReceive;
        public static final Event AIBootMessageShowFailed;
        public static final Event AICloneInit;
        public static final Event AICloneInitFailed;
        public static final Event AnchorAsrInterrupted;
        public static final Event AnchorAsrMatch;
        public static final Event AnchorAsrSendComment;
        public static final Event AudioTransferError;
        public static final Event ChatChannelComment;
        public static final Event ChatChannelCreate;
        public static final Event ChatChannelCreateShowCost;
        public static final Event ChatChannelDissolve;
        public static final Event ChatChannelInvite;
        public static final Event ChatChannelInviteShowCost;
        public static final Event ChatChannelJoin;
        public static final Event ChatChannelQuit;
        public static final Event ChatChannelSettingSet;
        public static final Event ChatChannelSettingUpdate;
        public static final Event CommentDisable;
        public static final Event CommentIntercept;
        public static final Event CommentUserSend;
        public static final Event CommentUserSendSelfShow;
        public static final Event CostConfirmWindowClick;
        public static final Event CostConfirmWindowShow;
        public static final Event DanmakuShowLatency;
        public static final Event DanmakuSwitchClick;
        public static final Event Degrade;
        public static final Event DiggDisable;
        public static final Event FirstHistoryMessageEmpty;
        public static final Event FirstRealtimeMessageEmpty;
        public static final Event HighLevelNoMessageShowError;
        public static final Event IMFirstMessageEmpty;
        public static final Event ImageRecognition;
        public static final Event ImageRecognitionRequest;
        public static final Event InputPanelKeyboardLog;
        public static final Event InputPanelRequestShow;
        public static final Event InputPanelShow;
        public static final Event PersonalizedChannelChange;
        public static final Event PersonalizedChannelUplinkNotify;
        public static final Event PersonalizedStrategyResult;
        public static final Event PinControlStatus;
        public static final Event PinRequest;
        public static final Event PinReview;
        public static final Event PinShowStatus;
        public static final Event ProfileDiggDisable;
        public static final Event PublicScreenFirstShowError;
        public static final Event PublicScreenHeightError;
        public static final Event PublicScreenMessage;
        public static final Event PublicScreenMessageActionTypeUnexpected;
        public static final Event PublicScreenNoMessageShowError;
        public static final Event PublicScreenRealtimeExposureError;
        public static final Event PublicScreenRenderError;
        public static final Event PublicScreenRoomExposureError;
        public static final Event PublicScreenShowStatus;
        public static final Event PublicScreenVisibilityChange;
        public static final Event ReceiveOpenCommentPanelEvent;
        public static final Event SpeechEngineError;
        public static final Event SpeechEngineInit;
        public static final Event SpeechEngineInstallPlugin;
        public static final Event SpeechEngineLoadPlugin;
        public static final Event SpeechEngineStart;
        public final LiveTracingMonitor.EventModule eventModule;
        public final String eventName;
        public final boolean extraALog;
        public final boolean reportInLocalTest;

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final LiveTracingMonitor.EventModule getEventModule() {
            return this.eventModule;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final boolean getExtraALog() {
            return this.extraALog;
        }

        public final boolean getReportInLocalTest() {
            return this.reportInLocalTest;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.TEXT_MESSAGE;
            Event event = new Event("PublicScreenMessage", 0, "ttlive_text_message_apm", eventModule, true, false);
            PublicScreenMessage = event;
            Event event2 = new Event("PublicScreenShowStatus", 1, "ttlive_public_screen_show_status", eventModule, true, true);
            PublicScreenShowStatus = event2;
            Event event3 = new Event("PublicScreenHeightError", 2, "ttlive_public_screen_height_error", eventModule, false, true);
            PublicScreenHeightError = event3;
            Event event4 = new Event("PublicScreenRenderError", 3, "ttlive_public_screen_render_error", eventModule, false, true);
            PublicScreenRenderError = event4;
            Event event5 = new Event("PublicScreenMessageActionTypeUnexpected", 4, "ttlive_public_screen_message_action_unexpected", eventModule, false, true);
            PublicScreenMessageActionTypeUnexpected = event5;
            Event event6 = new Event("PublicScreenRoomExposureError", 5, "ttlive_public_screen_room_exposure_error", eventModule, true, true);
            PublicScreenRoomExposureError = event6;
            Event event7 = new Event("PublicScreenRealtimeExposureError", 6, "ttlive_public_screen_realtime_exposure_error", eventModule, true, true);
            PublicScreenRealtimeExposureError = event7;
            Event event8 = new Event("PublicScreenFirstShowError", 7, "ttlive_public_screen_first_show_error", eventModule, true, true);
            PublicScreenFirstShowError = event8;
            Event event9 = new Event("PublicScreenNoMessageShowError", 8, "ttlive_public_screen_no_message_show_error", eventModule, true, true);
            PublicScreenNoMessageShowError = event9;
            Event event10 = new Event("HighLevelNoMessageShowError", 9, "ttlive_high_level_no_message_show_error", eventModule, true, true);
            HighLevelNoMessageShowError = event10;
            Event event11 = new Event("CommentUserSend", 10, "ttlive_comment_user_send_all", LiveTracingMonitor.EventModule.ROOM_APM, false, true);
            CommentUserSend = event11;
            LiveTracingMonitor.EventModule eventModule2 = LiveTracingMonitor.EventModule.COMMENT;
            Event event12 = new Event("CommentUserSendSelfShow", 11, "ttlive_comment_user_send_self_show", eventModule2, false, true);
            CommentUserSendSelfShow = event12;
            Event event13 = new Event("CommentDisable", 12, "ttlive_comment_disable", eventModule2, true, true);
            CommentDisable = event13;
            Event event14 = new Event("CommentIntercept", 13, "ttlive_comment_intercept", eventModule2, true, true);
            CommentIntercept = event14;
            Event event15 = new Event("AudioTransferError", 14, "ttlive_audio_transfer_error", LiveTracingMonitor.EventModule.AUDIO, true, true);
            AudioTransferError = event15;
            LiveTracingMonitor.EventModule eventModule3 = LiveTracingMonitor.EventModule.DIGG;
            Event event16 = new Event("DiggDisable", 15, "ttlive_digg_disable", eventModule3, true, true);
            DiggDisable = event16;
            Event event17 = new Event("ProfileDiggDisable", 16, "ttlive_profile_digg_disable", eventModule3, true, true);
            ProfileDiggDisable = event17;
            LiveTracingMonitor.EventModule eventModule4 = LiveTracingMonitor.EventModule.PIN_COMMENT;
            Event event18 = new Event("PinControlStatus", 17, "ttlive_pin_control_status", eventModule4, false, true);
            PinControlStatus = event18;
            Event event19 = new Event("PinShowStatus", 18, "ttlive_pin_show_status", eventModule4, false, true);
            PinShowStatus = event19;
            Event event20 = new Event("PinRequest", 19, "ttlive_pin_request", eventModule4, false, true);
            PinRequest = event20;
            Event event21 = new Event("PinReview", 20, "ttlive_pin_review", eventModule4, false, true);
            PinReview = event21;
            LiveTracingMonitor.EventModule eventModule5 = LiveTracingMonitor.EventModule.LIVE_MESSAGE;
            Event event22 = new Event("IMFirstMessageEmpty", 21, "ttlive_im_first_message_empty", eventModule5, true, true);
            IMFirstMessageEmpty = event22;
            Event event23 = new Event("FirstHistoryMessageEmpty", 22, "ttlive_first_history_message_empty", eventModule5, true, true);
            FirstHistoryMessageEmpty = event23;
            Event event24 = new Event("FirstRealtimeMessageEmpty", 23, "ttlive_first_realtime_message_empty", eventModule5, true, true);
            FirstRealtimeMessageEmpty = event24;
            Event event25 = new Event("DanmakuShowLatency", 24, "ttlive_danmaku_show_latency", LiveTracingMonitor.EventModule.DANMAKU, false, true);
            DanmakuShowLatency = event25;
            LiveTracingMonitor.EventModule eventModule6 = LiveTracingMonitor.EventModule.CHAT_CHANNEL;
            Event event26 = new Event("ChatChannelCreate", 25, "ttlive_chat_channel_create", eventModule6, true, true);
            ChatChannelCreate = event26;
            Event event27 = new Event("ChatChannelInvite", 26, "ttlive_chat_channel_invite", eventModule6, true, true);
            ChatChannelInvite = event27;
            Event event28 = new Event("ChatChannelJoin", 27, "ttlive_chat_channel_join", eventModule6, true, true);
            ChatChannelJoin = event28;
            Event event29 = new Event("ChatChannelQuit", 28, "ttlive_chat_channel_quit", eventModule6, true, true);
            ChatChannelQuit = event29;
            Event event30 = new Event("ChatChannelDissolve", 29, "ttlive_chat_channel_dissolve", eventModule6, true, true);
            ChatChannelDissolve = event30;
            Event event31 = new Event("ChatChannelComment", 30, "ttlive_chat_channel_comment", eventModule6, true, true);
            ChatChannelComment = event31;
            Event event32 = new Event("ChatChannelSettingSet", 31, "ttlive_chat_channel_setting_set", eventModule6, true, true);
            ChatChannelSettingSet = event32;
            Event event33 = new Event("ChatChannelSettingUpdate", 32, "ttlive_chat_channel_setting_update", eventModule6, true, true);
            ChatChannelSettingUpdate = event33;
            Event event34 = new Event("ChatChannelCreateShowCost", 33, "ttlive_chat_channel_create_show", eventModule6, true, true);
            ChatChannelCreateShowCost = event34;
            Event event35 = new Event("ChatChannelInviteShowCost", 34, "ttlive_chat_channel_invite_show", eventModule6, true, true);
            ChatChannelInviteShowCost = event35;
            LiveTracingMonitor.EventModule eventModule7 = LiveTracingMonitor.EventModule.ANCHOR_ASR;
            Event event36 = new Event("SpeechEngineInstallPlugin", 35, "ttlive_speech_engine_install_plugin", eventModule7, true, true);
            SpeechEngineInstallPlugin = event36;
            Event event37 = new Event("SpeechEngineLoadPlugin", 36, "ttlive_speech_engine_load_plugin", eventModule7, true, true);
            SpeechEngineLoadPlugin = event37;
            Event event38 = new Event("SpeechEngineInit", 37, "ttlive_speech_engine_init", eventModule7, true, true);
            SpeechEngineInit = event38;
            Event event39 = new Event("SpeechEngineStart", 38, "ttlive_speech_engine_start", eventModule7, true, true);
            SpeechEngineStart = event39;
            Event event40 = new Event("SpeechEngineError", 39, "ttlive_speech_engine_error", eventModule7, true, true);
            SpeechEngineError = event40;
            Event event41 = new Event("AnchorAsrInterrupted", 40, "ttlive_anchor_asr_interrupted", eventModule7, true, true);
            AnchorAsrInterrupted = event41;
            Event event42 = new Event("AnchorAsrMatch", 41, "ttlive_anchor_asr_match", eventModule7, true, true);
            AnchorAsrMatch = event42;
            Event event43 = new Event("AnchorAsrSendComment", 42, "ttlive_anchor_asr_send_comment", eventModule7, true, true);
            AnchorAsrSendComment = event43;
            LiveTracingMonitor.EventModule eventModule8 = LiveTracingMonitor.EventModule.IMAGE_RECOGNITION;
            Event event44 = new Event("ImageRecognition", 43, "ttlive_image_recognition", eventModule8, true, true);
            ImageRecognition = event44;
            Event event45 = new Event("ImageRecognitionRequest", 44, "ttlive_image_recognition_request", eventModule8, true, true);
            ImageRecognitionRequest = event45;
            Event event46 = new Event("Degrade", 45, "ttlive_interactivity_degrade_happen", LiveTracingMonitor.EventModule.INTERACTIVITY_DEGRADE, true, true);
            Degrade = event46;
            LiveTracingMonitor.EventModule eventModule9 = LiveTracingMonitor.EventModule.INPUT_PANEL;
            Event event47 = new Event("ReceiveOpenCommentPanelEvent", 46, "ttlive_input_panel_receive_lottery_jsb_event", eventModule9, true, true);
            ReceiveOpenCommentPanelEvent = event47;
            Event event48 = new Event("InputPanelRequestShow", 47, "ttlive_input_panel_request_show_event", eventModule9, true, true);
            InputPanelRequestShow = event48;
            Event event49 = new Event("InputPanelShow", 48, "ttlive_input_panel_show", eventModule9, true, true);
            InputPanelShow = event49;
            Event event50 = new Event("InputPanelKeyboardLog", 49, "ttlive_input_panel_keyboard_log", eventModule9, true, true);
            InputPanelKeyboardLog = event50;
            Event event51 = new Event("CostConfirmWindowShow", 50, "ttlive_input_panel_danmaku_cost_tip_show", eventModule9, true, true);
            CostConfirmWindowShow = event51;
            Event event52 = new Event("CostConfirmWindowClick", 51, "ttlive_input_panel_danmaku_cost_tip_click", eventModule9, true, true);
            CostConfirmWindowClick = event52;
            Event event53 = new Event("DanmakuSwitchClick", 52, "ttlive_input_panel_danmaku_switch_click", eventModule9, true, true);
            DanmakuSwitchClick = event53;
            Event event54 = new Event("PublicScreenVisibilityChange", 53, "ttlive_public_screen_visibility_change", eventModule, true, true);
            PublicScreenVisibilityChange = event54;
            LiveTracingMonitor.EventModule eventModule10 = LiveTracingMonitor.EventModule.AI_CLONE;
            Event event55 = new Event("AICloneInit", 54, "ttlive_ai_clone_init", eventModule10, true, true);
            AICloneInit = event55;
            Event event56 = new Event("AICloneInitFailed", 55, "ttlive_ai_clone_init_failed", eventModule10, true, true);
            AICloneInitFailed = event56;
            Event event57 = new Event("AIAutoReplyMessageReceive", 56, "ttlive_ai_auto_reply_message_receive", eventModule10, true, true);
            AIAutoReplyMessageReceive = event57;
            Event event58 = new Event("AIAutoReplyMessageShowStatus", 57, "ttlive_ai_auto_reply_message_show_status", eventModule10, true, true);
            AIAutoReplyMessageShowStatus = event58;
            Event event59 = new Event("AIAutoReplyTrackReport", 58, "ttlive_ai_auto_reply_message_track_report", eventModule10, true, true);
            AIAutoReplyTrackReport = event59;
            Event event60 = new Event("AIBootMessageReceive", 59, "ttlive_ai_boot_message_receive", eventModule10, true, true);
            AIBootMessageReceive = event60;
            Event event61 = new Event("AIBootMessageShowFailed", 60, "ttlive_ai_boot_message_show_failed", eventModule10, true, true);
            AIBootMessageShowFailed = event61;
            LiveTracingMonitor.EventModule eventModule11 = LiveTracingMonitor.EventModule.PERSONALIZED_CHANNEL;
            Event event62 = new Event("PersonalizedStrategyResult", 61, "ttlive_personalized_strategy_change", eventModule11, true, true);
            PersonalizedStrategyResult = event62;
            Event event63 = new Event("PersonalizedChannelUplinkNotify", 62, "ttlive_personalized_channel_uplink_notify", eventModule11, true, true);
            PersonalizedChannelUplinkNotify = event63;
            Event event64 = new Event("PersonalizedChannelChange", 63, "ttlive_personalized_channel_change", eventModule11, true, true);
            PersonalizedChannelChange = event64;
            Event[] eventArr = {event, event2, event3, event4, event5, event6, event7, event8, event9, event10, event11, event12, event13, event14, event15, event16, event17, event18, event19, event20, event21, event22, event23, event24, event25, event26, event27, event28, event29, event30, event31, event32, event33, event34, event35, event36, event37, event38, event39, event40, event41, event42, event43, event44, event45, event46, event47, event48, event49, event50, event51, event52, event53, event54, event55, event56, event57, event58, event59, event60, event61, event62, event63, event64};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(String str, int i, String str2, LiveTracingMonitor.EventModule eventModule, boolean z, boolean z2) {
            this.eventName = str2;
            this.eventModule = eventModule;
            this.extraALog = z;
            this.reportInLocalTest = z2;
        }
    }

    @JvmStatic
    public static final C944720aaB LIZ(Event event, IRoom iRoom, String str) {
        String str2;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(event, "event");
        C944720aaB c944720aaB = new C944720aaB(event.getEventName(), event.getEventModule());
        if (iRoom != null) {
            c944720aaB.LJ("category_1", C0C7G.LIZ(iRoom.getStreamType()));
            String ownerUserIdString = iRoom.getOwnerUserIdString();
            if (ownerUserIdString != null && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null && ownerUserIdString.length() > 0 && currentUserIdStr.length() > 0 && !Intrinsics.areEqual("0", currentUserIdStr) && Intrinsics.areEqual(ownerUserIdString, currentUserIdStr)) {
                str2 = "anchor";
            } else {
                str2 = "audience";
            }
            c944720aaB.LJ("category_2", str2);
            c944720aaB.LJIIIIZZ(String.valueOf(iRoom.getRoomId()), "room_id");
            c944720aaB.LJIIIIZZ(iRoom.getOwnerUserIdString(), "anchor_id");
        }
        if (str != null) {
            c944720aaB.LJIIIIZZ(str, "biz_id");
        }
        c944720aaB.LJFF = event.getExtraALog();
        c944720aaB.LJI = event.getReportInLocalTest();
        return c944720aaB;
    }

    public static void LIZIZ(Event event, IRoom iRoom, Integer num, String str, int i) {
        if ((i & 8) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(event, "event");
        C944720aaB c944720aaBLIZ = LIZ(event, iRoom, null);
        if (num != null) {
            num.intValue();
            c944720aaBLIZ.LJIILIIL(num.intValue());
        }
        if (str != null) {
            c944720aaBLIZ.LJ("status", str);
        }
        c944720aaBLIZ.LIZ().LIZ();
    }
}
