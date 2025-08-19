package com.bytedance.android.ec.core.hybrid.prefetch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ParamsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ParamsType[] $VALUES;
    public static final ParamsType Data;
    public static final ParamsType Header;
    public static final ParamsType Params;
    public final String value;

    public static EnumEntries<ParamsType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ParamsType[] values() {
        return (ParamsType[]) $VALUES.clone();
    }

    static {
        ParamsType paramsType = new ParamsType("Header", 0, "header");
        Header = paramsType;
        ParamsType paramsType2 = new ParamsType("Params", 1, "params");
        Params = paramsType2;
        ParamsType paramsType3 = new ParamsType("Data", 2, "data");
        Data = paramsType3;
        ParamsType[] paramsTypeArr = {paramsType, paramsType2, paramsType3};
        $VALUES = paramsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paramsTypeArr);
    }

    public static ParamsType valueOf(String str) {
        return (ParamsType) Enum.valueOf(ParamsType.class, str);
    }

    public ParamsType(String str, int i, String str2) {
        this.value = str2;
    }
}
