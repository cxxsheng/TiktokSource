package com.bytedance.android.livesdk.gift.platform.business.pkTray;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TrayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrayStatus[] $VALUES;
    public static final TrayStatus Busy;
    public static final TrayStatus Idle;

    public static EnumEntries<TrayStatus> getEntries() {
        return $ENTRIES;
    }

    public static TrayStatus[] values() {
        return (TrayStatus[]) $VALUES.clone();
    }

    static {
        TrayStatus trayStatus = new TrayStatus("Idle", 0);
        Idle = trayStatus;
        TrayStatus trayStatus2 = new TrayStatus("Busy", 1);
        Busy = trayStatus2;
        TrayStatus[] trayStatusArr = {trayStatus, trayStatus2};
        $VALUES = trayStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trayStatusArr);
    }

    public static TrayStatus valueOf(String str) {
        return (TrayStatus) Enum.valueOf(TrayStatus.class, str);
    }

    public TrayStatus(String str, int i) {
    }
}
