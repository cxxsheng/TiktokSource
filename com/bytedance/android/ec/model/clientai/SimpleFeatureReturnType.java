package com.bytedance.android.ec.model.clientai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class SimpleFeatureReturnType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SimpleFeatureReturnType[] $VALUES;
    public static final SimpleFeatureReturnType RETURN_DICT;
    public static final SimpleFeatureReturnType RETURN_NUMERIC;
    public static final SimpleFeatureReturnType RETURN_SEQ;
    public static final SimpleFeatureReturnType RETURN_STRING;

    public static EnumEntries<SimpleFeatureReturnType> getEntries() {
        return $ENTRIES;
    }

    public static SimpleFeatureReturnType[] values() {
        return (SimpleFeatureReturnType[]) $VALUES.clone();
    }

    static {
        SimpleFeatureReturnType simpleFeatureReturnType = new SimpleFeatureReturnType("RETURN_NUMERIC", 0);
        RETURN_NUMERIC = simpleFeatureReturnType;
        SimpleFeatureReturnType simpleFeatureReturnType2 = new SimpleFeatureReturnType("RETURN_STRING", 1);
        RETURN_STRING = simpleFeatureReturnType2;
        SimpleFeatureReturnType simpleFeatureReturnType3 = new SimpleFeatureReturnType("RETURN_DICT", 2);
        RETURN_DICT = simpleFeatureReturnType3;
        SimpleFeatureReturnType simpleFeatureReturnType4 = new SimpleFeatureReturnType("RETURN_SEQ", 3);
        RETURN_SEQ = simpleFeatureReturnType4;
        SimpleFeatureReturnType[] simpleFeatureReturnTypeArr = {simpleFeatureReturnType, simpleFeatureReturnType2, simpleFeatureReturnType3, simpleFeatureReturnType4};
        $VALUES = simpleFeatureReturnTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(simpleFeatureReturnTypeArr);
    }

    public static SimpleFeatureReturnType valueOf(String str) {
        return (SimpleFeatureReturnType) Enum.valueOf(SimpleFeatureReturnType.class, str);
    }

    public SimpleFeatureReturnType(String str, int i) {
    }
}
