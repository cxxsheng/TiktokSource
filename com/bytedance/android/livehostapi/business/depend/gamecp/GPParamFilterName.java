package com.bytedance.android.livehostapi.business.depend.gamecp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GPParamFilterName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GPParamFilterName[] $VALUES;
    public static final GPParamFilterName BIZ_INFO;
    public static final GPParamFilterName CONTENT_INFO;
    public static final GPParamFilterName GAME_INFO;
    public static final GPParamFilterName TRAFFIC_INFO;
    public static final GPParamFilterName USER_INFO;
    public final String value;

    public static EnumEntries<GPParamFilterName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GPParamFilterName[] values() {
        return (GPParamFilterName[]) $VALUES.clone();
    }

    static {
        GPParamFilterName gPParamFilterName = new GPParamFilterName("BIZ_INFO", 0, "BizInfo");
        BIZ_INFO = gPParamFilterName;
        GPParamFilterName gPParamFilterName2 = new GPParamFilterName("CONTENT_INFO", 1, "ContentInfo");
        CONTENT_INFO = gPParamFilterName2;
        GPParamFilterName gPParamFilterName3 = new GPParamFilterName("TRAFFIC_INFO", 2, "TrafficInfo");
        TRAFFIC_INFO = gPParamFilterName3;
        GPParamFilterName gPParamFilterName4 = new GPParamFilterName("GAME_INFO", 3, "GameInfo");
        GAME_INFO = gPParamFilterName4;
        GPParamFilterName gPParamFilterName5 = new GPParamFilterName("USER_INFO", 4, "UserInfo");
        USER_INFO = gPParamFilterName5;
        GPParamFilterName[] gPParamFilterNameArr = {gPParamFilterName, gPParamFilterName2, gPParamFilterName3, gPParamFilterName4, gPParamFilterName5};
        $VALUES = gPParamFilterNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gPParamFilterNameArr);
    }

    public static GPParamFilterName valueOf(String str) {
        return (GPParamFilterName) Enum.valueOf(GPParamFilterName.class, str);
    }

    public GPParamFilterName(String str, int i, String str2) {
        this.value = str2;
    }
}
