package com.bytedance.android.live.liveinteract.revenuebase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PaidWidgetType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaidWidgetType[] $VALUES;
    public static final PaidWidgetType AUDIO;
    public static final PaidWidgetType INTERACT;
    public static final PaidWidgetType VIDEO;

    public static EnumEntries<PaidWidgetType> getEntries() {
        return $ENTRIES;
    }

    public static PaidWidgetType[] values() {
        return (PaidWidgetType[]) $VALUES.clone();
    }

    static {
        PaidWidgetType paidWidgetType = new PaidWidgetType("INTERACT", 0);
        INTERACT = paidWidgetType;
        PaidWidgetType paidWidgetType2 = new PaidWidgetType("VIDEO", 1);
        VIDEO = paidWidgetType2;
        PaidWidgetType paidWidgetType3 = new PaidWidgetType("AUDIO", 2);
        AUDIO = paidWidgetType3;
        PaidWidgetType[] paidWidgetTypeArr = {paidWidgetType, paidWidgetType2, paidWidgetType3};
        $VALUES = paidWidgetTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paidWidgetTypeArr);
    }

    public static PaidWidgetType valueOf(String str) {
        return (PaidWidgetType) Enum.valueOf(PaidWidgetType.class, str);
    }

    public PaidWidgetType(String str, int i) {
    }
}
