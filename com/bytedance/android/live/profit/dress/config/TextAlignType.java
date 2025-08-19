package com.bytedance.android.live.profit.dress.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TextAlignType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextAlignType[] $VALUES;
    public static final TextAlignType Left;
    public static final TextAlignType Middle;
    public static final TextAlignType Right;

    public static EnumEntries<TextAlignType> getEntries() {
        return $ENTRIES;
    }

    public static TextAlignType[] values() {
        return (TextAlignType[]) $VALUES.clone();
    }

    static {
        TextAlignType textAlignType = new TextAlignType("Middle", 0);
        Middle = textAlignType;
        TextAlignType textAlignType2 = new TextAlignType("Left", 1);
        Left = textAlignType2;
        TextAlignType textAlignType3 = new TextAlignType("Right", 2);
        Right = textAlignType3;
        TextAlignType[] textAlignTypeArr = {textAlignType, textAlignType2, textAlignType3};
        $VALUES = textAlignTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textAlignTypeArr);
    }

    public static TextAlignType valueOf(String str) {
        return (TextAlignType) Enum.valueOf(TextAlignType.class, str);
    }

    public TextAlignType(String str, int i) {
    }
}
