package com.bd.im.model.group.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TagAuthType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagAuthType[] $VALUES;
    public static final TagAuthType NEED_AUTH;
    public static final TagAuthType NO_NEED_AUTH;
    public final int type;

    public static EnumEntries<TagAuthType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TagAuthType[] values() {
        return (TagAuthType[]) $VALUES.clone();
    }

    static {
        TagAuthType tagAuthType = new TagAuthType("NO_NEED_AUTH", 0, 0);
        NO_NEED_AUTH = tagAuthType;
        TagAuthType tagAuthType2 = new TagAuthType("NEED_AUTH", 1, 1);
        NEED_AUTH = tagAuthType2;
        TagAuthType[] tagAuthTypeArr = {tagAuthType, tagAuthType2};
        $VALUES = tagAuthTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagAuthTypeArr);
    }

    public static TagAuthType valueOf(String str) {
        return (TagAuthType) Enum.valueOf(TagAuthType.class, str);
    }

    public TagAuthType(String str, int i, int i2) {
        this.type = i2;
    }
}
