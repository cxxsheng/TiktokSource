package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PMY;
import X.C647750PMc;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybMainLinkCBEvent implements C0PMY {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybMainLinkCBEvent[] $VALUES;
    public static final MultiLinkHybMainLinkCBEvent ApplyFailCB;
    public static final MultiLinkHybMainLinkCBEvent ApplySuccCB;
    public static final MultiLinkHybMainLinkCBEvent AudienceReceiveInviteMsg;
    public static final MultiLinkHybMainLinkCBEvent AudienceReplyMsg;
    public static final C647750PMc Companion;
    public static final MultiLinkHybMainLinkCBEvent FinishChannelFailCB;
    public static final MultiLinkHybMainLinkCBEvent FinishChannelSuccCB;
    public static final MultiLinkHybMainLinkCBEvent JoinChannelFailCB;
    public static final MultiLinkHybMainLinkCBEvent JoinChannelSuccCB;
    public static final MultiLinkHybMainLinkCBEvent KickOutMsgCB;
    public static final MultiLinkHybMainLinkCBEvent LeaveChannelFailCB;
    public static final MultiLinkHybMainLinkCBEvent LeaveChannelSuccCB;
    public static final MultiLinkHybMainLinkCBEvent LinkEndSuccessCB;
    public static final MultiLinkHybMainLinkCBEvent LinkFailCB;
    public static final MultiLinkHybMainLinkCBEvent LinkPermissionCheckFailCB;
    public static final MultiLinkHybMainLinkCBEvent LinkPermissionCheckSuccCB;
    public static final MultiLinkHybMainLinkCBEvent LinkSuccessCB;
    public static final MultiLinkHybMainLinkCBEvent LinkSuccessPreCB;
    public static final MultiLinkHybMainLinkCBEvent LiveClientInitFailCB;
    public static final MultiLinkHybMainLinkCBEvent LiveClientInitSuccCB;
    public static final MultiLinkHybMainLinkCBEvent PermitMsgCB;
    public static final MultiLinkHybMainLinkCBEvent ReplyFailCB;
    public static final MultiLinkHybMainLinkCBEvent ReplySuccCB;
    public static final MultiLinkHybMainLinkCBEvent RtcAdvanceStartSuccCB;
    public static final MultiLinkHybMainLinkCBEvent RtcClientInitFailCB;
    public static final MultiLinkHybMainLinkCBEvent RtcClientInitSuccCB;
    public static final MultiLinkHybMainLinkCBEvent SysKickOutMsgCB;
    public final String eventType;

    public static EnumEntries<MultiLinkHybMainLinkCBEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public static MultiLinkHybMainLinkCBEvent[] values() {
        return (MultiLinkHybMainLinkCBEvent[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [X.0PMc] */
    static {
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent = new MultiLinkHybMainLinkCBEvent("AudienceReceiveInviteMsg", 0, "cb_event_receive_invite_msg");
        AudienceReceiveInviteMsg = multiLinkHybMainLinkCBEvent;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent2 = new MultiLinkHybMainLinkCBEvent("AudienceReplyMsg", 1, "cb_event_receive_reply_msg");
        AudienceReplyMsg = multiLinkHybMainLinkCBEvent2;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent3 = new MultiLinkHybMainLinkCBEvent("ReplySuccCB", 2, "cb_event_reply_success");
        ReplySuccCB = multiLinkHybMainLinkCBEvent3;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent4 = new MultiLinkHybMainLinkCBEvent("ReplyFailCB", 3, "cb_event_reply_fail");
        ReplyFailCB = multiLinkHybMainLinkCBEvent4;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent5 = new MultiLinkHybMainLinkCBEvent("PermitMsgCB", 4, "cb_event_receive_permit_msg");
        PermitMsgCB = multiLinkHybMainLinkCBEvent5;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent6 = new MultiLinkHybMainLinkCBEvent("ApplySuccCB", 5, "cb_event_apply_success");
        ApplySuccCB = multiLinkHybMainLinkCBEvent6;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent7 = new MultiLinkHybMainLinkCBEvent("ApplyFailCB", 6, "cb_event_apply_fail");
        ApplyFailCB = multiLinkHybMainLinkCBEvent7;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent8 = new MultiLinkHybMainLinkCBEvent("JoinChannelSuccCB", 7, "cb_event_join_channel_success");
        JoinChannelSuccCB = multiLinkHybMainLinkCBEvent8;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent9 = new MultiLinkHybMainLinkCBEvent("JoinChannelFailCB", 8, "cb_event_join_channel_fail");
        JoinChannelFailCB = multiLinkHybMainLinkCBEvent9;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent10 = new MultiLinkHybMainLinkCBEvent("RtcAdvanceStartSuccCB", 9, "cb_event_rtc_advance_start_success");
        RtcAdvanceStartSuccCB = multiLinkHybMainLinkCBEvent10;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent11 = new MultiLinkHybMainLinkCBEvent("LinkSuccessPreCB", 10, "cb_event_link_success_pre");
        LinkSuccessPreCB = multiLinkHybMainLinkCBEvent11;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent12 = new MultiLinkHybMainLinkCBEvent("LinkSuccessCB", 11, "cb_event_link_succss");
        LinkSuccessCB = multiLinkHybMainLinkCBEvent12;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent13 = new MultiLinkHybMainLinkCBEvent("LinkFailCB", 12, "cb_event_link_fail");
        LinkFailCB = multiLinkHybMainLinkCBEvent13;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent14 = new MultiLinkHybMainLinkCBEvent("LinkPermissionCheckSuccCB", 13, "cb_event_link_permission_check_success");
        LinkPermissionCheckSuccCB = multiLinkHybMainLinkCBEvent14;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent15 = new MultiLinkHybMainLinkCBEvent("LinkPermissionCheckFailCB", 14, "cb_event_link_permission_check_fail");
        LinkPermissionCheckFailCB = multiLinkHybMainLinkCBEvent15;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent16 = new MultiLinkHybMainLinkCBEvent("RtcClientInitSuccCB", 15, "cb_event_rtc_client_init_success");
        RtcClientInitSuccCB = multiLinkHybMainLinkCBEvent16;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent17 = new MultiLinkHybMainLinkCBEvent("RtcClientInitFailCB", 16, "cb_event_rtc_client_init_fail");
        RtcClientInitFailCB = multiLinkHybMainLinkCBEvent17;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent18 = new MultiLinkHybMainLinkCBEvent("LiveClientInitSuccCB", 17, "cb_event_live_client_init_success");
        LiveClientInitSuccCB = multiLinkHybMainLinkCBEvent18;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent19 = new MultiLinkHybMainLinkCBEvent("LiveClientInitFailCB", 18, "cb_event_live_client_init_fail");
        LiveClientInitFailCB = multiLinkHybMainLinkCBEvent19;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent20 = new MultiLinkHybMainLinkCBEvent("KickOutMsgCB", 19, "cb_event_receive_kick_out_msg");
        KickOutMsgCB = multiLinkHybMainLinkCBEvent20;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent21 = new MultiLinkHybMainLinkCBEvent("SysKickOutMsgCB", 20, "cb_event_receive_sys_kick_out_msg");
        SysKickOutMsgCB = multiLinkHybMainLinkCBEvent21;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent22 = new MultiLinkHybMainLinkCBEvent("LinkEndSuccessCB", 21, "cb_event_link_end_success");
        LinkEndSuccessCB = multiLinkHybMainLinkCBEvent22;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent23 = new MultiLinkHybMainLinkCBEvent("LeaveChannelSuccCB", 22, "cb_event_leave_channel_success");
        LeaveChannelSuccCB = multiLinkHybMainLinkCBEvent23;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent24 = new MultiLinkHybMainLinkCBEvent("LeaveChannelFailCB", 23, "cb_event_leave_channel_fail");
        LeaveChannelFailCB = multiLinkHybMainLinkCBEvent24;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent25 = new MultiLinkHybMainLinkCBEvent("FinishChannelSuccCB", 24, "cb_event_finish_channel_success");
        FinishChannelSuccCB = multiLinkHybMainLinkCBEvent25;
        MultiLinkHybMainLinkCBEvent multiLinkHybMainLinkCBEvent26 = new MultiLinkHybMainLinkCBEvent("FinishChannelFailCB", 25, "cb_event_finish_channel_fail");
        FinishChannelFailCB = multiLinkHybMainLinkCBEvent26;
        MultiLinkHybMainLinkCBEvent[] multiLinkHybMainLinkCBEventArr = {multiLinkHybMainLinkCBEvent, multiLinkHybMainLinkCBEvent2, multiLinkHybMainLinkCBEvent3, multiLinkHybMainLinkCBEvent4, multiLinkHybMainLinkCBEvent5, multiLinkHybMainLinkCBEvent6, multiLinkHybMainLinkCBEvent7, multiLinkHybMainLinkCBEvent8, multiLinkHybMainLinkCBEvent9, multiLinkHybMainLinkCBEvent10, multiLinkHybMainLinkCBEvent11, multiLinkHybMainLinkCBEvent12, multiLinkHybMainLinkCBEvent13, multiLinkHybMainLinkCBEvent14, multiLinkHybMainLinkCBEvent15, multiLinkHybMainLinkCBEvent16, multiLinkHybMainLinkCBEvent17, multiLinkHybMainLinkCBEvent18, multiLinkHybMainLinkCBEvent19, multiLinkHybMainLinkCBEvent20, multiLinkHybMainLinkCBEvent21, multiLinkHybMainLinkCBEvent22, multiLinkHybMainLinkCBEvent23, multiLinkHybMainLinkCBEvent24, multiLinkHybMainLinkCBEvent25, multiLinkHybMainLinkCBEvent26};
        $VALUES = multiLinkHybMainLinkCBEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybMainLinkCBEventArr);
        Companion = new Object() { // from class: X.0PMc
        };
    }

    public static MultiLinkHybMainLinkCBEvent valueOf(String str) {
        return (MultiLinkHybMainLinkCBEvent) Enum.valueOf(MultiLinkHybMainLinkCBEvent.class, str);
    }

    public MultiLinkHybMainLinkCBEvent(String str, int i, String str2) {
        this.eventType = str2;
    }
}
