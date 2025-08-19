package com.bytedance.android.live.effect.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class EffectDataFetchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectDataFetchType[] $VALUES;
    public static final EffectDataFetchType FetchAll;
    public static final EffectDataFetchType FetchByCategory;
    public final int code;

    public static EnumEntries<EffectDataFetchType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static EffectDataFetchType[] values() {
        return (EffectDataFetchType[]) $VALUES.clone();
    }

    static {
        EffectDataFetchType effectDataFetchType = new EffectDataFetchType("FetchAll", 0, 0);
        FetchAll = effectDataFetchType;
        EffectDataFetchType effectDataFetchType2 = new EffectDataFetchType("FetchByCategory", 1, 1);
        FetchByCategory = effectDataFetchType2;
        EffectDataFetchType[] effectDataFetchTypeArr = {effectDataFetchType, effectDataFetchType2};
        $VALUES = effectDataFetchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectDataFetchTypeArr);
    }

    public static EffectDataFetchType valueOf(String str) {
        return (EffectDataFetchType) Enum.valueOf(EffectDataFetchType.class, str);
    }

    public EffectDataFetchType(String str, int i, int i2) {
        this.code = i2;
    }
}
