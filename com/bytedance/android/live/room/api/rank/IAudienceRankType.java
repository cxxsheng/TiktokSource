package com.bytedance.android.live.room.api.rank;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class IAudienceRankType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IAudienceRankType[] $VALUES;
    public static final IAudienceRankType LIVE_LANDSCAPE_RANK_WIDGET;
    public static final IAudienceRankType LIVE_PORTRAIT_RANK_WIDGET;

    public static EnumEntries<IAudienceRankType> getEntries() {
        return $ENTRIES;
    }

    public static IAudienceRankType[] values() {
        return (IAudienceRankType[]) $VALUES.clone();
    }

    static {
        IAudienceRankType iAudienceRankType = new IAudienceRankType("LIVE_PORTRAIT_RANK_WIDGET", 0);
        LIVE_PORTRAIT_RANK_WIDGET = iAudienceRankType;
        IAudienceRankType iAudienceRankType2 = new IAudienceRankType("LIVE_LANDSCAPE_RANK_WIDGET", 1);
        LIVE_LANDSCAPE_RANK_WIDGET = iAudienceRankType2;
        IAudienceRankType[] iAudienceRankTypeArr = {iAudienceRankType, iAudienceRankType2};
        $VALUES = iAudienceRankTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iAudienceRankTypeArr);
    }

    public static IAudienceRankType valueOf(String str) {
        return (IAudienceRankType) Enum.valueOf(IAudienceRankType.class, str);
    }

    public IAudienceRankType(String str, int i) {
    }
}
