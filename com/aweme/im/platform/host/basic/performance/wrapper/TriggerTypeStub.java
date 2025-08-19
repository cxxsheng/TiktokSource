package com.aweme.im.platform.host.basic.performance.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class TriggerTypeStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerTypeStub[] $VALUES;
    public static final TriggerTypeStub TASK_BOOT_FINISH;
    public static final TriggerTypeStub TASK_IDLE;

    public static EnumEntries<TriggerTypeStub> getEntries() {
        return $ENTRIES;
    }

    public static TriggerTypeStub[] values() {
        return (TriggerTypeStub[]) $VALUES.clone();
    }

    static {
        TriggerTypeStub triggerTypeStub = new TriggerTypeStub("TASK_BOOT_FINISH", 0);
        TASK_BOOT_FINISH = triggerTypeStub;
        TriggerTypeStub triggerTypeStub2 = new TriggerTypeStub("TASK_IDLE", 1);
        TASK_IDLE = triggerTypeStub2;
        TriggerTypeStub[] triggerTypeStubArr = {triggerTypeStub, triggerTypeStub2};
        $VALUES = triggerTypeStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeStubArr);
    }

    public static TriggerTypeStub valueOf(String str) {
        return (TriggerTypeStub) Enum.valueOf(TriggerTypeStub.class, str);
    }

    public TriggerTypeStub(String str, int i) {
    }
}
