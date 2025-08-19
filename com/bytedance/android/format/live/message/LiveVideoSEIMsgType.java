package com.bytedance.android.format.live.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveVideoSEIMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveVideoSEIMsgType[] $VALUES;
    public static final LiveVideoSEIMsgType LiveVideoSEIMsgType_Invalid;
    public static final LiveVideoSEIMsgType LiveVideoSEIMsgType_LiveContent;
    public static final LiveVideoSEIMsgType LiveVideoSEIMsgType_LiveContentEnd;
    public static final LiveVideoSEIMsgType LiveVideoSEIMsgType_Product;
    public static final LiveVideoSEIMsgType LiveVideoSEIMsgType_ProductFlush;
    public static final LiveVideoSEIMsgType LiveVideoSEIMsgType_Subtitle;
    public final int type;

    public static EnumEntries<LiveVideoSEIMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveVideoSEIMsgType[] values() {
        return (LiveVideoSEIMsgType[]) $VALUES.clone();
    }

    static {
        LiveVideoSEIMsgType liveVideoSEIMsgType = new LiveVideoSEIMsgType("LiveVideoSEIMsgType_Invalid", 0, 0);
        LiveVideoSEIMsgType_Invalid = liveVideoSEIMsgType;
        LiveVideoSEIMsgType liveVideoSEIMsgType2 = new LiveVideoSEIMsgType("LiveVideoSEIMsgType_Subtitle", 1, 1);
        LiveVideoSEIMsgType_Subtitle = liveVideoSEIMsgType2;
        LiveVideoSEIMsgType liveVideoSEIMsgType3 = new LiveVideoSEIMsgType("LiveVideoSEIMsgType_Product", 2, 4);
        LiveVideoSEIMsgType_Product = liveVideoSEIMsgType3;
        LiveVideoSEIMsgType liveVideoSEIMsgType4 = new LiveVideoSEIMsgType("LiveVideoSEIMsgType_ProductFlush", 3, 5);
        LiveVideoSEIMsgType_ProductFlush = liveVideoSEIMsgType4;
        LiveVideoSEIMsgType liveVideoSEIMsgType5 = new LiveVideoSEIMsgType("LiveVideoSEIMsgType_LiveContent", 4, 6);
        LiveVideoSEIMsgType_LiveContent = liveVideoSEIMsgType5;
        LiveVideoSEIMsgType liveVideoSEIMsgType6 = new LiveVideoSEIMsgType("LiveVideoSEIMsgType_LiveContentEnd", 5, 7);
        LiveVideoSEIMsgType_LiveContentEnd = liveVideoSEIMsgType6;
        LiveVideoSEIMsgType[] liveVideoSEIMsgTypeArr = {liveVideoSEIMsgType, liveVideoSEIMsgType2, liveVideoSEIMsgType3, liveVideoSEIMsgType4, liveVideoSEIMsgType5, liveVideoSEIMsgType6};
        $VALUES = liveVideoSEIMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveVideoSEIMsgTypeArr);
    }

    public static LiveVideoSEIMsgType valueOf(String str) {
        return (LiveVideoSEIMsgType) Enum.valueOf(LiveVideoSEIMsgType.class, str);
    }

    public LiveVideoSEIMsgType(String str, int i, int i2) {
        this.type = i2;
    }
}
