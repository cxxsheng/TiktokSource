package com.bytedance.android.livesdk.interactivity.interactive.dialog.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Quarter {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Quarter[] $VALUES;
    public static final Quarter LEFT_BOTTOM;
    public static final Quarter LEFT_TOP;
    public static final Quarter RIGHT_BOTTOM;
    public static final Quarter RIGHT_TOP;

    public static EnumEntries<Quarter> getEntries() {
        return $ENTRIES;
    }

    public static Quarter[] values() {
        return (Quarter[]) $VALUES.clone();
    }

    static {
        Quarter quarter = new Quarter("LEFT_TOP", 0);
        LEFT_TOP = quarter;
        Quarter quarter2 = new Quarter("LEFT_BOTTOM", 1);
        LEFT_BOTTOM = quarter2;
        Quarter quarter3 = new Quarter("RIGHT_TOP", 2);
        RIGHT_TOP = quarter3;
        Quarter quarter4 = new Quarter("RIGHT_BOTTOM", 3);
        RIGHT_BOTTOM = quarter4;
        Quarter[] quarterArr = {quarter, quarter2, quarter3, quarter4};
        $VALUES = quarterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(quarterArr);
    }

    public static Quarter valueOf(String str) {
        return (Quarter) Enum.valueOf(Quarter.class, str);
    }

    public Quarter(String str, int i) {
    }
}
