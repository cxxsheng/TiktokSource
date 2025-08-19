package com.bytedance.android.live.room.api.playopt.topspeed.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LivePrefStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePrefStatus[] $VALUES;
    public static final LivePrefStatus PREF_MEDIUM;
    public static final LivePrefStatus PREF_NORMAL;
    public static final LivePrefStatus PREF_SERIOUS;
    public final int code;

    public static EnumEntries<LivePrefStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static LivePrefStatus[] values() {
        return (LivePrefStatus[]) $VALUES.clone();
    }

    static {
        LivePrefStatus livePrefStatus = new LivePrefStatus("PREF_NORMAL", 0, 0);
        PREF_NORMAL = livePrefStatus;
        LivePrefStatus livePrefStatus2 = new LivePrefStatus("PREF_MEDIUM", 1, -1);
        PREF_MEDIUM = livePrefStatus2;
        LivePrefStatus livePrefStatus3 = new LivePrefStatus("PREF_SERIOUS", 2, -2);
        PREF_SERIOUS = livePrefStatus3;
        LivePrefStatus[] livePrefStatusArr = {livePrefStatus, livePrefStatus2, livePrefStatus3};
        $VALUES = livePrefStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePrefStatusArr);
    }

    public static LivePrefStatus valueOf(String str) {
        return (LivePrefStatus) Enum.valueOf(LivePrefStatus.class, str);
    }

    public LivePrefStatus(String str, int i, int i2) {
        this.code = i2;
    }
}
