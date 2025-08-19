package com.bytedance.android.live.profit.lottery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LotteryFromIMStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LotteryFromIMStatus[] $VALUES;
    public static final LotteryFromIMStatus LOTTERY_CANCELED;
    public static final LotteryFromIMStatus LOTTERY_FINISHED;
    public static final LotteryFromIMStatus LOTTERY_ONGOING;
    public static final LotteryFromIMStatus LOTTERY_REJECTED;
    public final String statusMsg;

    public static EnumEntries<LotteryFromIMStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public static LotteryFromIMStatus[] values() {
        return (LotteryFromIMStatus[]) $VALUES.clone();
    }

    static {
        LotteryFromIMStatus lotteryFromIMStatus = new LotteryFromIMStatus("LOTTERY_ONGOING", 0, "lottery_ongoing");
        LOTTERY_ONGOING = lotteryFromIMStatus;
        LotteryFromIMStatus lotteryFromIMStatus2 = new LotteryFromIMStatus("LOTTERY_FINISHED", 1, "lottery_finished");
        LOTTERY_FINISHED = lotteryFromIMStatus2;
        LotteryFromIMStatus lotteryFromIMStatus3 = new LotteryFromIMStatus("LOTTERY_REJECTED", 2, "lottery_rejected");
        LOTTERY_REJECTED = lotteryFromIMStatus3;
        LotteryFromIMStatus lotteryFromIMStatus4 = new LotteryFromIMStatus("LOTTERY_CANCELED", 3, "lottery_canceled");
        LOTTERY_CANCELED = lotteryFromIMStatus4;
        LotteryFromIMStatus[] lotteryFromIMStatusArr = {lotteryFromIMStatus, lotteryFromIMStatus2, lotteryFromIMStatus3, lotteryFromIMStatus4};
        $VALUES = lotteryFromIMStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lotteryFromIMStatusArr);
    }

    public static LotteryFromIMStatus valueOf(String str) {
        return (LotteryFromIMStatus) Enum.valueOf(LotteryFromIMStatus.class, str);
    }

    public LotteryFromIMStatus(String str, int i, String str2) {
        this.statusMsg = str2;
    }
}
