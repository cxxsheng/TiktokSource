package com.bytedance.android.live.revlink.impl.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RandomMatchCheckSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RandomMatchCheckSource[] $VALUES;
    public static final RandomMatchCheckSource AttentionFragment;
    public static final RandomMatchCheckSource CheckFragment;
    public static final RandomMatchCheckSource MultiPKUserListFragment;
    public static final RandomMatchCheckSource PKUserListFragment;
    public static final RandomMatchCheckSource Setting;
    public static final RandomMatchCheckSource TOPBANNER;

    public static EnumEntries<RandomMatchCheckSource> getEntries() {
        return $ENTRIES;
    }

    public static RandomMatchCheckSource[] values() {
        return (RandomMatchCheckSource[]) $VALUES.clone();
    }

    static {
        RandomMatchCheckSource randomMatchCheckSource = new RandomMatchCheckSource("Setting", 0);
        Setting = randomMatchCheckSource;
        RandomMatchCheckSource randomMatchCheckSource2 = new RandomMatchCheckSource("CheckFragment", 1);
        CheckFragment = randomMatchCheckSource2;
        RandomMatchCheckSource randomMatchCheckSource3 = new RandomMatchCheckSource("AttentionFragment", 2);
        AttentionFragment = randomMatchCheckSource3;
        RandomMatchCheckSource randomMatchCheckSource4 = new RandomMatchCheckSource("PKUserListFragment", 3);
        PKUserListFragment = randomMatchCheckSource4;
        RandomMatchCheckSource randomMatchCheckSource5 = new RandomMatchCheckSource("MultiPKUserListFragment", 4);
        MultiPKUserListFragment = randomMatchCheckSource5;
        RandomMatchCheckSource randomMatchCheckSource6 = new RandomMatchCheckSource("TOPBANNER", 5);
        TOPBANNER = randomMatchCheckSource6;
        RandomMatchCheckSource[] randomMatchCheckSourceArr = {randomMatchCheckSource, randomMatchCheckSource2, randomMatchCheckSource3, randomMatchCheckSource4, randomMatchCheckSource5, randomMatchCheckSource6};
        $VALUES = randomMatchCheckSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(randomMatchCheckSourceArr);
    }

    public static RandomMatchCheckSource valueOf(String str) {
        return (RandomMatchCheckSource) Enum.valueOf(RandomMatchCheckSource.class, str);
    }

    public RandomMatchCheckSource(String str, int i) {
    }
}
