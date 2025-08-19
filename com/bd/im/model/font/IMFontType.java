package com.bd.im.model.font;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IMFontType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMFontType[] $VALUES;
    public static final IMFontType LargeFont115V2;
    public static final IMFontType LargeFont130V2;

    public static EnumEntries<IMFontType> getEntries() {
        return $ENTRIES;
    }

    public static IMFontType[] values() {
        return (IMFontType[]) $VALUES.clone();
    }

    static {
        IMFontType iMFontType = new IMFontType("LargeFont130V2", 0);
        LargeFont130V2 = iMFontType;
        IMFontType iMFontType2 = new IMFontType("LargeFont115V2", 1);
        LargeFont115V2 = iMFontType2;
        IMFontType[] iMFontTypeArr = {iMFontType, iMFontType2};
        $VALUES = iMFontTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMFontTypeArr);
    }

    public static IMFontType valueOf(String str) {
        return (IMFontType) Enum.valueOf(IMFontType.class, str);
    }

    public IMFontType(String str, int i) {
    }
}
