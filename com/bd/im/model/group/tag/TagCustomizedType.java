package com.bd.im.model.group.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class TagCustomizedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagCustomizedType[] $VALUES;
    public static final TagCustomizedType DEFAULT;
    public static final TagCustomizedType MINI_APP;
    public static final TagCustomizedType MINI_GAME;
    public final int type;

    public static EnumEntries<TagCustomizedType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TagCustomizedType[] values() {
        return (TagCustomizedType[]) $VALUES.clone();
    }

    static {
        TagCustomizedType tagCustomizedType = new TagCustomizedType("DEFAULT", 0, 0);
        DEFAULT = tagCustomizedType;
        TagCustomizedType tagCustomizedType2 = new TagCustomizedType("MINI_GAME", 1, 1);
        MINI_GAME = tagCustomizedType2;
        TagCustomizedType tagCustomizedType3 = new TagCustomizedType("MINI_APP", 2, 2);
        MINI_APP = tagCustomizedType3;
        TagCustomizedType[] tagCustomizedTypeArr = {tagCustomizedType, tagCustomizedType2, tagCustomizedType3};
        $VALUES = tagCustomizedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagCustomizedTypeArr);
    }

    public static TagCustomizedType valueOf(String str) {
        return (TagCustomizedType) Enum.valueOf(TagCustomizedType.class, str);
    }

    public TagCustomizedType(String str, int i, int i2) {
        this.type = i2;
    }
}
