package com.bytedance.android.live.revlink.link.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class UILayoutServerIndex {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UILayoutServerIndex[] $VALUES;
    public static final UILayoutServerIndex Focus;
    public static final UILayoutServerIndex Full;
    public static final UILayoutServerIndex Normal;

    public static EnumEntries<UILayoutServerIndex> getEntries() {
        return $ENTRIES;
    }

    public static UILayoutServerIndex[] values() {
        return (UILayoutServerIndex[]) $VALUES.clone();
    }

    static {
        UILayoutServerIndex uILayoutServerIndex = new UILayoutServerIndex("Normal", 0);
        Normal = uILayoutServerIndex;
        UILayoutServerIndex uILayoutServerIndex2 = new UILayoutServerIndex("Focus", 1);
        Focus = uILayoutServerIndex2;
        UILayoutServerIndex uILayoutServerIndex3 = new UILayoutServerIndex("Full", 2);
        Full = uILayoutServerIndex3;
        UILayoutServerIndex[] uILayoutServerIndexArr = {uILayoutServerIndex, uILayoutServerIndex2, uILayoutServerIndex3};
        $VALUES = uILayoutServerIndexArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uILayoutServerIndexArr);
    }

    public static UILayoutServerIndex valueOf(String str) {
        return (UILayoutServerIndex) Enum.valueOf(UILayoutServerIndex.class, str);
    }

    public UILayoutServerIndex(String str, int i) {
    }
}
