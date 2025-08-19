package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TapLikeFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TapLikeFeatureLevel[] $VALUES;
    public static final TapLikeFeatureLevel LEVEL_DEFAULT;
    public static final TapLikeFeatureLevel LEVEL_ONE;
    public static final TapLikeFeatureLevel LEVEL_SMART;
    public static final TapLikeFeatureLevel LEVEL_THREE;
    public static final TapLikeFeatureLevel LEVEL_TWO;
    public final int level;

    public static EnumEntries<TapLikeFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static TapLikeFeatureLevel[] values() {
        return (TapLikeFeatureLevel[]) $VALUES.clone();
    }

    static {
        TapLikeFeatureLevel tapLikeFeatureLevel = new TapLikeFeatureLevel("LEVEL_DEFAULT", 0, 0);
        LEVEL_DEFAULT = tapLikeFeatureLevel;
        TapLikeFeatureLevel tapLikeFeatureLevel2 = new TapLikeFeatureLevel("LEVEL_ONE", 1, 100);
        LEVEL_ONE = tapLikeFeatureLevel2;
        TapLikeFeatureLevel tapLikeFeatureLevel3 = new TapLikeFeatureLevel("LEVEL_TWO", 2, CameraPositionSearchWaitTime.DEFAULT);
        LEVEL_TWO = tapLikeFeatureLevel3;
        TapLikeFeatureLevel tapLikeFeatureLevel4 = new TapLikeFeatureLevel("LEVEL_THREE", 3, 300);
        LEVEL_THREE = tapLikeFeatureLevel4;
        TapLikeFeatureLevel tapLikeFeatureLevel5 = new TapLikeFeatureLevel("LEVEL_SMART", 4, 999);
        LEVEL_SMART = tapLikeFeatureLevel5;
        TapLikeFeatureLevel[] tapLikeFeatureLevelArr = {tapLikeFeatureLevel, tapLikeFeatureLevel2, tapLikeFeatureLevel3, tapLikeFeatureLevel4, tapLikeFeatureLevel5};
        $VALUES = tapLikeFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tapLikeFeatureLevelArr);
    }

    public static TapLikeFeatureLevel valueOf(String str) {
        return (TapLikeFeatureLevel) Enum.valueOf(TapLikeFeatureLevel.class, str);
    }

    public TapLikeFeatureLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
