package com.bytedance.android.live.profile.ui.util;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class DressType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DressType[] $VALUES;
    public static final DressType Border9Png;
    public static final DressType BorderEnterWebp;
    public static final DressType BorderLoopWebp;
    public static final DressType BorderPng;
    public static final DressType MainButton9Png;
    public static final DressType MainButtonWebp;
    public static final DressType PanelBgPng;
    public static final DressType PanelEnterWebp;
    public static final DressType PanelExitWebp;
    public static final DressType PanelLoopWebp;

    @Deprecated(message = "此装扮坑位和代码已删除")
    public static final DressType PanelRightBgPng;
    public static final DressType ParallaxAsset;

    public static EnumEntries<DressType> getEntries() {
        return $ENTRIES;
    }

    public static DressType[] values() {
        return (DressType[]) $VALUES.clone();
    }

    static {
        DressType dressType = new DressType("PanelBgPng", 0);
        PanelBgPng = dressType;
        DressType dressType2 = new DressType("PanelEnterWebp", 1);
        PanelEnterWebp = dressType2;
        DressType dressType3 = new DressType("PanelLoopWebp", 2);
        PanelLoopWebp = dressType3;
        DressType dressType4 = new DressType("Border9Png", 3);
        Border9Png = dressType4;
        DressType dressType5 = new DressType("BorderEnterWebp", 4);
        BorderEnterWebp = dressType5;
        DressType dressType6 = new DressType("BorderLoopWebp", 5);
        BorderLoopWebp = dressType6;
        DressType dressType7 = new DressType("BorderPng", 6);
        BorderPng = dressType7;
        DressType dressType8 = new DressType("PanelRightBgPng", 7);
        PanelRightBgPng = dressType8;
        DressType dressType9 = new DressType("PanelExitWebp", 8);
        PanelExitWebp = dressType9;
        DressType dressType10 = new DressType("MainButton9Png", 9);
        MainButton9Png = dressType10;
        DressType dressType11 = new DressType("MainButtonWebp", 10);
        MainButtonWebp = dressType11;
        DressType dressType12 = new DressType("ParallaxAsset", 11);
        ParallaxAsset = dressType12;
        DressType[] dressTypeArr = {dressType, dressType2, dressType3, dressType4, dressType5, dressType6, dressType7, dressType8, dressType9, dressType10, dressType11, dressType12};
        $VALUES = dressTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dressTypeArr);
    }

    public static DressType valueOf(String str) {
        return (DressType) Enum.valueOf(DressType.class, str);
    }

    public DressType(String str, int i) {
    }
}
