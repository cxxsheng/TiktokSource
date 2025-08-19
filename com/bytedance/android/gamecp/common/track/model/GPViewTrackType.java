package com.bytedance.android.gamecp.common.track.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GPViewTrackType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GPViewTrackType[] $VALUES;
    public static final GPViewTrackType CHILD_VIEW;
    public static final GPViewTrackType ROOT_VIEW;

    public static EnumEntries<GPViewTrackType> getEntries() {
        return $ENTRIES;
    }

    public static GPViewTrackType[] values() {
        return (GPViewTrackType[]) $VALUES.clone();
    }

    static {
        GPViewTrackType gPViewTrackType = new GPViewTrackType("ROOT_VIEW", 0);
        ROOT_VIEW = gPViewTrackType;
        GPViewTrackType gPViewTrackType2 = new GPViewTrackType("CHILD_VIEW", 1);
        CHILD_VIEW = gPViewTrackType2;
        GPViewTrackType[] gPViewTrackTypeArr = {gPViewTrackType, gPViewTrackType2};
        $VALUES = gPViewTrackTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gPViewTrackTypeArr);
    }

    public static GPViewTrackType valueOf(String str) {
        return (GPViewTrackType) Enum.valueOf(GPViewTrackType.class, str);
    }

    public GPViewTrackType(String str, int i) {
    }
}
