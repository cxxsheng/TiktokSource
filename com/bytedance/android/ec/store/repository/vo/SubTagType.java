package com.bytedance.android.ec.store.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SubTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubTagType[] $VALUES;
    public static final SubTagType DIVIDER;
    public static final SubTagType ICON;
    public static final SubTagType TEXT;
    public final int type;

    public static EnumEntries<SubTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SubTagType[] values() {
        return (SubTagType[]) $VALUES.clone();
    }

    static {
        SubTagType subTagType = new SubTagType("TEXT", 0, 1);
        TEXT = subTagType;
        SubTagType subTagType2 = new SubTagType("ICON", 1, 2);
        ICON = subTagType2;
        SubTagType subTagType3 = new SubTagType("DIVIDER", 2, 3);
        DIVIDER = subTagType3;
        SubTagType[] subTagTypeArr = {subTagType, subTagType2, subTagType3};
        $VALUES = subTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subTagTypeArr);
    }

    public static SubTagType valueOf(String str) {
        return (SubTagType) Enum.valueOf(SubTagType.class, str);
    }

    public SubTagType(String str, int i, int i2) {
        this.type = i2;
    }
}
