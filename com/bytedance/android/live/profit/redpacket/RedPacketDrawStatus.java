package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RedPacketDrawStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketDrawStatus[] $VALUES;
    public static final RedPacketDrawStatus JOINED;
    public static final RedPacketDrawStatus REWARDED;
    public static final RedPacketDrawStatus UNREWARDED;

    public static EnumEntries<RedPacketDrawStatus> getEntries() {
        return $ENTRIES;
    }

    public static RedPacketDrawStatus[] values() {
        return (RedPacketDrawStatus[]) $VALUES.clone();
    }

    static {
        RedPacketDrawStatus redPacketDrawStatus = new RedPacketDrawStatus("JOINED", 0);
        JOINED = redPacketDrawStatus;
        RedPacketDrawStatus redPacketDrawStatus2 = new RedPacketDrawStatus("UNREWARDED", 1);
        UNREWARDED = redPacketDrawStatus2;
        RedPacketDrawStatus redPacketDrawStatus3 = new RedPacketDrawStatus("REWARDED", 2);
        REWARDED = redPacketDrawStatus3;
        RedPacketDrawStatus[] redPacketDrawStatusArr = {redPacketDrawStatus, redPacketDrawStatus2, redPacketDrawStatus3};
        $VALUES = redPacketDrawStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketDrawStatusArr);
    }

    public static RedPacketDrawStatus valueOf(String str) {
        return (RedPacketDrawStatus) Enum.valueOf(RedPacketDrawStatus.class, str);
    }

    public RedPacketDrawStatus(String str, int i) {
    }
}
