package com.bytedance.android.live.liveinteract.plantform.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PublicStreamClientMixStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicStreamClientMixStrategy[] $VALUES;
    public static final PublicStreamClientMixStrategy Fallback;
    public static final PublicStreamClientMixStrategy None;
    public static final PublicStreamClientMixStrategy Purpose;
    public static final PublicStreamClientMixStrategy Using;

    public static EnumEntries<PublicStreamClientMixStrategy> getEntries() {
        return $ENTRIES;
    }

    public static PublicStreamClientMixStrategy[] values() {
        return (PublicStreamClientMixStrategy[]) $VALUES.clone();
    }

    static {
        PublicStreamClientMixStrategy publicStreamClientMixStrategy = new PublicStreamClientMixStrategy("None", 0);
        None = publicStreamClientMixStrategy;
        PublicStreamClientMixStrategy publicStreamClientMixStrategy2 = new PublicStreamClientMixStrategy("Purpose", 1);
        Purpose = publicStreamClientMixStrategy2;
        PublicStreamClientMixStrategy publicStreamClientMixStrategy3 = new PublicStreamClientMixStrategy("Using", 2);
        Using = publicStreamClientMixStrategy3;
        PublicStreamClientMixStrategy publicStreamClientMixStrategy4 = new PublicStreamClientMixStrategy("Fallback", 3);
        Fallback = publicStreamClientMixStrategy4;
        PublicStreamClientMixStrategy[] publicStreamClientMixStrategyArr = {publicStreamClientMixStrategy, publicStreamClientMixStrategy2, publicStreamClientMixStrategy3, publicStreamClientMixStrategy4};
        $VALUES = publicStreamClientMixStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicStreamClientMixStrategyArr);
    }

    public static PublicStreamClientMixStrategy valueOf(String str) {
        return (PublicStreamClientMixStrategy) Enum.valueOf(PublicStreamClientMixStrategy.class, str);
    }

    public PublicStreamClientMixStrategy(String str, int i) {
    }
}
