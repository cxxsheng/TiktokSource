package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PMY;
import X.C647760PMd;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybMediaCBEvent implements C0PMY {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybMediaCBEvent[] $VALUES;
    public static final C647760PMd Companion;
    public static final MultiLinkHybMediaCBEvent LinkRtcErrorCB;
    public static final MultiLinkHybMediaCBEvent LinkRtcInfoCB;
    public static final MultiLinkHybMediaCBEvent LinkRtcRtsRoomMessageCB;
    public static final MultiLinkHybMediaCBEvent LinkRtcRtsUserMessageCB;
    public static final MultiLinkHybMediaCBEvent LiveClientStreamErrorCB;
    public static final MultiLinkHybMediaCBEvent LiveClientStreamInfoCB;
    public final String eventType;

    public static EnumEntries<MultiLinkHybMediaCBEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public static MultiLinkHybMediaCBEvent[] values() {
        return (MultiLinkHybMediaCBEvent[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0PMd] */
    static {
        MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent = new MultiLinkHybMediaCBEvent("LiveClientStreamInfoCB", 0, "cb_event_live_client_stream_info");
        LiveClientStreamInfoCB = multiLinkHybMediaCBEvent;
        MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent2 = new MultiLinkHybMediaCBEvent("LiveClientStreamErrorCB", 1, "cb_event_live_client_stream_error");
        LiveClientStreamErrorCB = multiLinkHybMediaCBEvent2;
        MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent3 = new MultiLinkHybMediaCBEvent("LinkRtcInfoCB", 2, "cb_event_link_rtc_info");
        LinkRtcInfoCB = multiLinkHybMediaCBEvent3;
        MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent4 = new MultiLinkHybMediaCBEvent("LinkRtcRtsRoomMessageCB", 3, "cb_event_rts_room_message");
        LinkRtcRtsRoomMessageCB = multiLinkHybMediaCBEvent4;
        MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent5 = new MultiLinkHybMediaCBEvent("LinkRtcRtsUserMessageCB", 4, "cb_event_rts_user_message");
        LinkRtcRtsUserMessageCB = multiLinkHybMediaCBEvent5;
        MultiLinkHybMediaCBEvent multiLinkHybMediaCBEvent6 = new MultiLinkHybMediaCBEvent("LinkRtcErrorCB", 5, "cb_event_link_rtc_error");
        LinkRtcErrorCB = multiLinkHybMediaCBEvent6;
        MultiLinkHybMediaCBEvent[] multiLinkHybMediaCBEventArr = {multiLinkHybMediaCBEvent, multiLinkHybMediaCBEvent2, multiLinkHybMediaCBEvent3, multiLinkHybMediaCBEvent4, multiLinkHybMediaCBEvent5, multiLinkHybMediaCBEvent6};
        $VALUES = multiLinkHybMediaCBEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybMediaCBEventArr);
        Companion = new Object() { // from class: X.0PMd
        };
    }

    public static MultiLinkHybMediaCBEvent valueOf(String str) {
        return (MultiLinkHybMediaCBEvent) Enum.valueOf(MultiLinkHybMediaCBEvent.class, str);
    }

    public MultiLinkHybMediaCBEvent(String str, int i, String str2) {
        this.eventType = str2;
    }
}
