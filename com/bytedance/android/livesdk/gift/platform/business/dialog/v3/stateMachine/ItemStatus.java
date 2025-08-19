package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ItemStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemStatus[] $VALUES;
    public static final ItemStatus IDLE = new ItemStatus("IDLE", 0);
    public static final ItemStatus SELECTED = new ItemStatus("SELECTED", 1);
    public static final ItemStatus GONE = new ItemStatus("GONE", 2);

    public static final /* synthetic */ ItemStatus[] $values() {
        return new ItemStatus[]{IDLE, SELECTED, GONE};
    }

    public static EnumEntries<ItemStatus> getEntries() {
        return $ENTRIES;
    }

    public static ItemStatus[] values() {
        return (ItemStatus[]) $VALUES.clone();
    }

    static {
        ItemStatus[] itemStatusArr$values = $values();
        $VALUES = itemStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(itemStatusArr$values);
    }

    public static ItemStatus valueOf(String str) {
        return (ItemStatus) Enum.valueOf(ItemStatus.class, str);
    }

    public ItemStatus(String str, int i) {
    }
}
