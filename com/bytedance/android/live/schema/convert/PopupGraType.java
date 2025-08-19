package com.bytedance.android.live.schema.convert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PopupGraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupGraType[] $VALUES;
    public static final PopupGraType BOTTOM;
    public static final PopupGraType OTHER;

    public static EnumEntries<PopupGraType> getEntries() {
        return $ENTRIES;
    }

    public static PopupGraType[] values() {
        return (PopupGraType[]) $VALUES.clone();
    }

    static {
        PopupGraType popupGraType = new PopupGraType("BOTTOM", 0);
        BOTTOM = popupGraType;
        PopupGraType popupGraType2 = new PopupGraType("OTHER", 1);
        OTHER = popupGraType2;
        PopupGraType[] popupGraTypeArr = {popupGraType, popupGraType2};
        $VALUES = popupGraTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupGraTypeArr);
    }

    public static PopupGraType valueOf(String str) {
        return (PopupGraType) Enum.valueOf(PopupGraType.class, str);
    }

    public PopupGraType(String str, int i) {
    }
}
