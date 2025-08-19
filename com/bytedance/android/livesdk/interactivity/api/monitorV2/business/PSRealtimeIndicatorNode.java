package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PSRealtimeIndicatorNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSRealtimeIndicatorNode[] $VALUES;
    public static final PSRealtimeIndicatorNode AsyncRendConsume;
    public static final PSRealtimeIndicatorNode BindAvgConsume;
    public static final PSRealtimeIndicatorNode ChatMessageShowDelay;
    public static final PSRealtimeIndicatorNode FloatShowDelayAvg;
    public static final PSRealtimeIndicatorNode GiftMessageShowDelay;
    public static final PSRealtimeIndicatorNode HighPriorityShowDelay;
    public static final PSRealtimeIndicatorNode LandscapeChatDanmakuShowDelay;
    public static final PSRealtimeIndicatorNode LandscapeDanmakuDispatchAndShowDelay;
    public static final PSRealtimeIndicatorNode LandscapeDanmakuShowDelay;
    public static final PSRealtimeIndicatorNode LandscapeGiftDanmakuShowDelay;
    public static final PSRealtimeIndicatorNode LowPriorityShowDelay;
    public static final PSRealtimeIndicatorNode MessageRendTextConsume;
    public static final PSRealtimeIndicatorNode MessageRendTextSuccessRate;
    public static final PSRealtimeIndicatorNode NormalPriorityShowDelay;
    public static final PSRealtimeIndicatorNode OtherMessageShowDelay;
    public static final PSRealtimeIndicatorNode PortraitDanmakuShowDelay;
    public static final PSRealtimeIndicatorNode ScrollDispatchAndShowDelayAvg;
    public static final PSRealtimeIndicatorNode ScrollShowDelayAvg;
    public static final PSRealtimeIndicatorNode SelfCommentSendSuccessDelayAvg;
    public static final PSRealtimeIndicatorNode SelfCommentShowDelayAvg;
    public static final PSRealtimeIndicatorNode SelfMsgShowDelayAvg;
    public static final PSRealtimeIndicatorNode SystemMessageShowDelay;
    public final String indicatorNodeName;

    public static EnumEntries<PSRealtimeIndicatorNode> getEntries() {
        return $ENTRIES;
    }

    public final String getIndicatorNodeName() {
        return this.indicatorNodeName;
    }

    public static PSRealtimeIndicatorNode[] values() {
        return (PSRealtimeIndicatorNode[]) $VALUES.clone();
    }

    static {
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode = new PSRealtimeIndicatorNode("ScrollShowDelayAvg", 0, "scroll_show_delay_avg");
        ScrollShowDelayAvg = pSRealtimeIndicatorNode;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode2 = new PSRealtimeIndicatorNode("ScrollDispatchAndShowDelayAvg", 1, "scroll_dispatch_and_show_delay_avy");
        ScrollDispatchAndShowDelayAvg = pSRealtimeIndicatorNode2;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode3 = new PSRealtimeIndicatorNode("FloatShowDelayAvg", 2, "float_show_delay_avg");
        FloatShowDelayAvg = pSRealtimeIndicatorNode3;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode4 = new PSRealtimeIndicatorNode("BindAvgConsume", 3, "message_bind_avg_consume");
        BindAvgConsume = pSRealtimeIndicatorNode4;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode5 = new PSRealtimeIndicatorNode("AsyncRendConsume", 4, "async_rend_consume");
        AsyncRendConsume = pSRealtimeIndicatorNode5;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode6 = new PSRealtimeIndicatorNode("MessageRendTextConsume", 5, "message_rend_text_consume");
        MessageRendTextConsume = pSRealtimeIndicatorNode6;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode7 = new PSRealtimeIndicatorNode("MessageRendTextSuccessRate", 6, "message_rend_text_success_rate");
        MessageRendTextSuccessRate = pSRealtimeIndicatorNode7;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode8 = new PSRealtimeIndicatorNode("SelfMsgShowDelayAvg", 7, "selfmsg_show_delay_avg");
        SelfMsgShowDelayAvg = pSRealtimeIndicatorNode8;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode9 = new PSRealtimeIndicatorNode("SelfCommentSendSuccessDelayAvg", 8, "self_comment_send_success_avg");
        SelfCommentSendSuccessDelayAvg = pSRealtimeIndicatorNode9;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode10 = new PSRealtimeIndicatorNode("SelfCommentShowDelayAvg", 9, "self_comment_show_delay_avg");
        SelfCommentShowDelayAvg = pSRealtimeIndicatorNode10;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode11 = new PSRealtimeIndicatorNode("ChatMessageShowDelay", 10, "chat_show_delay_avg");
        ChatMessageShowDelay = pSRealtimeIndicatorNode11;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode12 = new PSRealtimeIndicatorNode("GiftMessageShowDelay", 11, "gift_show_delay_avg");
        GiftMessageShowDelay = pSRealtimeIndicatorNode12;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode13 = new PSRealtimeIndicatorNode("SystemMessageShowDelay", 12, "system_show_delay_avg");
        SystemMessageShowDelay = pSRealtimeIndicatorNode13;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode14 = new PSRealtimeIndicatorNode("OtherMessageShowDelay", 13, "other_show_delay_avg");
        OtherMessageShowDelay = pSRealtimeIndicatorNode14;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode15 = new PSRealtimeIndicatorNode("HighPriorityShowDelay", 14, "high_priority_show_delay");
        HighPriorityShowDelay = pSRealtimeIndicatorNode15;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode16 = new PSRealtimeIndicatorNode("NormalPriorityShowDelay", 15, "normal_priority_show_delay");
        NormalPriorityShowDelay = pSRealtimeIndicatorNode16;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode17 = new PSRealtimeIndicatorNode("LowPriorityShowDelay", 16, "low_priority_show_delay");
        LowPriorityShowDelay = pSRealtimeIndicatorNode17;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode18 = new PSRealtimeIndicatorNode("LandscapeDanmakuShowDelay", 17, "landscape_danmaku_show_delay");
        LandscapeDanmakuShowDelay = pSRealtimeIndicatorNode18;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode19 = new PSRealtimeIndicatorNode("LandscapeDanmakuDispatchAndShowDelay", 18, "landscape_danmaku_dispatch_and_show_delay");
        LandscapeDanmakuDispatchAndShowDelay = pSRealtimeIndicatorNode19;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode20 = new PSRealtimeIndicatorNode("LandscapeChatDanmakuShowDelay", 19, "landscape_chat_danmaku_show_delay");
        LandscapeChatDanmakuShowDelay = pSRealtimeIndicatorNode20;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode21 = new PSRealtimeIndicatorNode("LandscapeGiftDanmakuShowDelay", 20, "landscape_gift_danmaku_show_delay");
        LandscapeGiftDanmakuShowDelay = pSRealtimeIndicatorNode21;
        PSRealtimeIndicatorNode pSRealtimeIndicatorNode22 = new PSRealtimeIndicatorNode("PortraitDanmakuShowDelay", 21, "portrait_danmaku_show_delay");
        PortraitDanmakuShowDelay = pSRealtimeIndicatorNode22;
        PSRealtimeIndicatorNode[] pSRealtimeIndicatorNodeArr = {pSRealtimeIndicatorNode, pSRealtimeIndicatorNode2, pSRealtimeIndicatorNode3, pSRealtimeIndicatorNode4, pSRealtimeIndicatorNode5, pSRealtimeIndicatorNode6, pSRealtimeIndicatorNode7, pSRealtimeIndicatorNode8, pSRealtimeIndicatorNode9, pSRealtimeIndicatorNode10, pSRealtimeIndicatorNode11, pSRealtimeIndicatorNode12, pSRealtimeIndicatorNode13, pSRealtimeIndicatorNode14, pSRealtimeIndicatorNode15, pSRealtimeIndicatorNode16, pSRealtimeIndicatorNode17, pSRealtimeIndicatorNode18, pSRealtimeIndicatorNode19, pSRealtimeIndicatorNode20, pSRealtimeIndicatorNode21, pSRealtimeIndicatorNode22};
        $VALUES = pSRealtimeIndicatorNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSRealtimeIndicatorNodeArr);
    }

    public static PSRealtimeIndicatorNode valueOf(String str) {
        return (PSRealtimeIndicatorNode) Enum.valueOf(PSRealtimeIndicatorNode.class, str);
    }

    public PSRealtimeIndicatorNode(String str, int i, String str2) {
        this.indicatorNodeName = str2;
    }
}
