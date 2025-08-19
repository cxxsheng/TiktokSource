package com.bd.im.model.group.collect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CollectAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectAction[] $VALUES;
    public static final CollectAction ADD;
    public static final CollectAction DELETE;

    public static EnumEntries<CollectAction> getEntries() {
        return $ENTRIES;
    }

    public static CollectAction[] values() {
        return (CollectAction[]) $VALUES.clone();
    }

    static {
        CollectAction collectAction = new CollectAction("ADD", 0);
        ADD = collectAction;
        CollectAction collectAction2 = new CollectAction("DELETE", 1);
        DELETE = collectAction2;
        CollectAction[] collectActionArr = {collectAction, collectAction2};
        $VALUES = collectActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectActionArr);
    }

    public static CollectAction valueOf(String str) {
        return (CollectAction) Enum.valueOf(CollectAction.class, str);
    }

    public CollectAction(String str, int i) {
    }
}
