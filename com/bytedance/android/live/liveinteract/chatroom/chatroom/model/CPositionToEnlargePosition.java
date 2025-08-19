package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class CPositionToEnlargePosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CPositionToEnlargePosition[] $VALUES;
    public static final CPositionToEnlargePosition Default;
    public static final CPositionToEnlargePosition Left;
    public static final CPositionToEnlargePosition Right;
    public final long value;

    public static EnumEntries<CPositionToEnlargePosition> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static CPositionToEnlargePosition[] values() {
        return (CPositionToEnlargePosition[]) $VALUES.clone();
    }

    static {
        CPositionToEnlargePosition cPositionToEnlargePosition = new CPositionToEnlargePosition("Default", 0, 0L);
        Default = cPositionToEnlargePosition;
        CPositionToEnlargePosition cPositionToEnlargePosition2 = new CPositionToEnlargePosition("Left", 1, 0L);
        Left = cPositionToEnlargePosition2;
        CPositionToEnlargePosition cPositionToEnlargePosition3 = new CPositionToEnlargePosition("Right", 2, 1L);
        Right = cPositionToEnlargePosition3;
        CPositionToEnlargePosition[] cPositionToEnlargePositionArr = {cPositionToEnlargePosition, cPositionToEnlargePosition2, cPositionToEnlargePosition3};
        $VALUES = cPositionToEnlargePositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cPositionToEnlargePositionArr);
    }

    public static CPositionToEnlargePosition valueOf(String str) {
        return (CPositionToEnlargePosition) Enum.valueOf(CPositionToEnlargePosition.class, str);
    }

    public CPositionToEnlargePosition(String str, int i, long j) {
        this.value = j;
    }
}
