package com.bytedance.android.ec.store.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class TextFontType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextFontType[] $VALUES;
    public static final TextFontType DEFAULT;
    public static final TextFontType DOUYIN_NUMBER;
    public static final TextFontType DOUYIN_TEXT;
    public final int type;

    public static EnumEntries<TextFontType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TextFontType[] values() {
        return (TextFontType[]) $VALUES.clone();
    }

    static {
        TextFontType textFontType = new TextFontType("DEFAULT", 0, 0);
        DEFAULT = textFontType;
        TextFontType textFontType2 = new TextFontType("DOUYIN_TEXT", 1, 1);
        DOUYIN_TEXT = textFontType2;
        TextFontType textFontType3 = new TextFontType("DOUYIN_NUMBER", 2, 2);
        DOUYIN_NUMBER = textFontType3;
        TextFontType[] textFontTypeArr = {textFontType, textFontType2, textFontType3};
        $VALUES = textFontTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textFontTypeArr);
    }

    public static TextFontType valueOf(String str) {
        return (TextFontType) Enum.valueOf(TextFontType.class, str);
    }

    public TextFontType(String str, int i, int i2) {
        this.type = i2;
    }
}
