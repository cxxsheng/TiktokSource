package com.bytedance.android.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveDynamicPageFetchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveDynamicPageFetchType[] $VALUES;
    public static final LiveDynamicPageFetchType ALL;
    public static final LiveDynamicPageFetchType DYNAMIC_SHOW;
    public static final LiveDynamicPageFetchType FANS;
    public final long value;

    public static EnumEntries<LiveDynamicPageFetchType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static LiveDynamicPageFetchType[] values() {
        return (LiveDynamicPageFetchType[]) $VALUES.clone();
    }

    static {
        LiveDynamicPageFetchType liveDynamicPageFetchType = new LiveDynamicPageFetchType("DYNAMIC_SHOW", 0, 0L);
        DYNAMIC_SHOW = liveDynamicPageFetchType;
        LiveDynamicPageFetchType liveDynamicPageFetchType2 = new LiveDynamicPageFetchType("FANS", 1, 1L);
        FANS = liveDynamicPageFetchType2;
        LiveDynamicPageFetchType liveDynamicPageFetchType3 = new LiveDynamicPageFetchType("ALL", 2, 2L);
        ALL = liveDynamicPageFetchType3;
        LiveDynamicPageFetchType[] liveDynamicPageFetchTypeArr = {liveDynamicPageFetchType, liveDynamicPageFetchType2, liveDynamicPageFetchType3};
        $VALUES = liveDynamicPageFetchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveDynamicPageFetchTypeArr);
    }

    public static LiveDynamicPageFetchType valueOf(String str) {
        return (LiveDynamicPageFetchType) Enum.valueOf(LiveDynamicPageFetchType.class, str);
    }

    public LiveDynamicPageFetchType(String str, int i, long j) {
        this.value = j;
    }
}
