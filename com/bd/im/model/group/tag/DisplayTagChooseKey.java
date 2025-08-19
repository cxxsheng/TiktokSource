package com.bd.im.model.group.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DisplayTagChooseKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayTagChooseKey[] $VALUES;
    public static final DisplayTagChooseKey ACTIVE_INFO_ITEM;
    public final String key = "active_info_item";

    public static EnumEntries<DisplayTagChooseKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static DisplayTagChooseKey[] values() {
        return (DisplayTagChooseKey[]) $VALUES.clone();
    }

    static {
        DisplayTagChooseKey displayTagChooseKey = new DisplayTagChooseKey();
        ACTIVE_INFO_ITEM = displayTagChooseKey;
        DisplayTagChooseKey[] displayTagChooseKeyArr = {displayTagChooseKey};
        $VALUES = displayTagChooseKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayTagChooseKeyArr);
    }

    public static DisplayTagChooseKey valueOf(String str) {
        return (DisplayTagChooseKey) Enum.valueOf(DisplayTagChooseKey.class, str);
    }
}
