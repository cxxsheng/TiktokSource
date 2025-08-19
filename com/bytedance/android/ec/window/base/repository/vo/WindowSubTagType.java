package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowSubTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowSubTagType[] $VALUES;
    public static final WindowSubTagType DIVIDER;
    public static final WindowSubTagType ICON;
    public static final WindowSubTagType TEXT;
    public final int type;

    public static EnumEntries<WindowSubTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowSubTagType[] values() {
        return (WindowSubTagType[]) $VALUES.clone();
    }

    static {
        WindowSubTagType windowSubTagType = new WindowSubTagType("TEXT", 0, 1);
        TEXT = windowSubTagType;
        WindowSubTagType windowSubTagType2 = new WindowSubTagType("ICON", 1, 2);
        ICON = windowSubTagType2;
        WindowSubTagType windowSubTagType3 = new WindowSubTagType("DIVIDER", 2, 3);
        DIVIDER = windowSubTagType3;
        WindowSubTagType[] windowSubTagTypeArr = {windowSubTagType, windowSubTagType2, windowSubTagType3};
        $VALUES = windowSubTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowSubTagTypeArr);
    }

    public static WindowSubTagType valueOf(String str) {
        return (WindowSubTagType) Enum.valueOf(WindowSubTagType.class, str);
    }

    public WindowSubTagType(String str, int i, int i2) {
        this.type = i2;
    }
}
