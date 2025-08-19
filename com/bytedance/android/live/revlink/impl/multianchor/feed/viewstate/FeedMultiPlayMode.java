package com.bytedance.android.live.revlink.impl.multianchor.feed.viewstate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class FeedMultiPlayMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedMultiPlayMode[] $VALUES;
    public static final FeedMultiPlayMode BREAK_THROUGH;
    public static final FeedMultiPlayMode PERSONAL_PK;
    public static final FeedMultiPlayMode TEAM_PK;
    public static final FeedMultiPlayMode VOTE;

    public static EnumEntries<FeedMultiPlayMode> getEntries() {
        return $ENTRIES;
    }

    public static FeedMultiPlayMode[] values() {
        return (FeedMultiPlayMode[]) $VALUES.clone();
    }

    static {
        FeedMultiPlayMode feedMultiPlayMode = new FeedMultiPlayMode("PERSONAL_PK", 0);
        PERSONAL_PK = feedMultiPlayMode;
        FeedMultiPlayMode feedMultiPlayMode2 = new FeedMultiPlayMode("TEAM_PK", 1);
        TEAM_PK = feedMultiPlayMode2;
        FeedMultiPlayMode feedMultiPlayMode3 = new FeedMultiPlayMode("VOTE", 2);
        VOTE = feedMultiPlayMode3;
        FeedMultiPlayMode feedMultiPlayMode4 = new FeedMultiPlayMode("BREAK_THROUGH", 3);
        BREAK_THROUGH = feedMultiPlayMode4;
        FeedMultiPlayMode[] feedMultiPlayModeArr = {feedMultiPlayMode, feedMultiPlayMode2, feedMultiPlayMode3, feedMultiPlayMode4};
        $VALUES = feedMultiPlayModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedMultiPlayModeArr);
    }

    public static FeedMultiPlayMode valueOf(String str) {
        return (FeedMultiPlayMode) Enum.valueOf(FeedMultiPlayMode.class, str);
    }

    public FeedMultiPlayMode(String str, int i) {
    }
}
