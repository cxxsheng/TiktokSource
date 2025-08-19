package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class DividerLineType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DividerLineType[] $VALUES;
    public static final DividerLineType DASHED_LINE;
    public static final DividerLineType SOLID_LINE;
    public final int type;

    public static EnumEntries<DividerLineType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DividerLineType[] values() {
        return (DividerLineType[]) $VALUES.clone();
    }

    static {
        DividerLineType dividerLineType = new DividerLineType("DASHED_LINE", 0, 1);
        DASHED_LINE = dividerLineType;
        DividerLineType dividerLineType2 = new DividerLineType("SOLID_LINE", 1, 2);
        SOLID_LINE = dividerLineType2;
        DividerLineType[] dividerLineTypeArr = {dividerLineType, dividerLineType2};
        $VALUES = dividerLineTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dividerLineTypeArr);
    }

    public static DividerLineType valueOf(String str) {
        return (DividerLineType) Enum.valueOf(DividerLineType.class, str);
    }

    public DividerLineType(String str, int i, int i2) {
        this.type = i2;
    }
}
