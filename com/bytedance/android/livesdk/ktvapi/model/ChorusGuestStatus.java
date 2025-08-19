package com.bytedance.android.livesdk.ktvapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ChorusGuestStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChorusGuestStatus[] $VALUES;
    public static final ChorusGuestStatus STATUS_HOST;
    public static final ChorusGuestStatus STATUS_NORMAL;
    public static final ChorusGuestStatus STATUS_UNKNOWN;
    public final int value;

    public static EnumEntries<ChorusGuestStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChorusGuestStatus[] values() {
        return (ChorusGuestStatus[]) $VALUES.clone();
    }

    static {
        ChorusGuestStatus chorusGuestStatus = new ChorusGuestStatus("STATUS_UNKNOWN", 0, 0);
        STATUS_UNKNOWN = chorusGuestStatus;
        ChorusGuestStatus chorusGuestStatus2 = new ChorusGuestStatus("STATUS_NORMAL", 1, 1);
        STATUS_NORMAL = chorusGuestStatus2;
        ChorusGuestStatus chorusGuestStatus3 = new ChorusGuestStatus("STATUS_HOST", 2, 2);
        STATUS_HOST = chorusGuestStatus3;
        ChorusGuestStatus[] chorusGuestStatusArr = {chorusGuestStatus, chorusGuestStatus2, chorusGuestStatus3};
        $VALUES = chorusGuestStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chorusGuestStatusArr);
    }

    public static ChorusGuestStatus valueOf(String str) {
        return (ChorusGuestStatus) Enum.valueOf(ChorusGuestStatus.class, str);
    }

    public ChorusGuestStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
