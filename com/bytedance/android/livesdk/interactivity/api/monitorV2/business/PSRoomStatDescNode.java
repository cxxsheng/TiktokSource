package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PSRoomStatDescNode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSRoomStatDescNode[] $VALUES;
    public static final PSRoomStatDescNode PublicScreenReceiveFirstMessageType;
    public static final PSRoomStatDescNode PublicScreenShowStatus;
    public final String descName;

    public static EnumEntries<PSRoomStatDescNode> getEntries() {
        return $ENTRIES;
    }

    public final String getDescName() {
        return this.descName;
    }

    public static PSRoomStatDescNode[] values() {
        return (PSRoomStatDescNode[]) $VALUES.clone();
    }

    static {
        PSRoomStatDescNode pSRoomStatDescNode = new PSRoomStatDescNode("PublicScreenShowStatus", 0, "public_screen_show_status");
        PublicScreenShowStatus = pSRoomStatDescNode;
        PSRoomStatDescNode pSRoomStatDescNode2 = new PSRoomStatDescNode("PublicScreenReceiveFirstMessageType", 1, "public_screen_first_message_type");
        PublicScreenReceiveFirstMessageType = pSRoomStatDescNode2;
        PSRoomStatDescNode[] pSRoomStatDescNodeArr = {pSRoomStatDescNode, pSRoomStatDescNode2};
        $VALUES = pSRoomStatDescNodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSRoomStatDescNodeArr);
    }

    public static PSRoomStatDescNode valueOf(String str) {
        return (PSRoomStatDescNode) Enum.valueOf(PSRoomStatDescNode.class, str);
    }

    public PSRoomStatDescNode(String str, int i, String str2) {
        this.descName = str2;
    }
}
