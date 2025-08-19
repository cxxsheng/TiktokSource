package com.bytedance.android.livesdk.interactivity.api.degrade.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DegradeDimension {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DegradeDimension[] $VALUES;
    public static final DegradeDimension GLOBAL;
    public static final DegradeDimension ROOM;

    public static EnumEntries<DegradeDimension> getEntries() {
        return $ENTRIES;
    }

    public static DegradeDimension[] values() {
        return (DegradeDimension[]) $VALUES.clone();
    }

    static {
        DegradeDimension degradeDimension = new DegradeDimension("ROOM", 0);
        ROOM = degradeDimension;
        DegradeDimension degradeDimension2 = new DegradeDimension("GLOBAL", 1);
        GLOBAL = degradeDimension2;
        DegradeDimension[] degradeDimensionArr = {degradeDimension, degradeDimension2};
        $VALUES = degradeDimensionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(degradeDimensionArr);
    }

    public static DegradeDimension valueOf(String str) {
        return (DegradeDimension) Enum.valueOf(DegradeDimension.class, str);
    }

    public DegradeDimension(String str, int i) {
    }
}
