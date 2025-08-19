package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowTextFontType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowTextFontType[] $VALUES;
    public static final WindowTextFontType DEFAULT;
    public static final WindowTextFontType DOUYIN_NUMBER;
    public static final WindowTextFontType DOUYIN_TEXT;
    public final int type;

    public static EnumEntries<WindowTextFontType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowTextFontType[] values() {
        return (WindowTextFontType[]) $VALUES.clone();
    }

    static {
        WindowTextFontType windowTextFontType = new WindowTextFontType("DEFAULT", 0, 0);
        DEFAULT = windowTextFontType;
        WindowTextFontType windowTextFontType2 = new WindowTextFontType("DOUYIN_TEXT", 1, 1);
        DOUYIN_TEXT = windowTextFontType2;
        WindowTextFontType windowTextFontType3 = new WindowTextFontType("DOUYIN_NUMBER", 2, 2);
        DOUYIN_NUMBER = windowTextFontType3;
        WindowTextFontType[] windowTextFontTypeArr = {windowTextFontType, windowTextFontType2, windowTextFontType3};
        $VALUES = windowTextFontTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowTextFontTypeArr);
    }

    public static WindowTextFontType valueOf(String str) {
        return (WindowTextFontType) Enum.valueOf(WindowTextFontType.class, str);
    }

    public WindowTextFontType(String str, int i, int i2) {
        this.type = i2;
    }
}
