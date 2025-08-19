package com.bytedance.android.live.revlink.impl.multianchor.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class UILayout {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UILayout[] $VALUES;
    public static final UILayout Enlarge;
    public static final UILayout FULL;
    public static final UILayout FULL_RECORD;
    public static final UILayout Normal;

    public static EnumEntries<UILayout> getEntries() {
        return $ENTRIES;
    }

    public static UILayout[] values() {
        return (UILayout[]) $VALUES.clone();
    }

    static {
        UILayout uILayout = new UILayout("Normal", 0);
        Normal = uILayout;
        UILayout uILayout2 = new UILayout("Enlarge", 1);
        Enlarge = uILayout2;
        UILayout uILayout3 = new UILayout("FULL", 2);
        FULL = uILayout3;
        UILayout uILayout4 = new UILayout("FULL_RECORD", 3);
        FULL_RECORD = uILayout4;
        UILayout[] uILayoutArr = {uILayout, uILayout2, uILayout3, uILayout4};
        $VALUES = uILayoutArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uILayoutArr);
    }

    public static UILayout valueOf(String str) {
        return (UILayout) Enum.valueOf(UILayout.class, str);
    }

    public UILayout(String str, int i) {
    }
}
