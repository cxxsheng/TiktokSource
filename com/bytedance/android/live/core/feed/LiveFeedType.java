package com.bytedance.android.live.core.feed;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LiveFeedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveFeedType[] $VALUES;
    public static final LiveFeedType DRAWER;
    public static final LiveFeedType INNER_FLOW;
    public static final LiveFeedType OUT_FLOW;

    public static EnumEntries<LiveFeedType> getEntries() {
        return $ENTRIES;
    }

    public static LiveFeedType[] values() {
        return (LiveFeedType[]) $VALUES.clone();
    }

    public final String lowerName() {
        String strName = name();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = strName.toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    static {
        LiveFeedType liveFeedType = new LiveFeedType("OUT_FLOW", 0);
        OUT_FLOW = liveFeedType;
        LiveFeedType liveFeedType2 = new LiveFeedType("INNER_FLOW", 1);
        INNER_FLOW = liveFeedType2;
        LiveFeedType liveFeedType3 = new LiveFeedType("DRAWER", 2);
        DRAWER = liveFeedType3;
        LiveFeedType[] liveFeedTypeArr = {liveFeedType, liveFeedType2, liveFeedType3};
        $VALUES = liveFeedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveFeedTypeArr);
    }

    public static LiveFeedType valueOf(String str) {
        return (LiveFeedType) Enum.valueOf(LiveFeedType.class, str);
    }

    public LiveFeedType(String str, int i) {
    }
}
