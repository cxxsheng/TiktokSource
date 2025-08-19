package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EXGaugeLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EXGaugeLevel[] $VALUES;
    public static final EXGaugeLevel HEATED;
    public static final EXGaugeLevel INNATE;
    public static final EXGaugeLevel OVERHEATED;
    public final int value;

    public static EnumEntries<EXGaugeLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EXGaugeLevel[] values() {
        return (EXGaugeLevel[]) $VALUES.clone();
    }

    static {
        EXGaugeLevel eXGaugeLevel = new EXGaugeLevel("INNATE", 0, 0);
        INNATE = eXGaugeLevel;
        EXGaugeLevel eXGaugeLevel2 = new EXGaugeLevel("HEATED", 1, 1);
        HEATED = eXGaugeLevel2;
        EXGaugeLevel eXGaugeLevel3 = new EXGaugeLevel("OVERHEATED", 2, 2);
        OVERHEATED = eXGaugeLevel3;
        EXGaugeLevel[] eXGaugeLevelArr = {eXGaugeLevel, eXGaugeLevel2, eXGaugeLevel3};
        $VALUES = eXGaugeLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eXGaugeLevelArr);
    }

    public static EXGaugeLevel valueOf(String str) {
        return (EXGaugeLevel) Enum.valueOf(EXGaugeLevel.class, str);
    }

    public EXGaugeLevel(String str, int i, int i2) {
        this.value = i2;
    }
}
