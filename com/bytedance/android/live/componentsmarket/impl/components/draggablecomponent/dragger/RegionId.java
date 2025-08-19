package com.bytedance.android.live.componentsmarket.impl.components.draggablecomponent.dragger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RegionId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RegionId[] $VALUES;
    public static final RegionId A;
    public static final RegionId B;
    public final String id;

    public static EnumEntries<RegionId> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static RegionId[] values() {
        return (RegionId[]) $VALUES.clone();
    }

    static {
        RegionId regionId = new RegionId("A", 0, "A");
        A = regionId;
        RegionId regionId2 = new RegionId("B", 1, "B");
        B = regionId2;
        RegionId[] regionIdArr = {regionId, regionId2};
        $VALUES = regionIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(regionIdArr);
    }

    public static RegionId valueOf(String str) {
        return (RegionId) Enum.valueOf(RegionId.class, str);
    }

    public RegionId(String str, int i, String str2) {
        this.id = str2;
    }
}
