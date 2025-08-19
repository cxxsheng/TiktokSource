package com.bytedance.android.ec.window.base.search.recyclerview.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowSearchResultItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowSearchResultItemType[] $VALUES;
    public static final WindowSearchResultItemType FOOTER_VIEW;
    public static final WindowSearchResultItemType RECOMMENDED_RESULT;
    public static final WindowSearchResultItemType RECOMMEND_NOTICE;
    public static final WindowSearchResultItemType SEARCH_RESULT;
    public final int typeValue;

    public static EnumEntries<WindowSearchResultItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeValue() {
        return this.typeValue;
    }

    public static WindowSearchResultItemType[] values() {
        return (WindowSearchResultItemType[]) $VALUES.clone();
    }

    static {
        WindowSearchResultItemType windowSearchResultItemType = new WindowSearchResultItemType("SEARCH_RESULT", 0, 1);
        SEARCH_RESULT = windowSearchResultItemType;
        WindowSearchResultItemType windowSearchResultItemType2 = new WindowSearchResultItemType("RECOMMENDED_RESULT", 1, 2);
        RECOMMENDED_RESULT = windowSearchResultItemType2;
        WindowSearchResultItemType windowSearchResultItemType3 = new WindowSearchResultItemType("RECOMMEND_NOTICE", 2, 3);
        RECOMMEND_NOTICE = windowSearchResultItemType3;
        WindowSearchResultItemType windowSearchResultItemType4 = new WindowSearchResultItemType("FOOTER_VIEW", 3, 4);
        FOOTER_VIEW = windowSearchResultItemType4;
        WindowSearchResultItemType[] windowSearchResultItemTypeArr = {windowSearchResultItemType, windowSearchResultItemType2, windowSearchResultItemType3, windowSearchResultItemType4};
        $VALUES = windowSearchResultItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowSearchResultItemTypeArr);
    }

    public static WindowSearchResultItemType valueOf(String str) {
        return (WindowSearchResultItemType) Enum.valueOf(WindowSearchResultItemType.class, str);
    }

    public WindowSearchResultItemType(String str, int i, int i2) {
        this.typeValue = i2;
    }
}
