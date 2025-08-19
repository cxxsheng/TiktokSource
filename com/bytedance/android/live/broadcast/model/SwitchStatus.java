package com.bytedance.android.live.broadcast.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class SwitchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SwitchStatus[] $VALUES;
    public static final SwitchStatus Close;
    public static final SwitchStatus Open;

    public static EnumEntries<SwitchStatus> getEntries() {
        return $ENTRIES;
    }

    public static SwitchStatus[] values() {
        return (SwitchStatus[]) $VALUES.clone();
    }

    static {
        SwitchStatus switchStatus = new SwitchStatus("Open", 0);
        Open = switchStatus;
        SwitchStatus switchStatus2 = new SwitchStatus("Close", 1);
        Close = switchStatus2;
        SwitchStatus[] switchStatusArr = {switchStatus, switchStatus2};
        $VALUES = switchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(switchStatusArr);
    }

    public static SwitchStatus valueOf(String str) {
        return (SwitchStatus) Enum.valueOf(SwitchStatus.class, str);
    }

    public SwitchStatus(String str, int i) {
    }
}
