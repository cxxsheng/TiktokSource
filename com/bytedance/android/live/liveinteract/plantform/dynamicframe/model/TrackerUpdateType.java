package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class TrackerUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackerUpdateType[] $VALUES;
    public static final TrackerUpdateType ADD;
    public static final TrackerUpdateType REMOVE;

    public static EnumEntries<TrackerUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static TrackerUpdateType[] values() {
        return (TrackerUpdateType[]) $VALUES.clone();
    }

    static {
        TrackerUpdateType trackerUpdateType = new TrackerUpdateType("ADD", 0);
        ADD = trackerUpdateType;
        TrackerUpdateType trackerUpdateType2 = new TrackerUpdateType("REMOVE", 1);
        REMOVE = trackerUpdateType2;
        TrackerUpdateType[] trackerUpdateTypeArr = {trackerUpdateType, trackerUpdateType2};
        $VALUES = trackerUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackerUpdateTypeArr);
    }

    public static TrackerUpdateType valueOf(String str) {
        return (TrackerUpdateType) Enum.valueOf(TrackerUpdateType.class, str);
    }

    public TrackerUpdateType(String str, int i) {
    }
}
