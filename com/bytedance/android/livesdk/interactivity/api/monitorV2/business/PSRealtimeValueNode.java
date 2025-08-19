package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PSRealtimeValueNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSRealtimeValueNode[] $VALUES;
    public static final PSRealtimeValueNode EnqueueCount;
    public static final PSRealtimeValueNode MsgCount;
    public static final PSRealtimeValueNode ShowCount;
    public final String valueNodeName;

    public static EnumEntries<PSRealtimeValueNode> getEntries() {
        return $ENTRIES;
    }

    public final String getValueNodeName() {
        return this.valueNodeName;
    }

    public static PSRealtimeValueNode[] values() {
        return (PSRealtimeValueNode[]) $VALUES.clone();
    }

    static {
        PSRealtimeValueNode pSRealtimeValueNode = new PSRealtimeValueNode("MsgCount", 0, "period_msg_count");
        MsgCount = pSRealtimeValueNode;
        PSRealtimeValueNode pSRealtimeValueNode2 = new PSRealtimeValueNode("EnqueueCount", 1, "period_enqueue_count");
        EnqueueCount = pSRealtimeValueNode2;
        PSRealtimeValueNode pSRealtimeValueNode3 = new PSRealtimeValueNode("ShowCount", 2, "period_show_count");
        ShowCount = pSRealtimeValueNode3;
        PSRealtimeValueNode[] pSRealtimeValueNodeArr = {pSRealtimeValueNode, pSRealtimeValueNode2, pSRealtimeValueNode3};
        $VALUES = pSRealtimeValueNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSRealtimeValueNodeArr);
    }

    public static PSRealtimeValueNode valueOf(String str) {
        return (PSRealtimeValueNode) Enum.valueOf(PSRealtimeValueNode.class, str);
    }

    public PSRealtimeValueNode(String str, int i, String str2) {
        this.valueNodeName = str2;
    }
}
