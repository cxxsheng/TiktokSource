package com.bytedance.android.live.ktv.common.karaokestation.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SecondLevelTabViewSelectedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SecondLevelTabViewSelectedType[] $VALUES;
    public static final SecondLevelTabViewSelectedType CLICK;
    public static final SecondLevelTabViewSelectedType Default;
    public static final SecondLevelTabViewSelectedType SLIDE;
    public final int value;

    public static EnumEntries<SecondLevelTabViewSelectedType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SecondLevelTabViewSelectedType[] values() {
        return (SecondLevelTabViewSelectedType[]) $VALUES.clone();
    }

    static {
        SecondLevelTabViewSelectedType secondLevelTabViewSelectedType = new SecondLevelTabViewSelectedType("Default", 0, 0);
        Default = secondLevelTabViewSelectedType;
        SecondLevelTabViewSelectedType secondLevelTabViewSelectedType2 = new SecondLevelTabViewSelectedType("CLICK", 1, 1);
        CLICK = secondLevelTabViewSelectedType2;
        SecondLevelTabViewSelectedType secondLevelTabViewSelectedType3 = new SecondLevelTabViewSelectedType("SLIDE", 2, 2);
        SLIDE = secondLevelTabViewSelectedType3;
        SecondLevelTabViewSelectedType[] secondLevelTabViewSelectedTypeArr = {secondLevelTabViewSelectedType, secondLevelTabViewSelectedType2, secondLevelTabViewSelectedType3};
        $VALUES = secondLevelTabViewSelectedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(secondLevelTabViewSelectedTypeArr);
    }

    public static SecondLevelTabViewSelectedType valueOf(String str) {
        return (SecondLevelTabViewSelectedType) Enum.valueOf(SecondLevelTabViewSelectedType.class, str);
    }

    public SecondLevelTabViewSelectedType(String str, int i, int i2) {
        this.value = i2;
    }
}
