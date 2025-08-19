package com.bytedance.android.ec.store.search.recyclerview.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SearchResultItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchResultItemType[] $VALUES;
    public static final SearchResultItemType FOOTER_VIEW;
    public static final SearchResultItemType RECOMMENDED_RESULT;
    public static final SearchResultItemType RECOMMEND_NOTICE;
    public static final SearchResultItemType SEARCH_RESULT;
    public final int typeValue;

    public static EnumEntries<SearchResultItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getTypeValue() {
        return this.typeValue;
    }

    public static SearchResultItemType[] values() {
        return (SearchResultItemType[]) $VALUES.clone();
    }

    static {
        SearchResultItemType searchResultItemType = new SearchResultItemType("SEARCH_RESULT", 0, 1);
        SEARCH_RESULT = searchResultItemType;
        SearchResultItemType searchResultItemType2 = new SearchResultItemType("RECOMMENDED_RESULT", 1, 2);
        RECOMMENDED_RESULT = searchResultItemType2;
        SearchResultItemType searchResultItemType3 = new SearchResultItemType("RECOMMEND_NOTICE", 2, 3);
        RECOMMEND_NOTICE = searchResultItemType3;
        SearchResultItemType searchResultItemType4 = new SearchResultItemType("FOOTER_VIEW", 3, 4);
        FOOTER_VIEW = searchResultItemType4;
        SearchResultItemType[] searchResultItemTypeArr = {searchResultItemType, searchResultItemType2, searchResultItemType3, searchResultItemType4};
        $VALUES = searchResultItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchResultItemTypeArr);
    }

    public static SearchResultItemType valueOf(String str) {
        return (SearchResultItemType) Enum.valueOf(SearchResultItemType.class, str);
    }

    public SearchResultItemType(String str, int i, int i2) {
        this.typeValue = i2;
    }
}
