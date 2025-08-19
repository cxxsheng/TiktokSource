package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ThemeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThemeType[] $VALUES;
    public static final ThemeType CUSTOM;
    public static final ThemeType NORMAL;
    public static final ThemeType UNKNOWN;
    public final int value;

    public static EnumEntries<ThemeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ThemeType[] values() {
        return (ThemeType[]) $VALUES.clone();
    }

    static {
        ThemeType themeType = new ThemeType("UNKNOWN", 0, 0);
        UNKNOWN = themeType;
        ThemeType themeType2 = new ThemeType("NORMAL", 1, 1);
        NORMAL = themeType2;
        ThemeType themeType3 = new ThemeType("CUSTOM", 2, 2);
        CUSTOM = themeType3;
        ThemeType[] themeTypeArr = {themeType, themeType2, themeType3};
        $VALUES = themeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(themeTypeArr);
    }

    public static ThemeType valueOf(String str) {
        return (ThemeType) Enum.valueOf(ThemeType.class, str);
    }

    public ThemeType(String str, int i, int i2) {
        this.value = i2;
    }
}
