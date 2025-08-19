package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class RedPacketMissReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketMissReason[] $VALUES;
    public static final RedPacketMissReason Empty;
    public static final RedPacketMissReason Expired;
    public final String reasonString;

    public static EnumEntries<RedPacketMissReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReasonString() {
        return this.reasonString;
    }

    public static RedPacketMissReason[] values() {
        return (RedPacketMissReason[]) $VALUES.clone();
    }

    static {
        RedPacketMissReason redPacketMissReason = new RedPacketMissReason("Empty", 0, "grab_over");
        Empty = redPacketMissReason;
        RedPacketMissReason redPacketMissReason2 = new RedPacketMissReason("Expired", 1, "disappear");
        Expired = redPacketMissReason2;
        RedPacketMissReason[] redPacketMissReasonArr = {redPacketMissReason, redPacketMissReason2};
        $VALUES = redPacketMissReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketMissReasonArr);
    }

    public static RedPacketMissReason valueOf(String str) {
        return (RedPacketMissReason) Enum.valueOf(RedPacketMissReason.class, str);
    }

    public RedPacketMissReason(String str, int i, String str2) {
        this.reasonString = str2;
    }
}
