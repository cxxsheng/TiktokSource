package com.bytedance.android.ec.store.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class TagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagType[] $VALUES;
    public static final TagType MARKET_TAG;
    public static final TagType RECOMMEND_INFO;
    public static final TagType SERVICE_TAG;
    public final int type;

    public static EnumEntries<TagType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TagType[] values() {
        return (TagType[]) $VALUES.clone();
    }

    static {
        TagType tagType = new TagType("RECOMMEND_INFO", 0, 1);
        RECOMMEND_INFO = tagType;
        TagType tagType2 = new TagType("SERVICE_TAG", 1, 2);
        SERVICE_TAG = tagType2;
        TagType tagType3 = new TagType("MARKET_TAG", 2, 3);
        MARKET_TAG = tagType3;
        TagType[] tagTypeArr = {tagType, tagType2, tagType3};
        $VALUES = tagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
    }

    public static TagType valueOf(String str) {
        return (TagType) Enum.valueOf(TagType.class, str);
    }

    public TagType(String str, int i, int i2) {
        this.type = i2;
    }
}
