package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class EnterRoomDurationFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterRoomDurationFeatureLevel[] $VALUES;
    public static final EnterRoomDurationFeatureLevel InEnterRoomDuration;
    public static final EnterRoomDurationFeatureLevel LEVEL_SMART;
    public static final EnterRoomDurationFeatureLevel OutEnterRoomDuration;

    public static EnumEntries<EnterRoomDurationFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public static EnterRoomDurationFeatureLevel[] values() {
        return (EnterRoomDurationFeatureLevel[]) $VALUES.clone();
    }

    static {
        EnterRoomDurationFeatureLevel enterRoomDurationFeatureLevel = new EnterRoomDurationFeatureLevel("InEnterRoomDuration", 0);
        InEnterRoomDuration = enterRoomDurationFeatureLevel;
        EnterRoomDurationFeatureLevel enterRoomDurationFeatureLevel2 = new EnterRoomDurationFeatureLevel("OutEnterRoomDuration", 1);
        OutEnterRoomDuration = enterRoomDurationFeatureLevel2;
        EnterRoomDurationFeatureLevel enterRoomDurationFeatureLevel3 = new EnterRoomDurationFeatureLevel("LEVEL_SMART", 2);
        LEVEL_SMART = enterRoomDurationFeatureLevel3;
        EnterRoomDurationFeatureLevel[] enterRoomDurationFeatureLevelArr = {enterRoomDurationFeatureLevel, enterRoomDurationFeatureLevel2, enterRoomDurationFeatureLevel3};
        $VALUES = enterRoomDurationFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterRoomDurationFeatureLevelArr);
    }

    public static EnterRoomDurationFeatureLevel valueOf(String str) {
        return (EnterRoomDurationFeatureLevel) Enum.valueOf(EnterRoomDurationFeatureLevel.class, str);
    }

    public EnterRoomDurationFeatureLevel(String str, int i) {
    }
}
