package com.bytedance.android.live.base.model.longpresspanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LiveLongPressItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveLongPressItemType[] $VALUES;
    public static final LiveLongPressItemType NORMAL;
    public final int value = 1;

    public static EnumEntries<LiveLongPressItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LiveLongPressItemType[] values() {
        return (LiveLongPressItemType[]) $VALUES.clone();
    }

    static {
        LiveLongPressItemType liveLongPressItemType = new LiveLongPressItemType();
        NORMAL = liveLongPressItemType;
        LiveLongPressItemType[] liveLongPressItemTypeArr = {liveLongPressItemType};
        $VALUES = liveLongPressItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveLongPressItemTypeArr);
    }

    public static LiveLongPressItemType valueOf(String str) {
        return (LiveLongPressItemType) Enum.valueOf(LiveLongPressItemType.class, str);
    }
}
