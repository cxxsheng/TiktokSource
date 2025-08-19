package com.bytedance.android.live.xplay.basic.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class XplayBasicState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XplayBasicState[] $VALUES;
    public static final XplayBasicState Loaded;
    public static final XplayBasicState Loading;
    public static final XplayBasicState Running;
    public static final XplayBasicState Stopped;

    public static EnumEntries<XplayBasicState> getEntries() {
        return $ENTRIES;
    }

    public static XplayBasicState[] values() {
        return (XplayBasicState[]) $VALUES.clone();
    }

    static {
        XplayBasicState xplayBasicState = new XplayBasicState("Stopped", 0);
        Stopped = xplayBasicState;
        XplayBasicState xplayBasicState2 = new XplayBasicState("Loading", 1);
        Loading = xplayBasicState2;
        XplayBasicState xplayBasicState3 = new XplayBasicState("Loaded", 2);
        Loaded = xplayBasicState3;
        XplayBasicState xplayBasicState4 = new XplayBasicState("Running", 3);
        Running = xplayBasicState4;
        XplayBasicState[] xplayBasicStateArr = {xplayBasicState, xplayBasicState2, xplayBasicState3, xplayBasicState4};
        $VALUES = xplayBasicStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xplayBasicStateArr);
    }

    public static XplayBasicState valueOf(String str) {
        return (XplayBasicState) Enum.valueOf(XplayBasicState.class, str);
    }

    public XplayBasicState(String str, int i) {
    }
}
