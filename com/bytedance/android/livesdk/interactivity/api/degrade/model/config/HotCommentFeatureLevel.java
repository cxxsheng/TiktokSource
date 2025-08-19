package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class HotCommentFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HotCommentFeatureLevel[] $VALUES;
    public static final HotCommentFeatureLevel LEVEL_DEFAULT;
    public static final HotCommentFeatureLevel LEVEL_ONE;
    public static final HotCommentFeatureLevel LEVEL_SMART;
    public static final HotCommentFeatureLevel LEVEL_TWO;
    public final int level;

    public static EnumEntries<HotCommentFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static HotCommentFeatureLevel[] values() {
        return (HotCommentFeatureLevel[]) $VALUES.clone();
    }

    static {
        HotCommentFeatureLevel hotCommentFeatureLevel = new HotCommentFeatureLevel("LEVEL_DEFAULT", 0, 0);
        LEVEL_DEFAULT = hotCommentFeatureLevel;
        HotCommentFeatureLevel hotCommentFeatureLevel2 = new HotCommentFeatureLevel("LEVEL_ONE", 1, 100);
        LEVEL_ONE = hotCommentFeatureLevel2;
        HotCommentFeatureLevel hotCommentFeatureLevel3 = new HotCommentFeatureLevel("LEVEL_TWO", 2, CameraPositionSearchWaitTime.DEFAULT);
        LEVEL_TWO = hotCommentFeatureLevel3;
        HotCommentFeatureLevel hotCommentFeatureLevel4 = new HotCommentFeatureLevel("LEVEL_SMART", 3, 999);
        LEVEL_SMART = hotCommentFeatureLevel4;
        HotCommentFeatureLevel[] hotCommentFeatureLevelArr = {hotCommentFeatureLevel, hotCommentFeatureLevel2, hotCommentFeatureLevel3, hotCommentFeatureLevel4};
        $VALUES = hotCommentFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hotCommentFeatureLevelArr);
    }

    public static HotCommentFeatureLevel valueOf(String str) {
        return (HotCommentFeatureLevel) Enum.valueOf(HotCommentFeatureLevel.class, str);
    }

    public HotCommentFeatureLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
