package com.bd.im.model.group.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DisplayTagCategory {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayTagCategory[] $VALUES;
    public static final DisplayTagCategory ACTIVE_INFO_ITEM;
    public static final DisplayTagCategory ACTIVITY_ITEM;
    public static final DisplayTagCategory CUSTOMIZED_ITEM;
    public static final DisplayTagCategory FANS_AND_SUBSCRIBE_ITEM;
    public final String category;

    public static EnumEntries<DisplayTagCategory> getEntries() {
        return $ENTRIES;
    }

    public final String getCategory() {
        return this.category;
    }

    public static DisplayTagCategory[] values() {
        return (DisplayTagCategory[]) $VALUES.clone();
    }

    static {
        DisplayTagCategory displayTagCategory = new DisplayTagCategory("ACTIVE_INFO_ITEM", 0, "active_info_item");
        ACTIVE_INFO_ITEM = displayTagCategory;
        DisplayTagCategory displayTagCategory2 = new DisplayTagCategory("FANS_AND_SUBSCRIBE_ITEM", 1, "fans_and_subscribe_item");
        FANS_AND_SUBSCRIBE_ITEM = displayTagCategory2;
        DisplayTagCategory displayTagCategory3 = new DisplayTagCategory("ACTIVITY_ITEM", 2, "activity_item");
        ACTIVITY_ITEM = displayTagCategory3;
        DisplayTagCategory displayTagCategory4 = new DisplayTagCategory("CUSTOMIZED_ITEM", 3, "customized_item");
        CUSTOMIZED_ITEM = displayTagCategory4;
        DisplayTagCategory[] displayTagCategoryArr = {displayTagCategory, displayTagCategory2, displayTagCategory3, displayTagCategory4};
        $VALUES = displayTagCategoryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayTagCategoryArr);
    }

    public static DisplayTagCategory valueOf(String str) {
        return (DisplayTagCategory) Enum.valueOf(DisplayTagCategory.class, str);
    }

    public DisplayTagCategory(String str, int i, String str2) {
        this.category = str2;
    }
}
