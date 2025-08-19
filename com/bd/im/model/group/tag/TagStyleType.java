package com.bd.im.model.group.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TagStyleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagStyleType[] $VALUES;
    public static final TagStyleType ICON;
    public static final TagStyleType ICON_TEXT;
    public static final TagStyleType TEXT;
    public final int type;

    public static EnumEntries<TagStyleType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TagStyleType[] values() {
        return (TagStyleType[]) $VALUES.clone();
    }

    static {
        TagStyleType tagStyleType = new TagStyleType("ICON", 0, 1);
        ICON = tagStyleType;
        TagStyleType tagStyleType2 = new TagStyleType("TEXT", 1, 2);
        TEXT = tagStyleType2;
        TagStyleType tagStyleType3 = new TagStyleType("ICON_TEXT", 2, 3);
        ICON_TEXT = tagStyleType3;
        TagStyleType[] tagStyleTypeArr = {tagStyleType, tagStyleType2, tagStyleType3};
        $VALUES = tagStyleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagStyleTypeArr);
    }

    public static TagStyleType valueOf(String str) {
        return (TagStyleType) Enum.valueOf(TagStyleType.class, str);
    }

    public TagStyleType(String str, int i, int i2) {
        this.type = i2;
    }
}
