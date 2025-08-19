package com.bytedance.android.live.initialize.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WTOSchedulerStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOSchedulerStatus[] $VALUES;
    public static final WTOSchedulerStatus BLOCK_FINISHED;
    public static final WTOSchedulerStatus FINISHED;
    public static final WTOSchedulerStatus IDLE;
    public static final WTOSchedulerStatus RUNNING;

    public static EnumEntries<WTOSchedulerStatus> getEntries() {
        return $ENTRIES;
    }

    public static WTOSchedulerStatus[] values() {
        return (WTOSchedulerStatus[]) $VALUES.clone();
    }

    static {
        WTOSchedulerStatus wTOSchedulerStatus = new WTOSchedulerStatus("IDLE", 0);
        IDLE = wTOSchedulerStatus;
        WTOSchedulerStatus wTOSchedulerStatus2 = new WTOSchedulerStatus("RUNNING", 1);
        RUNNING = wTOSchedulerStatus2;
        WTOSchedulerStatus wTOSchedulerStatus3 = new WTOSchedulerStatus("BLOCK_FINISHED", 2);
        BLOCK_FINISHED = wTOSchedulerStatus3;
        WTOSchedulerStatus wTOSchedulerStatus4 = new WTOSchedulerStatus("FINISHED", 3);
        FINISHED = wTOSchedulerStatus4;
        WTOSchedulerStatus[] wTOSchedulerStatusArr = {wTOSchedulerStatus, wTOSchedulerStatus2, wTOSchedulerStatus3, wTOSchedulerStatus4};
        $VALUES = wTOSchedulerStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOSchedulerStatusArr);
    }

    public static WTOSchedulerStatus valueOf(String str) {
        return (WTOSchedulerStatus) Enum.valueOf(WTOSchedulerStatus.class, str);
    }

    public WTOSchedulerStatus(String str, int i) {
    }
}
