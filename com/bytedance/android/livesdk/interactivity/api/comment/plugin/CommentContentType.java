package com.bytedance.android.livesdk.interactivity.api.comment.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CommentContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentContentType[] $VALUES;
    public static final CommentContentType Audio;
    public static final CommentContentType Image;
    public static final CommentContentType RichText;
    public static final CommentContentType Text;

    public static EnumEntries<CommentContentType> getEntries() {
        return $ENTRIES;
    }

    public static CommentContentType[] values() {
        return (CommentContentType[]) $VALUES.clone();
    }

    static {
        CommentContentType commentContentType = new CommentContentType("Text", 0);
        Text = commentContentType;
        CommentContentType commentContentType2 = new CommentContentType("Image", 1);
        Image = commentContentType2;
        CommentContentType commentContentType3 = new CommentContentType("RichText", 2);
        RichText = commentContentType3;
        CommentContentType commentContentType4 = new CommentContentType("Audio", 3);
        Audio = commentContentType4;
        CommentContentType[] commentContentTypeArr = {commentContentType, commentContentType2, commentContentType3, commentContentType4};
        $VALUES = commentContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentContentTypeArr);
    }

    public static CommentContentType valueOf(String str) {
        return (CommentContentType) Enum.valueOf(CommentContentType.class, str);
    }

    public CommentContentType(String str, int i) {
    }
}
