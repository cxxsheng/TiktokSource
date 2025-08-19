package com.bytedance.android.live.browser.jsbridge.state.annieStatic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class CacheStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheStatus[] $VALUES;
    public static final CacheStatus HIT_CACHE;
    public static final CacheStatus ILLEGAL_KEY;
    public static final CacheStatus INVALID_CACHE;
    public static final CacheStatus MISS_CACHE;
    public static final CacheStatus NOT_IN_ALLOW_LIST;
    public static final CacheStatus OTHER_ERROR;
    public static final CacheStatus READ_ERROR;
    public final int code;

    public static EnumEntries<CacheStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static CacheStatus[] values() {
        return (CacheStatus[]) $VALUES.clone();
    }

    static {
        CacheStatus cacheStatus = new CacheStatus("HIT_CACHE", 0, 1);
        HIT_CACHE = cacheStatus;
        CacheStatus cacheStatus2 = new CacheStatus("MISS_CACHE", 1, -1);
        MISS_CACHE = cacheStatus2;
        CacheStatus cacheStatus3 = new CacheStatus("ILLEGAL_KEY", 2, -2);
        ILLEGAL_KEY = cacheStatus3;
        CacheStatus cacheStatus4 = new CacheStatus("READ_ERROR", 3, -3);
        READ_ERROR = cacheStatus4;
        CacheStatus cacheStatus5 = new CacheStatus("INVALID_CACHE", 4, -4);
        INVALID_CACHE = cacheStatus5;
        CacheStatus cacheStatus6 = new CacheStatus("NOT_IN_ALLOW_LIST", 5, -5);
        NOT_IN_ALLOW_LIST = cacheStatus6;
        CacheStatus cacheStatus7 = new CacheStatus("OTHER_ERROR", 6, -1000);
        OTHER_ERROR = cacheStatus7;
        CacheStatus[] cacheStatusArr = {cacheStatus, cacheStatus2, cacheStatus3, cacheStatus4, cacheStatus5, cacheStatus6, cacheStatus7};
        $VALUES = cacheStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheStatusArr);
    }

    public static CacheStatus valueOf(String str) {
        return (CacheStatus) Enum.valueOf(CacheStatus.class, str);
    }

    public CacheStatus(String str, int i, int i2) {
        this.code = i2;
    }
}
