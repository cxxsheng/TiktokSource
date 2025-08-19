package com.bytedance.android.gamecp.base.gamedetail;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ItemViewLayoutStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemViewLayoutStyle[] $VALUES;
    public static final ItemViewLayoutStyle InRowSingleButton;
    public static final ItemViewLayoutStyle InRowTwoButton;
    public static final ItemViewLayoutStyle Normal;
    public static final ItemViewLayoutStyle TwoButtonLayout;

    public static EnumEntries<ItemViewLayoutStyle> getEntries() {
        return $ENTRIES;
    }

    public static ItemViewLayoutStyle[] values() {
        return (ItemViewLayoutStyle[]) $VALUES.clone();
    }

    static {
        ItemViewLayoutStyle itemViewLayoutStyle = new ItemViewLayoutStyle("Normal", 0);
        Normal = itemViewLayoutStyle;
        ItemViewLayoutStyle itemViewLayoutStyle2 = new ItemViewLayoutStyle("TwoButtonLayout", 1);
        TwoButtonLayout = itemViewLayoutStyle2;
        ItemViewLayoutStyle itemViewLayoutStyle3 = new ItemViewLayoutStyle("InRowSingleButton", 2);
        InRowSingleButton = itemViewLayoutStyle3;
        ItemViewLayoutStyle itemViewLayoutStyle4 = new ItemViewLayoutStyle("InRowTwoButton", 3);
        InRowTwoButton = itemViewLayoutStyle4;
        ItemViewLayoutStyle[] itemViewLayoutStyleArr = {itemViewLayoutStyle, itemViewLayoutStyle2, itemViewLayoutStyle3, itemViewLayoutStyle4};
        $VALUES = itemViewLayoutStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemViewLayoutStyleArr);
    }

    public static ItemViewLayoutStyle valueOf(String str) {
        return (ItemViewLayoutStyle) Enum.valueOf(ItemViewLayoutStyle.class, str);
    }

    public ItemViewLayoutStyle(String str, int i) {
    }
}
