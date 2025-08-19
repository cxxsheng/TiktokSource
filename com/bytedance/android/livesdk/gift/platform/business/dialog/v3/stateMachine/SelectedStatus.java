package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class SelectedStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectedStatus[] $VALUES;
    public static final SelectedStatus IDLE = new SelectedStatus("IDLE", 0);
    public static final SelectedStatus CLICK = new SelectedStatus("CLICK", 1);
    public static final SelectedStatus GROUP = new SelectedStatus("GROUP", 2);
    public static final SelectedStatus LOCATE = new SelectedStatus("LOCATE", 3);
    public static final SelectedStatus SERIES_CARD = new SelectedStatus("SERIES_CARD", 4);

    public static final /* synthetic */ SelectedStatus[] $values() {
        return new SelectedStatus[]{IDLE, CLICK, GROUP, LOCATE, SERIES_CARD};
    }

    public static EnumEntries<SelectedStatus> getEntries() {
        return $ENTRIES;
    }

    public static SelectedStatus[] values() {
        return (SelectedStatus[]) $VALUES.clone();
    }

    static {
        SelectedStatus[] selectedStatusArr$values = $values();
        $VALUES = selectedStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(selectedStatusArr$values);
    }

    public static SelectedStatus valueOf(String str) {
        return (SelectedStatus) Enum.valueOf(SelectedStatus.class, str);
    }

    public SelectedStatus(String str, int i) {
    }
}
