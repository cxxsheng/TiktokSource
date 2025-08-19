package com.bytedance.android.gamecp.base.gamedetail;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ConvertButtonViewStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConvertButtonViewStyle[] $VALUES;
    public static final ConvertButtonViewStyle BG_TRANSPARENT_CORNER_4_BORDER;
    public static final ConvertButtonViewStyle BG_TRANSPARENT_CORNER_4_BORDER_GRAY;
    public static final ConvertButtonViewStyle BG_TRANSPARENT_CORNER_8_BORDER;
    public static final ConvertButtonViewStyle DARK_BG_CORNER_4;
    public static final ConvertButtonViewStyle DARK_BG_CORNER_4_TEXT_COLOR_GRAY;
    public static final ConvertButtonViewStyle DARK_BG_CORNER_8;
    public static final ConvertButtonViewStyle GRAY_CORNER_4_TEXT_COLOR_GRAY;
    public static final ConvertButtonViewStyle GRAY_CORNER_8;
    public static final ConvertButtonViewStyle GRAY_CORNER_8_BORDER;
    public static final ConvertButtonViewStyle LIGHT_RED;
    public static final ConvertButtonViewStyle RED_CORNER_4;
    public static final ConvertButtonViewStyle RED_CORNER_8;
    public static final ConvertButtonViewStyle WHITE;

    public static EnumEntries<ConvertButtonViewStyle> getEntries() {
        return $ENTRIES;
    }

    public static ConvertButtonViewStyle[] values() {
        return (ConvertButtonViewStyle[]) $VALUES.clone();
    }

    static {
        ConvertButtonViewStyle convertButtonViewStyle = new ConvertButtonViewStyle("RED_CORNER_8", 0);
        RED_CORNER_8 = convertButtonViewStyle;
        ConvertButtonViewStyle convertButtonViewStyle2 = new ConvertButtonViewStyle("WHITE", 1);
        WHITE = convertButtonViewStyle2;
        ConvertButtonViewStyle convertButtonViewStyle3 = new ConvertButtonViewStyle("LIGHT_RED", 2);
        LIGHT_RED = convertButtonViewStyle3;
        ConvertButtonViewStyle convertButtonViewStyle4 = new ConvertButtonViewStyle("DARK_BG_CORNER_8", 3);
        DARK_BG_CORNER_8 = convertButtonViewStyle4;
        ConvertButtonViewStyle convertButtonViewStyle5 = new ConvertButtonViewStyle("BG_TRANSPARENT_CORNER_8_BORDER", 4);
        BG_TRANSPARENT_CORNER_8_BORDER = convertButtonViewStyle5;
        ConvertButtonViewStyle convertButtonViewStyle6 = new ConvertButtonViewStyle("BG_TRANSPARENT_CORNER_4_BORDER", 5);
        BG_TRANSPARENT_CORNER_4_BORDER = convertButtonViewStyle6;
        ConvertButtonViewStyle convertButtonViewStyle7 = new ConvertButtonViewStyle("GRAY_CORNER_8", 6);
        GRAY_CORNER_8 = convertButtonViewStyle7;
        ConvertButtonViewStyle convertButtonViewStyle8 = new ConvertButtonViewStyle("GRAY_CORNER_8_BORDER", 7);
        GRAY_CORNER_8_BORDER = convertButtonViewStyle8;
        ConvertButtonViewStyle convertButtonViewStyle9 = new ConvertButtonViewStyle("GRAY_CORNER_4_TEXT_COLOR_GRAY", 8);
        GRAY_CORNER_4_TEXT_COLOR_GRAY = convertButtonViewStyle9;
        ConvertButtonViewStyle convertButtonViewStyle10 = new ConvertButtonViewStyle("DARK_BG_CORNER_4", 9);
        DARK_BG_CORNER_4 = convertButtonViewStyle10;
        ConvertButtonViewStyle convertButtonViewStyle11 = new ConvertButtonViewStyle("RED_CORNER_4", 10);
        RED_CORNER_4 = convertButtonViewStyle11;
        ConvertButtonViewStyle convertButtonViewStyle12 = new ConvertButtonViewStyle("DARK_BG_CORNER_4_TEXT_COLOR_GRAY", 11);
        DARK_BG_CORNER_4_TEXT_COLOR_GRAY = convertButtonViewStyle12;
        ConvertButtonViewStyle convertButtonViewStyle13 = new ConvertButtonViewStyle("BG_TRANSPARENT_CORNER_4_BORDER_GRAY", 12);
        BG_TRANSPARENT_CORNER_4_BORDER_GRAY = convertButtonViewStyle13;
        ConvertButtonViewStyle[] convertButtonViewStyleArr = {convertButtonViewStyle, convertButtonViewStyle2, convertButtonViewStyle3, convertButtonViewStyle4, convertButtonViewStyle5, convertButtonViewStyle6, convertButtonViewStyle7, convertButtonViewStyle8, convertButtonViewStyle9, convertButtonViewStyle10, convertButtonViewStyle11, convertButtonViewStyle12, convertButtonViewStyle13};
        $VALUES = convertButtonViewStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(convertButtonViewStyleArr);
    }

    public static ConvertButtonViewStyle valueOf(String str) {
        return (ConvertButtonViewStyle) Enum.valueOf(ConvertButtonViewStyle.class, str);
    }

    public ConvertButtonViewStyle(String str, int i) {
    }
}
