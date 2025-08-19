package com.bytedance.android.gamecp.common.track;

import X.C19613311hg;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GPCommonFilterName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GPCommonFilterName[] $VALUES;
    public static final GPCommonFilterName BIZ_INFO;
    public static final GPCommonFilterName CONTENT_INFO;
    public static final C19613311hg Companion;
    public static final GPCommonFilterName GAME_INFO;
    public static final GPCommonFilterName TRAFFIC_INFO;
    public static final GPCommonFilterName USER_INFO;
    public static final GPCommonFilterName VIEW_TRACK_INFO;
    public final String value;

    public static EnumEntries<GPCommonFilterName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GPCommonFilterName[] values() {
        return (GPCommonFilterName[]) $VALUES.clone();
    }

    static {
        GPCommonFilterName gPCommonFilterName = new GPCommonFilterName("BIZ_INFO", 0, "BizInfo");
        BIZ_INFO = gPCommonFilterName;
        GPCommonFilterName gPCommonFilterName2 = new GPCommonFilterName("CONTENT_INFO", 1, "ContentInfo");
        CONTENT_INFO = gPCommonFilterName2;
        GPCommonFilterName gPCommonFilterName3 = new GPCommonFilterName("TRAFFIC_INFO", 2, "TrafficInfo");
        TRAFFIC_INFO = gPCommonFilterName3;
        GPCommonFilterName gPCommonFilterName4 = new GPCommonFilterName("GAME_INFO", 3, "GameInfo");
        GAME_INFO = gPCommonFilterName4;
        GPCommonFilterName gPCommonFilterName5 = new GPCommonFilterName("USER_INFO", 4, "UserInfo");
        USER_INFO = gPCommonFilterName5;
        GPCommonFilterName gPCommonFilterName6 = new GPCommonFilterName("VIEW_TRACK_INFO", 5, "ViewTrackInfo");
        VIEW_TRACK_INFO = gPCommonFilterName6;
        GPCommonFilterName[] gPCommonFilterNameArr = {gPCommonFilterName, gPCommonFilterName2, gPCommonFilterName3, gPCommonFilterName4, gPCommonFilterName5, gPCommonFilterName6};
        $VALUES = gPCommonFilterNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gPCommonFilterNameArr);
        Companion = new C19613311hg();
    }

    public static GPCommonFilterName valueOf(String str) {
        return (GPCommonFilterName) Enum.valueOf(GPCommonFilterName.class, str);
    }

    public GPCommonFilterName(String str, int i, String str2) {
        this.value = str2;
    }
}
