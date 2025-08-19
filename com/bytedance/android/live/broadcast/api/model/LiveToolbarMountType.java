package com.bytedance.android.live.broadcast.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveToolbarMountType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveToolbarMountType[] $VALUES;
    public static final LiveToolbarMountType AUTO;
    public static final LiveToolbarMountType MANUAL;
    public static final LiveToolbarMountType MANUAL_AND_AUTO;
    public final int value;

    public static EnumEntries<LiveToolbarMountType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LiveToolbarMountType[] values() {
        return (LiveToolbarMountType[]) $VALUES.clone();
    }

    static {
        LiveToolbarMountType liveToolbarMountType = new LiveToolbarMountType("MANUAL", 0, 1);
        MANUAL = liveToolbarMountType;
        LiveToolbarMountType liveToolbarMountType2 = new LiveToolbarMountType("AUTO", 1, 2);
        AUTO = liveToolbarMountType2;
        LiveToolbarMountType liveToolbarMountType3 = new LiveToolbarMountType("MANUAL_AND_AUTO", 2, 3);
        MANUAL_AND_AUTO = liveToolbarMountType3;
        LiveToolbarMountType[] liveToolbarMountTypeArr = {liveToolbarMountType, liveToolbarMountType2, liveToolbarMountType3};
        $VALUES = liveToolbarMountTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveToolbarMountTypeArr);
    }

    public static LiveToolbarMountType valueOf(String str) {
        return (LiveToolbarMountType) Enum.valueOf(LiveToolbarMountType.class, str);
    }

    public LiveToolbarMountType(String str, int i, int i2) {
        this.value = i2;
    }
}
