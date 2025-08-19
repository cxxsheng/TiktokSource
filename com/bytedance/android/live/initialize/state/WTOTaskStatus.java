package com.bytedance.android.live.initialize.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WTOTaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOTaskStatus[] $VALUES;
    public static final WTOTaskStatus FAILED;
    public static final WTOTaskStatus FINISHED;
    public static final WTOTaskStatus IDLE;
    public static final WTOTaskStatus QUEUE;
    public static final WTOTaskStatus RUNNING;

    public static EnumEntries<WTOTaskStatus> getEntries() {
        return $ENTRIES;
    }

    public static WTOTaskStatus[] values() {
        return (WTOTaskStatus[]) $VALUES.clone();
    }

    static {
        WTOTaskStatus wTOTaskStatus = new WTOTaskStatus("IDLE", 0);
        IDLE = wTOTaskStatus;
        WTOTaskStatus wTOTaskStatus2 = new WTOTaskStatus("QUEUE", 1);
        QUEUE = wTOTaskStatus2;
        WTOTaskStatus wTOTaskStatus3 = new WTOTaskStatus("RUNNING", 2);
        RUNNING = wTOTaskStatus3;
        WTOTaskStatus wTOTaskStatus4 = new WTOTaskStatus("FINISHED", 3);
        FINISHED = wTOTaskStatus4;
        WTOTaskStatus wTOTaskStatus5 = new WTOTaskStatus("FAILED", 4);
        FAILED = wTOTaskStatus5;
        WTOTaskStatus[] wTOTaskStatusArr = {wTOTaskStatus, wTOTaskStatus2, wTOTaskStatus3, wTOTaskStatus4, wTOTaskStatus5};
        $VALUES = wTOTaskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOTaskStatusArr);
    }

    public static WTOTaskStatus valueOf(String str) {
        return (WTOTaskStatus) Enum.valueOf(WTOTaskStatus.class, str);
    }

    public WTOTaskStatus(String str, int i) {
    }
}
