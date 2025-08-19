package com.bytedance.android.live.room.api.experience.perf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LivePerfBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePerfBizType[] $VALUES;
    public static final LivePerfBizType Degrade;
    public static final LivePerfBizType Enhance;
    public static final LivePerfBizType Normal;

    public static EnumEntries<LivePerfBizType> getEntries() {
        return $ENTRIES;
    }

    public static LivePerfBizType[] values() {
        return (LivePerfBizType[]) $VALUES.clone();
    }

    static {
        LivePerfBizType livePerfBizType = new LivePerfBizType("Degrade", 0);
        Degrade = livePerfBizType;
        LivePerfBizType livePerfBizType2 = new LivePerfBizType("Normal", 1);
        Normal = livePerfBizType2;
        LivePerfBizType livePerfBizType3 = new LivePerfBizType("Enhance", 2);
        Enhance = livePerfBizType3;
        LivePerfBizType[] livePerfBizTypeArr = {livePerfBizType, livePerfBizType2, livePerfBizType3};
        $VALUES = livePerfBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePerfBizTypeArr);
    }

    public static LivePerfBizType valueOf(String str) {
        return (LivePerfBizType) Enum.valueOf(LivePerfBizType.class, str);
    }

    public LivePerfBizType(String str, int i) {
    }
}
