package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PSNoMessageValueNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSNoMessageValueNode[] $VALUES;
    public static final PSNoMessageValueNode ChatMessageCount;
    public static final PSNoMessageValueNode MemberMessageCount;
    public static final PSNoMessageValueNode RoomMessageCount;
    public final String valueNodeName;

    public static EnumEntries<PSNoMessageValueNode> getEntries() {
        return $ENTRIES;
    }

    public final String getValueNodeName() {
        return this.valueNodeName;
    }

    public static PSNoMessageValueNode[] values() {
        return (PSNoMessageValueNode[]) $VALUES.clone();
    }

    static {
        PSNoMessageValueNode pSNoMessageValueNode = new PSNoMessageValueNode("MemberMessageCount", 0, "member_message_count");
        MemberMessageCount = pSNoMessageValueNode;
        PSNoMessageValueNode pSNoMessageValueNode2 = new PSNoMessageValueNode("RoomMessageCount", 1, "room_message_count");
        RoomMessageCount = pSNoMessageValueNode2;
        PSNoMessageValueNode pSNoMessageValueNode3 = new PSNoMessageValueNode("ChatMessageCount", 2, "chat_message_count");
        ChatMessageCount = pSNoMessageValueNode3;
        PSNoMessageValueNode[] pSNoMessageValueNodeArr = {pSNoMessageValueNode, pSNoMessageValueNode2, pSNoMessageValueNode3};
        $VALUES = pSNoMessageValueNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSNoMessageValueNodeArr);
    }

    public static PSNoMessageValueNode valueOf(String str) {
        return (PSNoMessageValueNode) Enum.valueOf(PSNoMessageValueNode.class, str);
    }

    public PSNoMessageValueNode(String str, int i, String str2) {
        this.valueNodeName = str2;
    }
}
