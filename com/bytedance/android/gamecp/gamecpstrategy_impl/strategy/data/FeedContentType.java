package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class FeedContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedContentType[] $VALUES;
    public static final FeedContentType IMAGE_TEXT;
    public static final FeedContentType LIVE_STREAM;
    public static final FeedContentType TYPE_UNDEFINED;
    public static final FeedContentType VIDEO;
    public final int type;

    public static EnumEntries<FeedContentType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static FeedContentType[] values() {
        return (FeedContentType[]) $VALUES.clone();
    }

    static {
        FeedContentType feedContentType = new FeedContentType("TYPE_UNDEFINED", 0, 0);
        TYPE_UNDEFINED = feedContentType;
        FeedContentType feedContentType2 = new FeedContentType("VIDEO", 1, 1);
        VIDEO = feedContentType2;
        FeedContentType feedContentType3 = new FeedContentType("IMAGE_TEXT", 2, 2);
        IMAGE_TEXT = feedContentType3;
        FeedContentType feedContentType4 = new FeedContentType("LIVE_STREAM", 3, 3);
        LIVE_STREAM = feedContentType4;
        FeedContentType[] feedContentTypeArr = {feedContentType, feedContentType2, feedContentType3, feedContentType4};
        $VALUES = feedContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedContentTypeArr);
    }

    public static FeedContentType valueOf(String str) {
        return (FeedContentType) Enum.valueOf(FeedContentType.class, str);
    }

    public FeedContentType(String str, int i, int i2) {
        this.type = i2;
    }
}
