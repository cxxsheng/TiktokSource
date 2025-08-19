package com.bytedance.android.live.room.api.playopt.topspeed.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveRiskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveRiskStatus[] $VALUES;
    public static final LiveRiskStatus HIGH_RISK;
    public static final LiveRiskStatus LOW_RISK;
    public final int code;

    public static EnumEntries<LiveRiskStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static LiveRiskStatus[] values() {
        return (LiveRiskStatus[]) $VALUES.clone();
    }

    static {
        LiveRiskStatus liveRiskStatus = new LiveRiskStatus("LOW_RISK", 0, 0);
        LOW_RISK = liveRiskStatus;
        LiveRiskStatus liveRiskStatus2 = new LiveRiskStatus("HIGH_RISK", 1, 1);
        HIGH_RISK = liveRiskStatus2;
        LiveRiskStatus[] liveRiskStatusArr = {liveRiskStatus, liveRiskStatus2};
        $VALUES = liveRiskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveRiskStatusArr);
    }

    public static LiveRiskStatus valueOf(String str) {
        return (LiveRiskStatus) Enum.valueOf(LiveRiskStatus.class, str);
    }

    public LiveRiskStatus(String str, int i, int i2) {
        this.code = i2;
    }
}
