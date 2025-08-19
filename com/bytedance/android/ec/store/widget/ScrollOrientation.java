package com.bytedance.android.ec.store.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ScrollOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollOrientation[] $VALUES;
    public static final ScrollOrientation BOTTOM_UP;
    public static final ScrollOrientation TOP_DOWN;

    public static EnumEntries<ScrollOrientation> getEntries() {
        return $ENTRIES;
    }

    public static ScrollOrientation[] values() {
        return (ScrollOrientation[]) $VALUES.clone();
    }

    static {
        ScrollOrientation scrollOrientation = new ScrollOrientation("BOTTOM_UP", 0);
        BOTTOM_UP = scrollOrientation;
        ScrollOrientation scrollOrientation2 = new ScrollOrientation("TOP_DOWN", 1);
        TOP_DOWN = scrollOrientation2;
        ScrollOrientation[] scrollOrientationArr = {scrollOrientation, scrollOrientation2};
        $VALUES = scrollOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollOrientationArr);
    }

    public static ScrollOrientation valueOf(String str) {
        return (ScrollOrientation) Enum.valueOf(ScrollOrientation.class, str);
    }

    public ScrollOrientation(String str, int i) {
    }
}
