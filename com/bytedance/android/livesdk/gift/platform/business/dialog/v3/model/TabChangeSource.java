package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TabChangeSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabChangeSource[] $VALUES;
    public static final TabChangeSource Click;
    public static final TabChangeSource Default;
    public static final TabChangeSource Slide;

    public static EnumEntries<TabChangeSource> getEntries() {
        return $ENTRIES;
    }

    public static TabChangeSource[] values() {
        return (TabChangeSource[]) $VALUES.clone();
    }

    static {
        TabChangeSource tabChangeSource = new TabChangeSource("Default", 0);
        Default = tabChangeSource;
        TabChangeSource tabChangeSource2 = new TabChangeSource("Click", 1);
        Click = tabChangeSource2;
        TabChangeSource tabChangeSource3 = new TabChangeSource("Slide", 2);
        Slide = tabChangeSource3;
        TabChangeSource[] tabChangeSourceArr = {tabChangeSource, tabChangeSource2, tabChangeSource3};
        $VALUES = tabChangeSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabChangeSourceArr);
    }

    public static TabChangeSource valueOf(String str) {
        return (TabChangeSource) Enum.valueOf(TabChangeSource.class, str);
    }

    public TabChangeSource(String str, int i) {
    }
}
