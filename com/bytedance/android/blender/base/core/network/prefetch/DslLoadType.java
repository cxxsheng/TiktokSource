package com.bytedance.android.blender.base.core.network.prefetch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class DslLoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DslLoadType[] $VALUES;
    public static final DslLoadType CDN;
    public static final DslLoadType GECKO;
    public static final DslLoadType SERVER;
    public static final DslLoadType SETTINGS;
    public final String value;

    public static EnumEntries<DslLoadType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DslLoadType[] values() {
        return (DslLoadType[]) $VALUES.clone();
    }

    static {
        DslLoadType dslLoadType = new DslLoadType("GECKO", 0, "gecko");
        GECKO = dslLoadType;
        DslLoadType dslLoadType2 = new DslLoadType("SERVER", 1, "server");
        SERVER = dslLoadType2;
        DslLoadType dslLoadType3 = new DslLoadType("CDN", 2, "cdn");
        CDN = dslLoadType3;
        DslLoadType dslLoadType4 = new DslLoadType("SETTINGS", 3, "settings");
        SETTINGS = dslLoadType4;
        DslLoadType[] dslLoadTypeArr = {dslLoadType, dslLoadType2, dslLoadType3, dslLoadType4};
        $VALUES = dslLoadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dslLoadTypeArr);
    }

    public static DslLoadType valueOf(String str) {
        return (DslLoadType) Enum.valueOf(DslLoadType.class, str);
    }

    public DslLoadType(String str, int i, String str2) {
        this.value = str2;
    }
}
