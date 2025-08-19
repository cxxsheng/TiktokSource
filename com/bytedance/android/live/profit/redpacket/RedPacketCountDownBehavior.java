package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RedPacketCountDownBehavior {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketCountDownBehavior[] $VALUES;
    public static final RedPacketCountDownBehavior AnimatorAsSpecialTimer;
    public static final RedPacketCountDownBehavior CountDownTimerAsSpecialTimer;
    public static final RedPacketCountDownBehavior NoSpecialTimer;
    public final int value;

    public static EnumEntries<RedPacketCountDownBehavior> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedPacketCountDownBehavior[] values() {
        return (RedPacketCountDownBehavior[]) $VALUES.clone();
    }

    static {
        RedPacketCountDownBehavior redPacketCountDownBehavior = new RedPacketCountDownBehavior("AnimatorAsSpecialTimer", 0, 0);
        AnimatorAsSpecialTimer = redPacketCountDownBehavior;
        RedPacketCountDownBehavior redPacketCountDownBehavior2 = new RedPacketCountDownBehavior("NoSpecialTimer", 1, 1);
        NoSpecialTimer = redPacketCountDownBehavior2;
        RedPacketCountDownBehavior redPacketCountDownBehavior3 = new RedPacketCountDownBehavior("CountDownTimerAsSpecialTimer", 2, 2);
        CountDownTimerAsSpecialTimer = redPacketCountDownBehavior3;
        RedPacketCountDownBehavior[] redPacketCountDownBehaviorArr = {redPacketCountDownBehavior, redPacketCountDownBehavior2, redPacketCountDownBehavior3};
        $VALUES = redPacketCountDownBehaviorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketCountDownBehaviorArr);
    }

    public static RedPacketCountDownBehavior valueOf(String str) {
        return (RedPacketCountDownBehavior) Enum.valueOf(RedPacketCountDownBehavior.class, str);
    }

    public RedPacketCountDownBehavior(String str, int i, int i2) {
        this.value = i2;
    }
}
