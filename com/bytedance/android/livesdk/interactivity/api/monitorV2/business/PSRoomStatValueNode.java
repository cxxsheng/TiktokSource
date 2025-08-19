package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PSRoomStatValueNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSRoomStatValueNode[] $VALUES;
    public static final PSRoomStatValueNode ChatMessageReceiveCount;
    public static final PSRoomStatValueNode ChatMessageShowCount;
    public static final PSRoomStatValueNode GiftMessageReceiveCount;
    public static final PSRoomStatValueNode GiftMessageShowCount;
    public static final PSRoomStatValueNode HistoryMessageFetchCostTime;
    public static final PSRoomStatValueNode LandscapeDanmakuReceiveCount;
    public static final PSRoomStatValueNode LandscapeDanmakuShowCount;
    public static final PSRoomStatValueNode PaidDanmakuReceiveCount;
    public static final PSRoomStatValueNode PaidDanmakuShowCount;
    public static final PSRoomStatValueNode PortraitDanmakuReceiveCount;
    public static final PSRoomStatValueNode PortraitDanmakuShowCount;
    public static final PSRoomStatValueNode ReceiveBackendTopMsgCostTime;
    public static final PSRoomStatValueNode ReceiveHistoryMsgCostTime;
    public static final PSRoomStatValueNode ReceiveRealtimeMsgCostTime;
    public static final PSRoomStatValueNode SystemMessageReceiveCount;
    public static final PSRoomStatValueNode SystemMessageShowCount;
    public static final PSRoomStatValueNode TotalEnqueueCount;
    public static final PSRoomStatValueNode TotalFloatCount;
    public static final PSRoomStatValueNode TotalFoldCount;
    public static final PSRoomStatValueNode TotalMsgCount;
    public static final PSRoomStatValueNode TotalOverlimitDrop;
    public static final PSRoomStatValueNode TotalOvertimeDrop;
    public static final PSRoomStatValueNode TotalScrollCount;
    public static final PSRoomStatValueNode TotalShowCount;
    public final String valueNodeName;

    public static EnumEntries<PSRoomStatValueNode> getEntries() {
        return $ENTRIES;
    }

    public final String getValueNodeName() {
        return this.valueNodeName;
    }

    public static PSRoomStatValueNode[] values() {
        return (PSRoomStatValueNode[]) $VALUES.clone();
    }

    static {
        PSRoomStatValueNode pSRoomStatValueNode = new PSRoomStatValueNode("TotalMsgCount", 0, "total_msg_count");
        TotalMsgCount = pSRoomStatValueNode;
        PSRoomStatValueNode pSRoomStatValueNode2 = new PSRoomStatValueNode("TotalEnqueueCount", 1, "total_enqueue_count");
        TotalEnqueueCount = pSRoomStatValueNode2;
        PSRoomStatValueNode pSRoomStatValueNode3 = new PSRoomStatValueNode("TotalShowCount", 2, "total_show_count");
        TotalShowCount = pSRoomStatValueNode3;
        PSRoomStatValueNode pSRoomStatValueNode4 = new PSRoomStatValueNode("TotalScrollCount", 3, "total_scroll_count");
        TotalScrollCount = pSRoomStatValueNode4;
        PSRoomStatValueNode pSRoomStatValueNode5 = new PSRoomStatValueNode("TotalFoldCount", 4, "total_fold_count");
        TotalFoldCount = pSRoomStatValueNode5;
        PSRoomStatValueNode pSRoomStatValueNode6 = new PSRoomStatValueNode("TotalFloatCount", 5, "total_float_count");
        TotalFloatCount = pSRoomStatValueNode6;
        PSRoomStatValueNode pSRoomStatValueNode7 = new PSRoomStatValueNode("TotalOvertimeDrop", 6, "total_overtime_drop");
        TotalOvertimeDrop = pSRoomStatValueNode7;
        PSRoomStatValueNode pSRoomStatValueNode8 = new PSRoomStatValueNode("TotalOverlimitDrop", 7, "total_overlimit_drop");
        TotalOverlimitDrop = pSRoomStatValueNode8;
        PSRoomStatValueNode pSRoomStatValueNode9 = new PSRoomStatValueNode("HistoryMessageFetchCostTime", 8, "history_message_fetch_cost_time");
        HistoryMessageFetchCostTime = pSRoomStatValueNode9;
        PSRoomStatValueNode pSRoomStatValueNode10 = new PSRoomStatValueNode("ReceiveHistoryMsgCostTime", 9, "receive_history_msg_cost_time");
        ReceiveHistoryMsgCostTime = pSRoomStatValueNode10;
        PSRoomStatValueNode pSRoomStatValueNode11 = new PSRoomStatValueNode("ReceiveRealtimeMsgCostTime", 10, "receive_realtime_msg_cost_time");
        ReceiveRealtimeMsgCostTime = pSRoomStatValueNode11;
        PSRoomStatValueNode pSRoomStatValueNode12 = new PSRoomStatValueNode("ReceiveBackendTopMsgCostTime", 11, "receive_backend_top_msg_cost_time");
        ReceiveBackendTopMsgCostTime = pSRoomStatValueNode12;
        PSRoomStatValueNode pSRoomStatValueNode13 = new PSRoomStatValueNode("ChatMessageReceiveCount", 12, "chat_receive_count");
        ChatMessageReceiveCount = pSRoomStatValueNode13;
        PSRoomStatValueNode pSRoomStatValueNode14 = new PSRoomStatValueNode("ChatMessageShowCount", 13, "chat_show_count");
        ChatMessageShowCount = pSRoomStatValueNode14;
        PSRoomStatValueNode pSRoomStatValueNode15 = new PSRoomStatValueNode("GiftMessageReceiveCount", 14, "gift_receive_count");
        GiftMessageReceiveCount = pSRoomStatValueNode15;
        PSRoomStatValueNode pSRoomStatValueNode16 = new PSRoomStatValueNode("GiftMessageShowCount", 15, "gift_show_count");
        GiftMessageShowCount = pSRoomStatValueNode16;
        PSRoomStatValueNode pSRoomStatValueNode17 = new PSRoomStatValueNode("SystemMessageReceiveCount", 16, "system_receive_count");
        SystemMessageReceiveCount = pSRoomStatValueNode17;
        PSRoomStatValueNode pSRoomStatValueNode18 = new PSRoomStatValueNode("SystemMessageShowCount", 17, "system_show_count");
        SystemMessageShowCount = pSRoomStatValueNode18;
        PSRoomStatValueNode pSRoomStatValueNode19 = new PSRoomStatValueNode("LandscapeDanmakuReceiveCount", 18, "landscape_danmaku_receive_count");
        LandscapeDanmakuReceiveCount = pSRoomStatValueNode19;
        PSRoomStatValueNode pSRoomStatValueNode20 = new PSRoomStatValueNode("LandscapeDanmakuShowCount", 19, "landscape_danmaku_show_count");
        LandscapeDanmakuShowCount = pSRoomStatValueNode20;
        PSRoomStatValueNode pSRoomStatValueNode21 = new PSRoomStatValueNode("PortraitDanmakuReceiveCount", 20, "portrait_danmaku_receive_count");
        PortraitDanmakuReceiveCount = pSRoomStatValueNode21;
        PSRoomStatValueNode pSRoomStatValueNode22 = new PSRoomStatValueNode("PortraitDanmakuShowCount", 21, "portrait_danmaku_show_count");
        PortraitDanmakuShowCount = pSRoomStatValueNode22;
        PSRoomStatValueNode pSRoomStatValueNode23 = new PSRoomStatValueNode("PaidDanmakuReceiveCount", 22, "privilege_danmaku_receive_count");
        PaidDanmakuReceiveCount = pSRoomStatValueNode23;
        PSRoomStatValueNode pSRoomStatValueNode24 = new PSRoomStatValueNode("PaidDanmakuShowCount", 23, "privilege_danmaku_show_count");
        PaidDanmakuShowCount = pSRoomStatValueNode24;
        PSRoomStatValueNode[] pSRoomStatValueNodeArr = {pSRoomStatValueNode, pSRoomStatValueNode2, pSRoomStatValueNode3, pSRoomStatValueNode4, pSRoomStatValueNode5, pSRoomStatValueNode6, pSRoomStatValueNode7, pSRoomStatValueNode8, pSRoomStatValueNode9, pSRoomStatValueNode10, pSRoomStatValueNode11, pSRoomStatValueNode12, pSRoomStatValueNode13, pSRoomStatValueNode14, pSRoomStatValueNode15, pSRoomStatValueNode16, pSRoomStatValueNode17, pSRoomStatValueNode18, pSRoomStatValueNode19, pSRoomStatValueNode20, pSRoomStatValueNode21, pSRoomStatValueNode22, pSRoomStatValueNode23, pSRoomStatValueNode24};
        $VALUES = pSRoomStatValueNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSRoomStatValueNodeArr);
    }

    public static PSRoomStatValueNode valueOf(String str) {
        return (PSRoomStatValueNode) Enum.valueOf(PSRoomStatValueNode.class, str);
    }

    public PSRoomStatValueNode(String str, int i, String str2) {
        this.valueNodeName = str2;
    }
}
