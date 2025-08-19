package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CommentCarnivalFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommentCarnivalFeatureLevel[] $VALUES;
    public static final CommentCarnivalFeatureLevel LEVEL_DEFAULT;
    public static final CommentCarnivalFeatureLevel LEVEL_ONE;
    public static final CommentCarnivalFeatureLevel LEVEL_SMART;
    public final int level;

    public static EnumEntries<CommentCarnivalFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static CommentCarnivalFeatureLevel[] values() {
        return (CommentCarnivalFeatureLevel[]) $VALUES.clone();
    }

    static {
        CommentCarnivalFeatureLevel commentCarnivalFeatureLevel = new CommentCarnivalFeatureLevel("LEVEL_DEFAULT", 0, 0);
        LEVEL_DEFAULT = commentCarnivalFeatureLevel;
        CommentCarnivalFeatureLevel commentCarnivalFeatureLevel2 = new CommentCarnivalFeatureLevel("LEVEL_ONE", 1, 100);
        LEVEL_ONE = commentCarnivalFeatureLevel2;
        CommentCarnivalFeatureLevel commentCarnivalFeatureLevel3 = new CommentCarnivalFeatureLevel("LEVEL_SMART", 2, 999);
        LEVEL_SMART = commentCarnivalFeatureLevel3;
        CommentCarnivalFeatureLevel[] commentCarnivalFeatureLevelArr = {commentCarnivalFeatureLevel, commentCarnivalFeatureLevel2, commentCarnivalFeatureLevel3};
        $VALUES = commentCarnivalFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commentCarnivalFeatureLevelArr);
    }

    public static CommentCarnivalFeatureLevel valueOf(String str) {
        return (CommentCarnivalFeatureLevel) Enum.valueOf(CommentCarnivalFeatureLevel.class, str);
    }

    public CommentCarnivalFeatureLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
