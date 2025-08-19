package com.bd.im.model.group.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class TagAuthStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagAuthStatus[] $VALUES;
    public static final TagAuthStatus AUTHED;
    public static final TagAuthStatus NO_AUTH;
    public final int status;

    public static EnumEntries<TagAuthStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static TagAuthStatus[] values() {
        return (TagAuthStatus[]) $VALUES.clone();
    }

    static {
        TagAuthStatus tagAuthStatus = new TagAuthStatus("NO_AUTH", 0, 0);
        NO_AUTH = tagAuthStatus;
        TagAuthStatus tagAuthStatus2 = new TagAuthStatus("AUTHED", 1, 1);
        AUTHED = tagAuthStatus2;
        TagAuthStatus[] tagAuthStatusArr = {tagAuthStatus, tagAuthStatus2};
        $VALUES = tagAuthStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagAuthStatusArr);
    }

    public static TagAuthStatus valueOf(String str) {
        return (TagAuthStatus) Enum.valueOf(TagAuthStatus.class, str);
    }

    public TagAuthStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
