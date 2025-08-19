package com.bytedance.android.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class TabItemKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabItemKey[] $VALUES;
    public static final TabItemKey Fans;
    public static final TabItemKey History;
    public static final TabItemKey None;
    public final long value;

    public static EnumEntries<TabItemKey> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static TabItemKey[] values() {
        return (TabItemKey[]) $VALUES.clone();
    }

    static {
        TabItemKey tabItemKey = new TabItemKey("None", 0, 0L);
        None = tabItemKey;
        TabItemKey tabItemKey2 = new TabItemKey("Fans", 1, 1L);
        Fans = tabItemKey2;
        TabItemKey tabItemKey3 = new TabItemKey("History", 2, 2L);
        History = tabItemKey3;
        TabItemKey[] tabItemKeyArr = {tabItemKey, tabItemKey2, tabItemKey3};
        $VALUES = tabItemKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabItemKeyArr);
    }

    public static TabItemKey valueOf(String str) {
        return (TabItemKey) Enum.valueOf(TabItemKey.class, str);
    }

    public TabItemKey(String str, int i, long j) {
        this.value = j;
    }
}
