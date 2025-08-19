package com.bytedance.android.formatapi.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class FollowAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowAction[] $VALUES;
    public static final FollowAction FOLLOW;
    public static final FollowAction UNFOLLOW;
    public final int action;

    public static EnumEntries<FollowAction> getEntries() {
        return $ENTRIES;
    }

    public final int getAction() {
        return this.action;
    }

    public static FollowAction[] values() {
        return (FollowAction[]) $VALUES.clone();
    }

    static {
        FollowAction followAction = new FollowAction("FOLLOW", 0, 1);
        FOLLOW = followAction;
        FollowAction followAction2 = new FollowAction("UNFOLLOW", 1, 0);
        UNFOLLOW = followAction2;
        FollowAction[] followActionArr = {followAction, followAction2};
        $VALUES = followActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followActionArr);
    }

    public static FollowAction valueOf(String str) {
        return (FollowAction) Enum.valueOf(FollowAction.class, str);
    }

    public FollowAction(String str, int i, int i2) {
        this.action = i2;
    }
}
