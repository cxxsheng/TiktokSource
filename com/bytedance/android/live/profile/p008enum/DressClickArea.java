package com.bytedance.android.live.profile.p008enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class DressClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DressClickArea[] $VALUES;
    public static final DressClickArea BorderLeft;
    public static final DressClickArea BorderRight;
    public static final DressClickArea Panel;

    public static EnumEntries<DressClickArea> getEntries() {
        return $ENTRIES;
    }

    public static DressClickArea[] values() {
        return (DressClickArea[]) $VALUES.clone();
    }

    static {
        DressClickArea dressClickArea = new DressClickArea("BorderRight", 0);
        BorderRight = dressClickArea;
        DressClickArea dressClickArea2 = new DressClickArea("BorderLeft", 1);
        BorderLeft = dressClickArea2;
        DressClickArea dressClickArea3 = new DressClickArea("Panel", 2);
        Panel = dressClickArea3;
        DressClickArea[] dressClickAreaArr = {dressClickArea, dressClickArea2, dressClickArea3};
        $VALUES = dressClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dressClickAreaArr);
    }

    public static DressClickArea valueOf(String str) {
        return (DressClickArea) Enum.valueOf(DressClickArea.class, str);
    }

    public DressClickArea(String str, int i) {
    }
}
