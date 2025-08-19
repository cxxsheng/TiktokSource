package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RedPacketDialogShowFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketDialogShowFrom[] $VALUES;
    public static final RedPacketDialogShowFrom RECEIVE;
    public static final RedPacketDialogShowFrom REWARD;
    public static final RedPacketDialogShowFrom STI_CLICK;

    public static EnumEntries<RedPacketDialogShowFrom> getEntries() {
        return $ENTRIES;
    }

    public static RedPacketDialogShowFrom[] values() {
        return (RedPacketDialogShowFrom[]) $VALUES.clone();
    }

    static {
        RedPacketDialogShowFrom redPacketDialogShowFrom = new RedPacketDialogShowFrom("STI_CLICK", 0);
        STI_CLICK = redPacketDialogShowFrom;
        RedPacketDialogShowFrom redPacketDialogShowFrom2 = new RedPacketDialogShowFrom("RECEIVE", 1);
        RECEIVE = redPacketDialogShowFrom2;
        RedPacketDialogShowFrom redPacketDialogShowFrom3 = new RedPacketDialogShowFrom("REWARD", 2);
        REWARD = redPacketDialogShowFrom3;
        RedPacketDialogShowFrom[] redPacketDialogShowFromArr = {redPacketDialogShowFrom, redPacketDialogShowFrom2, redPacketDialogShowFrom3};
        $VALUES = redPacketDialogShowFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketDialogShowFromArr);
    }

    public static RedPacketDialogShowFrom valueOf(String str) {
        return (RedPacketDialogShowFrom) Enum.valueOf(RedPacketDialogShowFrom.class, str);
    }

    public RedPacketDialogShowFrom(String str, int i) {
    }
}
