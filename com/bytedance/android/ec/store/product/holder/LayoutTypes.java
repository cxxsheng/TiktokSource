package com.bytedance.android.ec.store.product.holder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class LayoutTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayoutTypes[] $VALUES;
    public static final LayoutTypes RECYCLER_VIEW_ITEM_CLOTHES_PREVIEW;
    public static final LayoutTypes RECYCLER_VIEW_ITEM_DOUBLE;
    public static final LayoutTypes RECYCLER_VIEW_ITEM_SINGLE;
    public final int type;

    public static EnumEntries<LayoutTypes> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LayoutTypes[] values() {
        return (LayoutTypes[]) $VALUES.clone();
    }

    static {
        LayoutTypes layoutTypes = new LayoutTypes("RECYCLER_VIEW_ITEM_SINGLE", 0, 0);
        RECYCLER_VIEW_ITEM_SINGLE = layoutTypes;
        LayoutTypes layoutTypes2 = new LayoutTypes("RECYCLER_VIEW_ITEM_DOUBLE", 1, 1);
        RECYCLER_VIEW_ITEM_DOUBLE = layoutTypes2;
        LayoutTypes layoutTypes3 = new LayoutTypes("RECYCLER_VIEW_ITEM_CLOTHES_PREVIEW", 2, 2);
        RECYCLER_VIEW_ITEM_CLOTHES_PREVIEW = layoutTypes3;
        LayoutTypes[] layoutTypesArr = {layoutTypes, layoutTypes2, layoutTypes3};
        $VALUES = layoutTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layoutTypesArr);
    }

    public static LayoutTypes valueOf(String str) {
        return (LayoutTypes) Enum.valueOf(LayoutTypes.class, str);
    }

    public LayoutTypes(String str, int i, int i2) {
        this.type = i2;
    }
}
