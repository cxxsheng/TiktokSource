package com.bytedance.android.livesdk.interactivity.api.comment.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class QuickCommentTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuickCommentTypeEnum[] $VALUES;
    public static final QuickCommentTypeEnum DEFAULT;
    public static final QuickCommentTypeEnum QUICK_COMMENT_FIXED;
    public static final QuickCommentTypeEnum QUICK_COMMENT_MATCH;
    public static final QuickCommentTypeEnum QUICK_COMMENT_OGC_FIXED;

    public static EnumEntries<QuickCommentTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public static QuickCommentTypeEnum[] values() {
        return (QuickCommentTypeEnum[]) $VALUES.clone();
    }

    static {
        QuickCommentTypeEnum quickCommentTypeEnum = new QuickCommentTypeEnum("QUICK_COMMENT_MATCH", 0);
        QUICK_COMMENT_MATCH = quickCommentTypeEnum;
        QuickCommentTypeEnum quickCommentTypeEnum2 = new QuickCommentTypeEnum("QUICK_COMMENT_FIXED", 1);
        QUICK_COMMENT_FIXED = quickCommentTypeEnum2;
        QuickCommentTypeEnum quickCommentTypeEnum3 = new QuickCommentTypeEnum("QUICK_COMMENT_OGC_FIXED", 2);
        QUICK_COMMENT_OGC_FIXED = quickCommentTypeEnum3;
        QuickCommentTypeEnum quickCommentTypeEnum4 = new QuickCommentTypeEnum("DEFAULT", 3);
        DEFAULT = quickCommentTypeEnum4;
        QuickCommentTypeEnum[] quickCommentTypeEnumArr = {quickCommentTypeEnum, quickCommentTypeEnum2, quickCommentTypeEnum3, quickCommentTypeEnum4};
        $VALUES = quickCommentTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(quickCommentTypeEnumArr);
    }

    public static QuickCommentTypeEnum valueOf(String str) {
        return (QuickCommentTypeEnum) Enum.valueOf(QuickCommentTypeEnum.class, str);
    }

    public QuickCommentTypeEnum(String str, int i) {
    }
}
