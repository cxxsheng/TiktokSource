package com.bytedance.android.ec.store.utils.playable.controller.playcontrol;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PlayControlStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayControlStrategy[] $VALUES;
    public static final PlayControlStrategy ALL_SAME;
    public static final PlayControlStrategy KEEP_LAST;
    public static final PlayControlStrategy ORDER_FIRST;
    public static final PlayControlStrategy ORDER_FIRST_IMAGE;

    public static EnumEntries<PlayControlStrategy> getEntries() {
        return $ENTRIES;
    }

    public static PlayControlStrategy[] values() {
        return (PlayControlStrategy[]) $VALUES.clone();
    }

    static {
        PlayControlStrategy playControlStrategy = new PlayControlStrategy("ORDER_FIRST", 0);
        ORDER_FIRST = playControlStrategy;
        PlayControlStrategy playControlStrategy2 = new PlayControlStrategy("KEEP_LAST", 1);
        KEEP_LAST = playControlStrategy2;
        PlayControlStrategy playControlStrategy3 = new PlayControlStrategy("ORDER_FIRST_IMAGE", 2);
        ORDER_FIRST_IMAGE = playControlStrategy3;
        PlayControlStrategy playControlStrategy4 = new PlayControlStrategy("ALL_SAME", 3);
        ALL_SAME = playControlStrategy4;
        PlayControlStrategy[] playControlStrategyArr = {playControlStrategy, playControlStrategy2, playControlStrategy3, playControlStrategy4};
        $VALUES = playControlStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playControlStrategyArr);
    }

    public static PlayControlStrategy valueOf(String str) {
        return (PlayControlStrategy) Enum.valueOf(PlayControlStrategy.class, str);
    }

    public PlayControlStrategy(String str, int i) {
    }
}
