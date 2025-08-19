package com.bytedance.android.ec.common.api.usertracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PostActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PostActionType[] $VALUES;
    public static final PostActionType DO;
    public static final PostActionType END_DURATION;
    public static final PostActionType START_DURATION;
    public final int type;

    public static EnumEntries<PostActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PostActionType[] values() {
        return (PostActionType[]) $VALUES.clone();
    }

    static {
        PostActionType postActionType = new PostActionType("DO", 0, 0);
        DO = postActionType;
        PostActionType postActionType2 = new PostActionType("START_DURATION", 1, 1);
        START_DURATION = postActionType2;
        PostActionType postActionType3 = new PostActionType("END_DURATION", 2, 2);
        END_DURATION = postActionType3;
        PostActionType[] postActionTypeArr = {postActionType, postActionType2, postActionType3};
        $VALUES = postActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(postActionTypeArr);
    }

    public static PostActionType valueOf(String str) {
        return (PostActionType) Enum.valueOf(PostActionType.class, str);
    }

    public PostActionType(String str, int i, int i2) {
        this.type = i2;
    }
}
