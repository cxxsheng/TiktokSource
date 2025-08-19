package com.bytedance.android.live.revlink.impl.pk.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SubCategoryInputType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubCategoryInputType[] $VALUES;
    public static final SubCategoryInputType InputCheckBox;
    public static final SubCategoryInputType InputRadio;
    public static final SubCategoryInputType InputText;
    public static final SubCategoryInputType InputUndefined;

    public static EnumEntries<SubCategoryInputType> getEntries() {
        return $ENTRIES;
    }

    public static SubCategoryInputType[] values() {
        return (SubCategoryInputType[]) $VALUES.clone();
    }

    static {
        SubCategoryInputType subCategoryInputType = new SubCategoryInputType("InputUndefined", 0);
        InputUndefined = subCategoryInputType;
        SubCategoryInputType subCategoryInputType2 = new SubCategoryInputType("InputRadio", 1);
        InputRadio = subCategoryInputType2;
        SubCategoryInputType subCategoryInputType3 = new SubCategoryInputType("InputCheckBox", 2);
        InputCheckBox = subCategoryInputType3;
        SubCategoryInputType subCategoryInputType4 = new SubCategoryInputType("InputText", 3);
        InputText = subCategoryInputType4;
        SubCategoryInputType[] subCategoryInputTypeArr = {subCategoryInputType, subCategoryInputType2, subCategoryInputType3, subCategoryInputType4};
        $VALUES = subCategoryInputTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subCategoryInputTypeArr);
    }

    public static SubCategoryInputType valueOf(String str) {
        return (SubCategoryInputType) Enum.valueOf(SubCategoryInputType.class, str);
    }

    public SubCategoryInputType(String str, int i) {
    }
}
