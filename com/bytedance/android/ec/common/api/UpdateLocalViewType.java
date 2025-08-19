package com.bytedance.android.ec.common.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class UpdateLocalViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateLocalViewType[] $VALUES;
    public static final UpdateLocalViewType UPDATE_ALL = new UpdateLocalViewType("UPDATE_ALL", 0);
    public static final UpdateLocalViewType UPDATE_PRICE_INFO = new UpdateLocalViewType("UPDATE_PRICE_INFO", 1);
    public static final UpdateLocalViewType VIEW_RECYCLED = new UpdateLocalViewType("VIEW_RECYCLED", 2);
    public static final UpdateLocalViewType HOT_ATMOSPHERE = new UpdateLocalViewType("HOT_ATMOSPHERE", 3);
    public static final UpdateLocalViewType UPDATE_EXPOSE = new UpdateLocalViewType("UPDATE_EXPOSE", 4);
    public static final UpdateLocalViewType UPDATE_BUTTON_INFO = new UpdateLocalViewType("UPDATE_BUTTON_INFO", 5);

    public static final /* synthetic */ UpdateLocalViewType[] $values() {
        return new UpdateLocalViewType[]{UPDATE_ALL, UPDATE_PRICE_INFO, VIEW_RECYCLED, HOT_ATMOSPHERE, UPDATE_EXPOSE, UPDATE_BUTTON_INFO};
    }

    public static EnumEntries<UpdateLocalViewType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateLocalViewType[] values() {
        return (UpdateLocalViewType[]) $VALUES.clone();
    }

    static {
        UpdateLocalViewType[] updateLocalViewTypeArr$values = $values();
        $VALUES = updateLocalViewTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(updateLocalViewTypeArr$values);
    }

    public static UpdateLocalViewType valueOf(String str) {
        return (UpdateLocalViewType) Enum.valueOf(UpdateLocalViewType.class, str);
    }

    public UpdateLocalViewType(String str, int i) {
    }
}
