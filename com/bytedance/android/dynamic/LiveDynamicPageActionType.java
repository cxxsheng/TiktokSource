package com.bytedance.android.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveDynamicPageActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveDynamicPageActionType[] $VALUES;
    public static final LiveDynamicPageActionType INIT;
    public static final LiveDynamicPageActionType LOAD_MORE;
    public static final LiveDynamicPageActionType REFRESH;
    public final long value;

    public static EnumEntries<LiveDynamicPageActionType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static LiveDynamicPageActionType[] values() {
        return (LiveDynamicPageActionType[]) $VALUES.clone();
    }

    static {
        LiveDynamicPageActionType liveDynamicPageActionType = new LiveDynamicPageActionType("INIT", 0, 0L);
        INIT = liveDynamicPageActionType;
        LiveDynamicPageActionType liveDynamicPageActionType2 = new LiveDynamicPageActionType("REFRESH", 1, 1L);
        REFRESH = liveDynamicPageActionType2;
        LiveDynamicPageActionType liveDynamicPageActionType3 = new LiveDynamicPageActionType("LOAD_MORE", 2, 2L);
        LOAD_MORE = liveDynamicPageActionType3;
        LiveDynamicPageActionType[] liveDynamicPageActionTypeArr = {liveDynamicPageActionType, liveDynamicPageActionType2, liveDynamicPageActionType3};
        $VALUES = liveDynamicPageActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveDynamicPageActionTypeArr);
    }

    public static LiveDynamicPageActionType valueOf(String str) {
        return (LiveDynamicPageActionType) Enum.valueOf(LiveDynamicPageActionType.class, str);
    }

    public LiveDynamicPageActionType(String str, int i, long j) {
        this.value = j;
    }
}
