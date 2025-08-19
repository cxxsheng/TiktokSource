package com.bytedance.android.live.base.model.moreliveentrance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveTabForceRefreshStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveTabForceRefreshStyle[] $VALUES;
    public static final LiveTabForceRefreshStyle NO_OP;
    public static final LiveTabForceRefreshStyle REFRESH_FEED_ONLY;
    public static final LiveTabForceRefreshStyle REFRESH_FULL;
    public static final LiveTabForceRefreshStyle REFRESH_REVISIT_ONLY;
    public final int styleType;

    public static EnumEntries<LiveTabForceRefreshStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public static LiveTabForceRefreshStyle[] values() {
        return (LiveTabForceRefreshStyle[]) $VALUES.clone();
    }

    static {
        LiveTabForceRefreshStyle liveTabForceRefreshStyle = new LiveTabForceRefreshStyle("NO_OP", 0, -1);
        NO_OP = liveTabForceRefreshStyle;
        LiveTabForceRefreshStyle liveTabForceRefreshStyle2 = new LiveTabForceRefreshStyle("REFRESH_FULL", 1, 0);
        REFRESH_FULL = liveTabForceRefreshStyle2;
        LiveTabForceRefreshStyle liveTabForceRefreshStyle3 = new LiveTabForceRefreshStyle("REFRESH_REVISIT_ONLY", 2, 1);
        REFRESH_REVISIT_ONLY = liveTabForceRefreshStyle3;
        LiveTabForceRefreshStyle liveTabForceRefreshStyle4 = new LiveTabForceRefreshStyle("REFRESH_FEED_ONLY", 3, 2);
        REFRESH_FEED_ONLY = liveTabForceRefreshStyle4;
        LiveTabForceRefreshStyle[] liveTabForceRefreshStyleArr = {liveTabForceRefreshStyle, liveTabForceRefreshStyle2, liveTabForceRefreshStyle3, liveTabForceRefreshStyle4};
        $VALUES = liveTabForceRefreshStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTabForceRefreshStyleArr);
    }

    public static LiveTabForceRefreshStyle valueOf(String str) {
        return (LiveTabForceRefreshStyle) Enum.valueOf(LiveTabForceRefreshStyle.class, str);
    }

    public LiveTabForceRefreshStyle(String str, int i, int i2) {
        this.styleType = i2;
    }
}
