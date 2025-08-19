package com.bytedance.android.livesdk.interactivity.api.comment.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CommentBusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentBusinessType[] $VALUES;
    public static final CommentBusinessType Danmu;
    public static final CommentBusinessType Normal;

    public static EnumEntries<CommentBusinessType> getEntries() {
        return $ENTRIES;
    }

    public static CommentBusinessType[] values() {
        return (CommentBusinessType[]) $VALUES.clone();
    }

    static {
        CommentBusinessType commentBusinessType = new CommentBusinessType("Normal", 0);
        Normal = commentBusinessType;
        CommentBusinessType commentBusinessType2 = new CommentBusinessType("Danmu", 1);
        Danmu = commentBusinessType2;
        CommentBusinessType[] commentBusinessTypeArr = {commentBusinessType, commentBusinessType2};
        $VALUES = commentBusinessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentBusinessTypeArr);
    }

    public static CommentBusinessType valueOf(String str) {
        return (CommentBusinessType) Enum.valueOf(CommentBusinessType.class, str);
    }

    public CommentBusinessType(String str, int i) {
    }
}
