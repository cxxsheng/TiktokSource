package com.aweme.im.platform.host.basic.performance.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class WorkTypeStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WorkTypeStub[] $VALUES;
    public static final WorkTypeStub BACKGROUND;
    public static final WorkTypeStub BOOT_FINISH;
    public static final WorkTypeStub IDLE;
    public static final WorkTypeStub MAIN;
    public static final WorkTypeStub SPARSE;

    public static EnumEntries<WorkTypeStub> getEntries() {
        return $ENTRIES;
    }

    public static WorkTypeStub[] values() {
        return (WorkTypeStub[]) $VALUES.clone();
    }

    static {
        WorkTypeStub workTypeStub = new WorkTypeStub("MAIN", 0);
        MAIN = workTypeStub;
        WorkTypeStub workTypeStub2 = new WorkTypeStub("BACKGROUND", 1);
        BACKGROUND = workTypeStub2;
        WorkTypeStub workTypeStub3 = new WorkTypeStub("SPARSE", 2);
        SPARSE = workTypeStub3;
        WorkTypeStub workTypeStub4 = new WorkTypeStub("BOOT_FINISH", 3);
        BOOT_FINISH = workTypeStub4;
        WorkTypeStub workTypeStub5 = new WorkTypeStub("IDLE", 4);
        IDLE = workTypeStub5;
        WorkTypeStub[] workTypeStubArr = {workTypeStub, workTypeStub2, workTypeStub3, workTypeStub4, workTypeStub5};
        $VALUES = workTypeStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(workTypeStubArr);
    }

    public static WorkTypeStub valueOf(String str) {
        return (WorkTypeStub) Enum.valueOf(WorkTypeStub.class, str);
    }

    public WorkTypeStub(String str, int i) {
    }
}
