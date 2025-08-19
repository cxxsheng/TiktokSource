package com.bytedance.android.livesdk.interactivity.service.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class EventName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventName[] $VALUES;
    public static final EventName ChatApiTrigger;
    public static final EventName ChatSendToShowDelay;
    public static final EventName CommentPanelShowDelay;
    public static final EventName Default;
    public static final EventName HighLevelNoMessageShowEvent;
    public static final EventName InputPanelMonitorEvent;
    public static final EventName PublicScreenNoMessageShowEvent;
    public static final EventName PublicScreenRealtimeMonitorEvent;
    public static final EventName PublicScreenRoomStatMonitorEvent;
    public final String str;

    public static EnumEntries<EventName> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static EventName[] values() {
        return (EventName[]) $VALUES.clone();
    }

    static {
        EventName eventName = new EventName("Default", 0, "default");
        Default = eventName;
        EventName eventName2 = new EventName("InputPanelMonitorEvent", 1, "livesdk_message_link_input_monitor");
        InputPanelMonitorEvent = eventName2;
        EventName eventName3 = new EventName("PublicScreenRealtimeMonitorEvent", 2, "livesdk_public_screen_realtime_monitor");
        PublicScreenRealtimeMonitorEvent = eventName3;
        EventName eventName4 = new EventName("PublicScreenRoomStatMonitorEvent", 3, "livesdk_public_screen_room_stat_monitor");
        PublicScreenRoomStatMonitorEvent = eventName4;
        EventName eventName5 = new EventName("PublicScreenNoMessageShowEvent", 4, "livesdk_public_screen_no_message_show_event");
        PublicScreenNoMessageShowEvent = eventName5;
        EventName eventName6 = new EventName("HighLevelNoMessageShowEvent", 5, "ttlive_high_level_no_message_show_event");
        HighLevelNoMessageShowEvent = eventName6;
        EventName eventName7 = new EventName("ChatApiTrigger", 6, "livesdk_chat_api_trigger");
        ChatApiTrigger = eventName7;
        EventName eventName8 = new EventName("CommentPanelShowDelay", 7, "livesdk_comment_panel_show_delay");
        CommentPanelShowDelay = eventName8;
        EventName eventName9 = new EventName("ChatSendToShowDelay", 8, "livesdk_chat_send_to_show_delay");
        ChatSendToShowDelay = eventName9;
        EventName[] eventNameArr = {eventName, eventName2, eventName3, eventName4, eventName5, eventName6, eventName7, eventName8, eventName9};
        $VALUES = eventNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
    }

    public static EventName valueOf(String str) {
        return (EventName) Enum.valueOf(EventName.class, str);
    }

    public EventName(String str, int i, String str2) {
        this.str = str2;
    }
}
