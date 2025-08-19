package com.bytedance.android.livesdk.gift.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ExtraEffectDisplayFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExtraEffectDisplayFrom[] $VALUES;
    public static final ExtraEffectDisplayFrom DisplayFormDefault;
    public static final ExtraEffectDisplayFrom DisplayFormParalell;
    public static final ExtraEffectDisplayFrom DisplayFormSequential;
    public final int value;

    public static EnumEntries<ExtraEffectDisplayFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExtraEffectDisplayFrom[] values() {
        return (ExtraEffectDisplayFrom[]) $VALUES.clone();
    }

    static {
        ExtraEffectDisplayFrom extraEffectDisplayFrom = new ExtraEffectDisplayFrom("DisplayFormDefault", 0, 0);
        DisplayFormDefault = extraEffectDisplayFrom;
        ExtraEffectDisplayFrom extraEffectDisplayFrom2 = new ExtraEffectDisplayFrom("DisplayFormSequential", 1, 1);
        DisplayFormSequential = extraEffectDisplayFrom2;
        ExtraEffectDisplayFrom extraEffectDisplayFrom3 = new ExtraEffectDisplayFrom("DisplayFormParalell", 2, 2);
        DisplayFormParalell = extraEffectDisplayFrom3;
        ExtraEffectDisplayFrom[] extraEffectDisplayFromArr = {extraEffectDisplayFrom, extraEffectDisplayFrom2, extraEffectDisplayFrom3};
        $VALUES = extraEffectDisplayFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(extraEffectDisplayFromArr);
    }

    public static ExtraEffectDisplayFrom valueOf(String str) {
        return (ExtraEffectDisplayFrom) Enum.valueOf(ExtraEffectDisplayFrom.class, str);
    }

    public ExtraEffectDisplayFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
