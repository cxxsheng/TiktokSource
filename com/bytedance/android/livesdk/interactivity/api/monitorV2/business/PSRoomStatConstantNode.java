package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PSRoomStatConstantNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSRoomStatConstantNode[] $VALUES;
    public static final PSRoomStatConstantNode FirstMessageShowDelay;
    public final String nodeName = "first_message_show_delay";

    public static EnumEntries<PSRoomStatConstantNode> getEntries() {
        return $ENTRIES;
    }

    public final String getNodeName() {
        return this.nodeName;
    }

    public static PSRoomStatConstantNode[] values() {
        return (PSRoomStatConstantNode[]) $VALUES.clone();
    }

    static {
        PSRoomStatConstantNode pSRoomStatConstantNode = new PSRoomStatConstantNode();
        FirstMessageShowDelay = pSRoomStatConstantNode;
        PSRoomStatConstantNode[] pSRoomStatConstantNodeArr = {pSRoomStatConstantNode};
        $VALUES = pSRoomStatConstantNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSRoomStatConstantNodeArr);
    }

    public static PSRoomStatConstantNode valueOf(String str) {
        return (PSRoomStatConstantNode) Enum.valueOf(PSRoomStatConstantNode.class, str);
    }
}
