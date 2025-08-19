package com.bytedance.android.live.broadcast.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class StartLiveStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StartLiveStyle[] $VALUES;
    public static final StartLiveStyle CLASSICAL;
    public static final StartLiveStyle STYLE1;
    public static final StartLiveStyle STYLE2;

    public static EnumEntries<StartLiveStyle> getEntries() {
        return $ENTRIES;
    }

    public static StartLiveStyle[] values() {
        return (StartLiveStyle[]) $VALUES.clone();
    }

    static {
        StartLiveStyle startLiveStyle = new StartLiveStyle("CLASSICAL", 0);
        CLASSICAL = startLiveStyle;
        StartLiveStyle startLiveStyle2 = new StartLiveStyle("STYLE1", 1);
        STYLE1 = startLiveStyle2;
        StartLiveStyle startLiveStyle3 = new StartLiveStyle("STYLE2", 2);
        STYLE2 = startLiveStyle3;
        StartLiveStyle[] startLiveStyleArr = {startLiveStyle, startLiveStyle2, startLiveStyle3};
        $VALUES = startLiveStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(startLiveStyleArr);
    }

    public static StartLiveStyle valueOf(String str) {
        return (StartLiveStyle) Enum.valueOf(StartLiveStyle.class, str);
    }

    public StartLiveStyle(String str, int i) {
    }
}
