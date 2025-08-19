package com.bd.im.model.group.collect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CollectState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectState[] $VALUES;
    public static final CollectState HAS_COLLECTED;
    public static final CollectState NOT_COLLECTED;
    public static final CollectState NO_PERMISSION;

    public static EnumEntries<CollectState> getEntries() {
        return $ENTRIES;
    }

    public static CollectState[] values() {
        return (CollectState[]) $VALUES.clone();
    }

    static {
        CollectState collectState = new CollectState("NO_PERMISSION", 0);
        NO_PERMISSION = collectState;
        CollectState collectState2 = new CollectState("HAS_COLLECTED", 1);
        HAS_COLLECTED = collectState2;
        CollectState collectState3 = new CollectState("NOT_COLLECTED", 2);
        NOT_COLLECTED = collectState3;
        CollectState[] collectStateArr = {collectState, collectState2, collectState3};
        $VALUES = collectStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectStateArr);
    }

    public static CollectState valueOf(String str) {
        return (CollectState) Enum.valueOf(CollectState.class, str);
    }

    public CollectState(String str, int i) {
    }
}
