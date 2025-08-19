package com.bytedance.android.live.profile.p008enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class TrackArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackArea[] $VALUES;
    public static final TrackArea BasicAreaArea;
    public static final TrackArea BottomOperatingArea;
    public static final TrackArea TagArea;
    public static final TrackArea TopWhiteArea;
    public final String paramName;

    public static EnumEntries<TrackArea> getEntries() {
        return $ENTRIES;
    }

    public final String getParamName() {
        return this.paramName;
    }

    public static TrackArea[] values() {
        return (TrackArea[]) $VALUES.clone();
    }

    static {
        TrackArea trackArea = new TrackArea("BasicAreaArea", 0, "function_list_1");
        BasicAreaArea = trackArea;
        TrackArea trackArea2 = new TrackArea("BottomOperatingArea", 1, "function_list_2");
        BottomOperatingArea = trackArea2;
        TrackArea trackArea3 = new TrackArea("TopWhiteArea", 2, "function_list_3");
        TopWhiteArea = trackArea3;
        TrackArea trackArea4 = new TrackArea("TagArea", 3, "function_list_4");
        TagArea = trackArea4;
        TrackArea[] trackAreaArr = {trackArea, trackArea2, trackArea3, trackArea4};
        $VALUES = trackAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackAreaArr);
    }

    public static TrackArea valueOf(String str) {
        return (TrackArea) Enum.valueOf(TrackArea.class, str);
    }

    public TrackArea(String str, int i, String str2) {
        this.paramName = str2;
    }
}
