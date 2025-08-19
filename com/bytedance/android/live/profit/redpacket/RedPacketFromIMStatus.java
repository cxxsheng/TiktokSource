package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RedPacketFromIMStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketFromIMStatus[] $VALUES;
    public static final RedPacketFromIMStatus RED_PACKET_EMPTY;
    public static final RedPacketFromIMStatus RED_PACKET_RECEIVED;
    public final String statusMsg;

    public static EnumEntries<RedPacketFromIMStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public static RedPacketFromIMStatus[] values() {
        return (RedPacketFromIMStatus[]) $VALUES.clone();
    }

    static {
        RedPacketFromIMStatus redPacketFromIMStatus = new RedPacketFromIMStatus("RED_PACKET_RECEIVED", 0, "receive");
        RED_PACKET_RECEIVED = redPacketFromIMStatus;
        RedPacketFromIMStatus redPacketFromIMStatus2 = new RedPacketFromIMStatus("RED_PACKET_EMPTY", 1, "empty");
        RED_PACKET_EMPTY = redPacketFromIMStatus2;
        RedPacketFromIMStatus[] redPacketFromIMStatusArr = {redPacketFromIMStatus, redPacketFromIMStatus2};
        $VALUES = redPacketFromIMStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketFromIMStatusArr);
    }

    public static RedPacketFromIMStatus valueOf(String str) {
        return (RedPacketFromIMStatus) Enum.valueOf(RedPacketFromIMStatus.class, str);
    }

    public RedPacketFromIMStatus(String str, int i, String str2) {
        this.statusMsg = str2;
    }
}
