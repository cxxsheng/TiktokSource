package com.bd.im.model.group.join;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class GenerateIconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GenerateIconType[] $VALUES;
    public static final GenerateIconType LEFT_TOP_AND_RIGHT_BOTTOM;
    public static final GenerateIconType NORMAL;
    public final int value;

    public static EnumEntries<GenerateIconType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GenerateIconType[] values() {
        return (GenerateIconType[]) $VALUES.clone();
    }

    static {
        GenerateIconType generateIconType = new GenerateIconType("NORMAL", 0, 1);
        NORMAL = generateIconType;
        GenerateIconType generateIconType2 = new GenerateIconType("LEFT_TOP_AND_RIGHT_BOTTOM", 1, 2);
        LEFT_TOP_AND_RIGHT_BOTTOM = generateIconType2;
        GenerateIconType[] generateIconTypeArr = {generateIconType, generateIconType2};
        $VALUES = generateIconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(generateIconTypeArr);
    }

    public static GenerateIconType valueOf(String str) {
        return (GenerateIconType) Enum.valueOf(GenerateIconType.class, str);
    }

    public GenerateIconType(String str, int i, int i2) {
        this.value = i2;
    }
}
