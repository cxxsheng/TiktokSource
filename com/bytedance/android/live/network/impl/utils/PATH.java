package com.bytedance.android.live.network.impl.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PATH {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PATH[] $VALUES;
    public static final PATH WEBCAST_FEED_PATH;
    public final String path = "webcast_feed";
    public final String desc = "直播内流接口";

    public static EnumEntries<PATH> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getPath() {
        return this.path;
    }

    public static PATH[] values() {
        return (PATH[]) $VALUES.clone();
    }

    static {
        PATH path = new PATH();
        WEBCAST_FEED_PATH = path;
        PATH[] pathArr = {path};
        $VALUES = pathArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pathArr);
    }

    public static PATH valueOf(String str) {
        return (PATH) Enum.valueOf(PATH.class, str);
    }
}
