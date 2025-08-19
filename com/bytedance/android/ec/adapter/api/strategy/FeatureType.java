package com.bytedance.android.ec.adapter.api.strategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class FeatureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeatureType[] $VALUES;
    public static final FeatureType DYNAMIC;
    public static final FeatureType DYNAMIC_MONITOR;
    public static final FeatureType MONITOR;
    public static final FeatureType STATIC;

    public static EnumEntries<FeatureType> getEntries() {
        return $ENTRIES;
    }

    public static FeatureType[] values() {
        return (FeatureType[]) $VALUES.clone();
    }

    static {
        FeatureType featureType = new FeatureType("STATIC", 0);
        STATIC = featureType;
        FeatureType featureType2 = new FeatureType("DYNAMIC", 1);
        DYNAMIC = featureType2;
        FeatureType featureType3 = new FeatureType("MONITOR", 2);
        MONITOR = featureType3;
        FeatureType featureType4 = new FeatureType("DYNAMIC_MONITOR", 3);
        DYNAMIC_MONITOR = featureType4;
        FeatureType[] featureTypeArr = {featureType, featureType2, featureType3, featureType4};
        $VALUES = featureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(featureTypeArr);
    }

    public static FeatureType valueOf(String str) {
        return (FeatureType) Enum.valueOf(FeatureType.class, str);
    }

    public FeatureType(String str, int i) {
    }
}
