package com.bytedance.android.ec.window.base.product.holder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowLayoutTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowLayoutTypes[] $VALUES;
    public static final WindowLayoutTypes RECYCLER_VIEW_ITEM_DOUBLE;
    public static final WindowLayoutTypes RECYCLER_VIEW_ITEM_SINGLE;
    public final int type;

    public static EnumEntries<WindowLayoutTypes> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowLayoutTypes[] values() {
        return (WindowLayoutTypes[]) $VALUES.clone();
    }

    static {
        WindowLayoutTypes windowLayoutTypes = new WindowLayoutTypes("RECYCLER_VIEW_ITEM_SINGLE", 0, 0);
        RECYCLER_VIEW_ITEM_SINGLE = windowLayoutTypes;
        WindowLayoutTypes windowLayoutTypes2 = new WindowLayoutTypes("RECYCLER_VIEW_ITEM_DOUBLE", 1, 1);
        RECYCLER_VIEW_ITEM_DOUBLE = windowLayoutTypes2;
        WindowLayoutTypes[] windowLayoutTypesArr = {windowLayoutTypes, windowLayoutTypes2};
        $VALUES = windowLayoutTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowLayoutTypesArr);
    }

    public static WindowLayoutTypes valueOf(String str) {
        return (WindowLayoutTypes) Enum.valueOf(WindowLayoutTypes.class, str);
    }

    public WindowLayoutTypes(String str, int i, int i2) {
        this.type = i2;
    }
}
