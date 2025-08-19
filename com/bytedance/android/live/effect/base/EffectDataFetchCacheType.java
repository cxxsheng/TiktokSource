package com.bytedance.android.live.effect.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class EffectDataFetchCacheType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectDataFetchCacheType[] $VALUES;
    public static final EffectDataFetchCacheType HitEPCache;
    public static final EffectDataFetchCacheType HitLiveCache;
    public static final EffectDataFetchCacheType NoCache;
    public final int code;

    public static EnumEntries<EffectDataFetchCacheType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static EffectDataFetchCacheType[] values() {
        return (EffectDataFetchCacheType[]) $VALUES.clone();
    }

    static {
        EffectDataFetchCacheType effectDataFetchCacheType = new EffectDataFetchCacheType("NoCache", 0, 0);
        NoCache = effectDataFetchCacheType;
        EffectDataFetchCacheType effectDataFetchCacheType2 = new EffectDataFetchCacheType("HitLiveCache", 1, 1);
        HitLiveCache = effectDataFetchCacheType2;
        EffectDataFetchCacheType effectDataFetchCacheType3 = new EffectDataFetchCacheType("HitEPCache", 2, 2);
        HitEPCache = effectDataFetchCacheType3;
        EffectDataFetchCacheType[] effectDataFetchCacheTypeArr = {effectDataFetchCacheType, effectDataFetchCacheType2, effectDataFetchCacheType3};
        $VALUES = effectDataFetchCacheTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectDataFetchCacheTypeArr);
    }

    public static EffectDataFetchCacheType valueOf(String str) {
        return (EffectDataFetchCacheType) Enum.valueOf(EffectDataFetchCacheType.class, str);
    }

    public EffectDataFetchCacheType(String str, int i, int i2) {
        this.code = i2;
    }
}
