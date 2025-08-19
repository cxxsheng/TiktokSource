package com.bytedance.android.livesdk.interactivity.api.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public final class InteractivityTraceMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Event {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Event[] $VALUES;
        public static final Event CarnivalModelDownload;
        public static final Event CarnivalOpenContour;
        public static final Event CarnivalReceiveSei;
        public static final Event ChatChannelComment;
        public static final Event ChatChannelCreate;
        public static final Event ChatChannelDissolve;
        public static final Event ChatChannelInvite;
        public static final Event ChatChannelJoin;
        public static final Event ChatChannelQuit;
        public static final Event ChatChannelSettingSet;
        public static final Event ChatChannelSettingUpdate;
        public static final Event CostConfirmWindowClick;
        public static final Event CostConfirmWindowShow;
        public static final Event DanmakuSwitchClick;
        public static final Event FirstMessageShowDelay;
        public static final Event InputPanelKeyboardLog;
        public static final Event InputPanelRequestShow;
        public static final Event InputPanelShow;
        public static final Event PrivilegeDanmakuShow;
        public static final Event PublicScreenAdjustLayout;
        public static final Event PublicScreenAudioPlayEvent;
        public static final Event PublicScreenContextEmpty;
        public static final Event PublicScreenMaskEvent;
        public static final Event PublicScreenVisibilityChange;
        public static final Event ReceiveOpenCommentPanelEvent;
        public static final Event RichContentEngineError;
        public static final Event SendIntercept;
        public final String businessType;
        public final String eventType;
        public final boolean needRoomCommonParams;
        public final String productId;

        public static EnumEntries<Event> getEntries() {
            return $ENTRIES;
        }

        public final String getBusinessType() {
            return this.businessType;
        }

        public final String getEventType() {
            return this.eventType;
        }

        public final boolean getNeedRoomCommonParams() {
            return this.needRoomCommonParams;
        }

        public final String getProductId() {
            return this.productId;
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static {
            Event event = new Event(0, "ChatChannelCreate", "ttlive_chat_channel_create", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelCreate = event;
            Event event2 = new Event(1, "ChatChannelInvite", "ttlive_chat_channel_invite", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelInvite = event2;
            Event event3 = new Event(2, "ChatChannelJoin", "ttlive_chat_channel_join", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelJoin = event3;
            Event event4 = new Event(3, "ChatChannelQuit", "ttlive_chat_channel_quit", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelQuit = event4;
            Event event5 = new Event(4, "ChatChannelDissolve", "ttlive_chat_channel_dissolve", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelDissolve = event5;
            Event event6 = new Event(5, "ChatChannelComment", "ttlive_chat_channel_comment", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelComment = event6;
            Event event7 = new Event(6, "ChatChannelSettingSet", "ttlive_chat_channel_setting_set", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelSettingSet = event7;
            Event event8 = new Event(7, "ChatChannelSettingUpdate", "ttlive_chat_channel_setting_update", "chat_channel", "webcast_client_chat_channel", true);
            ChatChannelSettingUpdate = event8;
            Event event9 = new Event(8, "ReceiveOpenCommentPanelEvent", "ttlive_input_panel_receive_lottery_jsb_event", "input_panel", "webcast_client_community", true);
            ReceiveOpenCommentPanelEvent = event9;
            Event event10 = new Event(9, "InputPanelRequestShow", "ttlive_input_panel_request_show_event", "input_panel", "webcast_client_community", true);
            InputPanelRequestShow = event10;
            Event event11 = new Event(10, "InputPanelShow", "ttlive_input_panel_show", "input_panel", "webcast_client_community", true);
            InputPanelShow = event11;
            Event event12 = new Event(11, "InputPanelKeyboardLog", "ttlive_input_panel_keyboard_log", "input_panel", "webcast_client_community", true);
            InputPanelKeyboardLog = event12;
            Event event13 = new Event(12, "CostConfirmWindowShow", "ttlive_input_panel_danmaku_cost_tip_show", "input_panel", "webcast_client_community", true);
            CostConfirmWindowShow = event13;
            Event event14 = new Event(13, "CostConfirmWindowClick", "ttlive_input_panel_danmaku_cost_tip_click", "input_panel", "webcast_client_community", true);
            CostConfirmWindowClick = event14;
            Event event15 = new Event(14, "DanmakuSwitchClick", "ttlive_input_panel_danmaku_switch_click", "input_panel", "webcast_client_community", true);
            DanmakuSwitchClick = event15;
            Event event16 = new Event(15, "SendIntercept", "ttlive_input_panel_send_intercept", "input_panel", "webcast_client_community", true);
            SendIntercept = event16;
            Event event17 = new Event(16, "RichContentEngineError", "ttlive_public_screen_rich_content_engine_error", "public_screen", "webcast_client_community", true);
            RichContentEngineError = event17;
            Event event18 = new Event(17, "PublicScreenContextEmpty", "ttlive_public_screen_context_empty_error", "public_screen", "webcast_client_community", true);
            PublicScreenContextEmpty = event18;
            Event event19 = new Event(18, "FirstMessageShowDelay", "ttlive_public_screen_first_message_show_delay", "public_screen", "webcast_client_community", true);
            FirstMessageShowDelay = event19;
            Event event20 = new Event(19, "PublicScreenVisibilityChange", "ttlive_public_screen_visibility_change", "public_screen", "webcast_client_community", true);
            PublicScreenVisibilityChange = event20;
            Event event21 = new Event(20, "PublicScreenAdjustLayout", "ttlive_public_screen_adjust_layout", "public_screen", "webcast_client_community", true);
            PublicScreenAdjustLayout = event21;
            Event event22 = new Event(21, "PublicScreenAudioPlayEvent", "ttlive_public_screen_audio_comment_play", "public_screen", "webcast_client_community", true);
            PublicScreenAudioPlayEvent = event22;
            Event event23 = new Event(22, "PublicScreenMaskEvent", "ttlive_public_screen_mask_event_record", "public_screen", "webcast_client_community", true);
            PublicScreenMaskEvent = event23;
            Event event24 = new Event(23, "PrivilegeDanmakuShow", "ttlive_danmaku_privilege_message_summary", "danmaku", "webcast_client_community", true);
            PrivilegeDanmakuShow = event24;
            Event event25 = new Event(24, "CarnivalModelDownload", "ttlive_danmaku_carnival_model_download", "danmaku", "webcast_client_community", true);
            CarnivalModelDownload = event25;
            Event event26 = new Event(25, "CarnivalOpenContour", "ttlive_danmaku_carnival_open_contour", "danmaku", "webcast_client_community", true);
            CarnivalOpenContour = event26;
            Event event27 = new Event(26, "CarnivalReceiveSei", "ttlive_danmaku_carnival_receive_sei", "danmaku", "webcast_client_community", true);
            CarnivalReceiveSei = event27;
            Event[] eventArr = {event, event2, event3, event4, event5, event6, event7, event8, event9, event10, event11, event12, event13, event14, event15, event16, event17, event18, event19, event20, event21, event22, event23, event24, event25, event26, event27};
            $VALUES = eventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
        }

        public static Event valueOf(String str) {
            return (Event) Enum.valueOf(Event.class, str);
        }

        public Event(int i, String str, String str2, String str3, String str4, boolean z) {
            this.eventType = str2;
            this.businessType = str3;
            this.productId = str4;
            this.needRoomCommonParams = z;
        }
    }
}
