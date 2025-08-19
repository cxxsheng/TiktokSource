package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PMU;
import X.C0PMY;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybGuestLinkCBEvent implements C0PMY {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybGuestLinkCBEvent[] $VALUES;
    public static final C0PMU Companion;
    public static final MultiLinkHybGuestLinkCBEvent OnlookerEnterChannelFailCB;
    public static final MultiLinkHybGuestLinkCBEvent OnlookerEnterChannelSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent OnlookerLeaveChannelFailCB;
    public static final MultiLinkHybGuestLinkCBEvent OnlookerLeaveChannelSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent OwnerFinishChannelFailCB;
    public static final MultiLinkHybGuestLinkCBEvent OwnerFinishChannelSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent OwnerJoinChannelFailCB;
    public static final MultiLinkHybGuestLinkCBEvent OwnerJoinChannelSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcCallCountDownEndCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcCallCountDownUpdateCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomBothJoinSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomInitFailCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomInitSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomRemoteUserJoinedCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomRemoteUserLeavedCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomSelfConnLostOrFailCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomSelfJoinFailCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomSelfJoinSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomSelfLeaveFailCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomSelfLeaveSuccCB;
    public static final MultiLinkHybGuestLinkCBEvent RtcRoomSelfRtcErrCB;
    public final String eventType;

    public static EnumEntries<MultiLinkHybGuestLinkCBEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public static MultiLinkHybGuestLinkCBEvent[] values() {
        return (MultiLinkHybGuestLinkCBEvent[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v44, types: [X.0PMU] */
    static {
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent = new MultiLinkHybGuestLinkCBEvent("OwnerJoinChannelSuccCB", 0, "owner_join_channel_success");
        OwnerJoinChannelSuccCB = multiLinkHybGuestLinkCBEvent;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent2 = new MultiLinkHybGuestLinkCBEvent("OwnerJoinChannelFailCB", 1, "owner_join_channel_fail");
        OwnerJoinChannelFailCB = multiLinkHybGuestLinkCBEvent2;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent3 = new MultiLinkHybGuestLinkCBEvent("OnlookerEnterChannelSuccCB", 2, "onlooker_enter_channel_success");
        OnlookerEnterChannelSuccCB = multiLinkHybGuestLinkCBEvent3;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent4 = new MultiLinkHybGuestLinkCBEvent("OnlookerEnterChannelFailCB", 3, "onlooker_enter_channel_fail");
        OnlookerEnterChannelFailCB = multiLinkHybGuestLinkCBEvent4;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent5 = new MultiLinkHybGuestLinkCBEvent("OwnerFinishChannelSuccCB", 4, "cb_event_owner_finish_channel_success");
        OwnerFinishChannelSuccCB = multiLinkHybGuestLinkCBEvent5;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent6 = new MultiLinkHybGuestLinkCBEvent("OwnerFinishChannelFailCB", 5, "cb_event_owner_finish_channel_fail");
        OwnerFinishChannelFailCB = multiLinkHybGuestLinkCBEvent6;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent7 = new MultiLinkHybGuestLinkCBEvent("OnlookerLeaveChannelSuccCB", 6, "cb_event_onlooker_leave_channel_success");
        OnlookerLeaveChannelSuccCB = multiLinkHybGuestLinkCBEvent7;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent8 = new MultiLinkHybGuestLinkCBEvent("OnlookerLeaveChannelFailCB", 7, "cb_event_onlooker_leave_channel_fail");
        OnlookerLeaveChannelFailCB = multiLinkHybGuestLinkCBEvent8;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent9 = new MultiLinkHybGuestLinkCBEvent("RtcRoomInitSuccCB", 8, "cb_event_rtc_room_init_success");
        RtcRoomInitSuccCB = multiLinkHybGuestLinkCBEvent9;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent10 = new MultiLinkHybGuestLinkCBEvent("RtcRoomInitFailCB", 9, "cb_event_rtc_room_init_fail");
        RtcRoomInitFailCB = multiLinkHybGuestLinkCBEvent10;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent11 = new MultiLinkHybGuestLinkCBEvent("RtcRoomSelfJoinSuccCB", 10, "cb_event_rtc_room_self_join_success");
        RtcRoomSelfJoinSuccCB = multiLinkHybGuestLinkCBEvent11;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent12 = new MultiLinkHybGuestLinkCBEvent("RtcRoomSelfJoinFailCB", 11, "cb_event_rtc_room_self_join_fail");
        RtcRoomSelfJoinFailCB = multiLinkHybGuestLinkCBEvent12;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent13 = new MultiLinkHybGuestLinkCBEvent("RtcRoomSelfLeaveSuccCB", 12, "cb_event_rtc_room_self_leave_success");
        RtcRoomSelfLeaveSuccCB = multiLinkHybGuestLinkCBEvent13;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent14 = new MultiLinkHybGuestLinkCBEvent("RtcRoomSelfLeaveFailCB", 13, "cb_event_rtc_room_self_leave_fail");
        RtcRoomSelfLeaveFailCB = multiLinkHybGuestLinkCBEvent14;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent15 = new MultiLinkHybGuestLinkCBEvent("RtcRoomSelfConnLostOrFailCB", 14, "cb_event_rtc_room_self_conn_lost_or_fail");
        RtcRoomSelfConnLostOrFailCB = multiLinkHybGuestLinkCBEvent15;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent16 = new MultiLinkHybGuestLinkCBEvent("RtcRoomSelfRtcErrCB", 15, "cb_event_rtc_room_self_rtc_error");
        RtcRoomSelfRtcErrCB = multiLinkHybGuestLinkCBEvent16;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent17 = new MultiLinkHybGuestLinkCBEvent("RtcRoomRemoteUserJoinedCB", 16, "cb_event_rtc_room_remote_user_joined");
        RtcRoomRemoteUserJoinedCB = multiLinkHybGuestLinkCBEvent17;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent18 = new MultiLinkHybGuestLinkCBEvent("RtcRoomRemoteUserLeavedCB", 17, "cb_event_rtc_room_remote_user_leaved");
        RtcRoomRemoteUserLeavedCB = multiLinkHybGuestLinkCBEvent18;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent19 = new MultiLinkHybGuestLinkCBEvent("RtcRoomBothJoinSuccCB", 18, "cb_event_rtc_room_both_join_success");
        RtcRoomBothJoinSuccCB = multiLinkHybGuestLinkCBEvent19;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent20 = new MultiLinkHybGuestLinkCBEvent("RtcCallCountDownUpdateCB", 19, "cb_event_rtc_call_count_down_update");
        RtcCallCountDownUpdateCB = multiLinkHybGuestLinkCBEvent20;
        MultiLinkHybGuestLinkCBEvent multiLinkHybGuestLinkCBEvent21 = new MultiLinkHybGuestLinkCBEvent("RtcCallCountDownEndCB", 20, "cb_event_rtc_call_count_down_end");
        RtcCallCountDownEndCB = multiLinkHybGuestLinkCBEvent21;
        MultiLinkHybGuestLinkCBEvent[] multiLinkHybGuestLinkCBEventArr = {multiLinkHybGuestLinkCBEvent, multiLinkHybGuestLinkCBEvent2, multiLinkHybGuestLinkCBEvent3, multiLinkHybGuestLinkCBEvent4, multiLinkHybGuestLinkCBEvent5, multiLinkHybGuestLinkCBEvent6, multiLinkHybGuestLinkCBEvent7, multiLinkHybGuestLinkCBEvent8, multiLinkHybGuestLinkCBEvent9, multiLinkHybGuestLinkCBEvent10, multiLinkHybGuestLinkCBEvent11, multiLinkHybGuestLinkCBEvent12, multiLinkHybGuestLinkCBEvent13, multiLinkHybGuestLinkCBEvent14, multiLinkHybGuestLinkCBEvent15, multiLinkHybGuestLinkCBEvent16, multiLinkHybGuestLinkCBEvent17, multiLinkHybGuestLinkCBEvent18, multiLinkHybGuestLinkCBEvent19, multiLinkHybGuestLinkCBEvent20, multiLinkHybGuestLinkCBEvent21};
        $VALUES = multiLinkHybGuestLinkCBEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybGuestLinkCBEventArr);
        Companion = new Object() { // from class: X.0PMU
        };
    }

    public static MultiLinkHybGuestLinkCBEvent valueOf(String str) {
        return (MultiLinkHybGuestLinkCBEvent) Enum.valueOf(MultiLinkHybGuestLinkCBEvent.class, str);
    }

    public MultiLinkHybGuestLinkCBEvent(String str, int i, String str2) {
        this.eventType = str2;
    }
}
