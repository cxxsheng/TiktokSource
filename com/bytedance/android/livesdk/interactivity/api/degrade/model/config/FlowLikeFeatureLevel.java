package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class FlowLikeFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlowLikeFeatureLevel[] $VALUES;
    public static final FlowLikeFeatureLevel LEVEL_DEFAULT;
    public static final FlowLikeFeatureLevel LEVEL_FIVE;
    public static final FlowLikeFeatureLevel LEVEL_FOUR;
    public static final FlowLikeFeatureLevel LEVEL_ONE;
    public static final FlowLikeFeatureLevel LEVEL_SMART;
    public static final FlowLikeFeatureLevel LEVEL_THREE;
    public static final FlowLikeFeatureLevel LEVEL_TWO;
    public final int level;

    public static EnumEntries<FlowLikeFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static FlowLikeFeatureLevel[] values() {
        return (FlowLikeFeatureLevel[]) $VALUES.clone();
    }

    static {
        FlowLikeFeatureLevel flowLikeFeatureLevel = new FlowLikeFeatureLevel("LEVEL_DEFAULT", 0, 0);
        LEVEL_DEFAULT = flowLikeFeatureLevel;
        FlowLikeFeatureLevel flowLikeFeatureLevel2 = new FlowLikeFeatureLevel("LEVEL_ONE", 1, 100);
        LEVEL_ONE = flowLikeFeatureLevel2;
        FlowLikeFeatureLevel flowLikeFeatureLevel3 = new FlowLikeFeatureLevel("LEVEL_TWO", 2, CameraPositionSearchWaitTime.DEFAULT);
        LEVEL_TWO = flowLikeFeatureLevel3;
        FlowLikeFeatureLevel flowLikeFeatureLevel4 = new FlowLikeFeatureLevel("LEVEL_THREE", 3, 300);
        LEVEL_THREE = flowLikeFeatureLevel4;
        FlowLikeFeatureLevel flowLikeFeatureLevel5 = new FlowLikeFeatureLevel("LEVEL_FOUR", 4, 400);
        LEVEL_FOUR = flowLikeFeatureLevel5;
        FlowLikeFeatureLevel flowLikeFeatureLevel6 = new FlowLikeFeatureLevel("LEVEL_FIVE", 5, LivePhotoEditExperiments.DEFAULT);
        LEVEL_FIVE = flowLikeFeatureLevel6;
        FlowLikeFeatureLevel flowLikeFeatureLevel7 = new FlowLikeFeatureLevel("LEVEL_SMART", 6, 999);
        LEVEL_SMART = flowLikeFeatureLevel7;
        FlowLikeFeatureLevel[] flowLikeFeatureLevelArr = {flowLikeFeatureLevel, flowLikeFeatureLevel2, flowLikeFeatureLevel3, flowLikeFeatureLevel4, flowLikeFeatureLevel5, flowLikeFeatureLevel6, flowLikeFeatureLevel7};
        $VALUES = flowLikeFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flowLikeFeatureLevelArr);
    }

    public static FlowLikeFeatureLevel valueOf(String str) {
        return (FlowLikeFeatureLevel) Enum.valueOf(FlowLikeFeatureLevel.class, str);
    }

    public FlowLikeFeatureLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
