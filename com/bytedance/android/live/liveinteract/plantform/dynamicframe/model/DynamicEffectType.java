package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class DynamicEffectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicEffectType[] $VALUES;
    public static final DynamicEffectType ADD_COMPOSER_COEXISTLIST;
    public static final DynamicEffectType NONE;
    public static final DynamicEffectType REMOVE_LOKI_EFFECT;
    public static final DynamicEffectType SET_LOKI_EFFECT;

    public static EnumEntries<DynamicEffectType> getEntries() {
        return $ENTRIES;
    }

    public static DynamicEffectType[] values() {
        return (DynamicEffectType[]) $VALUES.clone();
    }

    static {
        DynamicEffectType dynamicEffectType = new DynamicEffectType("NONE", 0);
        NONE = dynamicEffectType;
        DynamicEffectType dynamicEffectType2 = new DynamicEffectType("ADD_COMPOSER_COEXISTLIST", 1);
        ADD_COMPOSER_COEXISTLIST = dynamicEffectType2;
        DynamicEffectType dynamicEffectType3 = new DynamicEffectType("SET_LOKI_EFFECT", 2);
        SET_LOKI_EFFECT = dynamicEffectType3;
        DynamicEffectType dynamicEffectType4 = new DynamicEffectType("REMOVE_LOKI_EFFECT", 3);
        REMOVE_LOKI_EFFECT = dynamicEffectType4;
        DynamicEffectType[] dynamicEffectTypeArr = {dynamicEffectType, dynamicEffectType2, dynamicEffectType3, dynamicEffectType4};
        $VALUES = dynamicEffectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicEffectTypeArr);
    }

    public static DynamicEffectType valueOf(String str) {
        return (DynamicEffectType) Enum.valueOf(DynamicEffectType.class, str);
    }

    public DynamicEffectType(String str, int i) {
    }
}
