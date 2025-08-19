package com.bytedance.android.live.liveinteract.plantform.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class WaitingListSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WaitingListSource[] $VALUES;
    public static final WaitingListSource ANCHOR_PANEL;
    public static final WaitingListSource AUDIENCE_PANEL;
    public static final WaitingListSource UNKNOWN;

    public static EnumEntries<WaitingListSource> getEntries() {
        return $ENTRIES;
    }

    public static WaitingListSource[] values() {
        return (WaitingListSource[]) $VALUES.clone();
    }

    static {
        WaitingListSource waitingListSource = new WaitingListSource("UNKNOWN", 0);
        UNKNOWN = waitingListSource;
        WaitingListSource waitingListSource2 = new WaitingListSource("ANCHOR_PANEL", 1);
        ANCHOR_PANEL = waitingListSource2;
        WaitingListSource waitingListSource3 = new WaitingListSource("AUDIENCE_PANEL", 2);
        AUDIENCE_PANEL = waitingListSource3;
        WaitingListSource[] waitingListSourceArr = {waitingListSource, waitingListSource2, waitingListSource3};
        $VALUES = waitingListSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(waitingListSourceArr);
    }

    public static WaitingListSource valueOf(String str) {
        return (WaitingListSource) Enum.valueOf(WaitingListSource.class, str);
    }

    public WaitingListSource(String str, int i) {
    }
}
