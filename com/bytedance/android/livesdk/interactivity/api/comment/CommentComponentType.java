package com.bytedance.android.livesdk.interactivity.api.comment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CommentComponentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentComponentType[] $VALUES;
    public static final CommentComponentType Draft;
    public final String type = "draft";

    public static EnumEntries<CommentComponentType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static CommentComponentType[] values() {
        return (CommentComponentType[]) $VALUES.clone();
    }

    static {
        CommentComponentType commentComponentType = new CommentComponentType();
        Draft = commentComponentType;
        CommentComponentType[] commentComponentTypeArr = {commentComponentType};
        $VALUES = commentComponentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentComponentTypeArr);
    }

    public static CommentComponentType valueOf(String str) {
        return (CommentComponentType) Enum.valueOf(CommentComponentType.class, str);
    }
}
