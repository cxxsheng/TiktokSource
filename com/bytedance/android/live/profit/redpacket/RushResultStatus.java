package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RushResultStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RushResultStatus[] $VALUES;
    public static final RushResultStatus RUSH_RESULT_EXPIRED;
    public static final RushResultStatus RUSH_RESULT_FAILED;
    public static final RushResultStatus RUSH_RESULT_LYNX;
    public static final RushResultStatus RUSH_RESULT_SUCCESSED;
    public final String statusMsg;

    public static EnumEntries<RushResultStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public static RushResultStatus[] values() {
        return (RushResultStatus[]) $VALUES.clone();
    }

    static {
        RushResultStatus rushResultStatus = new RushResultStatus("RUSH_RESULT_SUCCESSED", 0, "successed");
        RUSH_RESULT_SUCCESSED = rushResultStatus;
        RushResultStatus rushResultStatus2 = new RushResultStatus("RUSH_RESULT_FAILED", 1, "failed");
        RUSH_RESULT_FAILED = rushResultStatus2;
        RushResultStatus rushResultStatus3 = new RushResultStatus("RUSH_RESULT_EXPIRED", 2, "expired");
        RUSH_RESULT_EXPIRED = rushResultStatus3;
        RushResultStatus rushResultStatus4 = new RushResultStatus("RUSH_RESULT_LYNX", 3, "lynx");
        RUSH_RESULT_LYNX = rushResultStatus4;
        RushResultStatus[] rushResultStatusArr = {rushResultStatus, rushResultStatus2, rushResultStatus3, rushResultStatus4};
        $VALUES = rushResultStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rushResultStatusArr);
    }

    public static RushResultStatus valueOf(String str) {
        return (RushResultStatus) Enum.valueOf(RushResultStatus.class, str);
    }

    public RushResultStatus(String str, int i, String str2) {
        this.statusMsg = str2;
    }
}
