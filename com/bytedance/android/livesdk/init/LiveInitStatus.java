package com.bytedance.android.livesdk.init;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveInitStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveInitStatus[] $VALUES;
    public static final LiveInitStatus INITED;
    public static final LiveInitStatus INITING;
    public static final LiveInitStatus NOT_INIT;

    public static EnumEntries<LiveInitStatus> getEntries() {
        return $ENTRIES;
    }

    public static LiveInitStatus[] values() {
        return (LiveInitStatus[]) $VALUES.clone();
    }

    static {
        LiveInitStatus liveInitStatus = new LiveInitStatus("NOT_INIT", 0);
        NOT_INIT = liveInitStatus;
        LiveInitStatus liveInitStatus2 = new LiveInitStatus("INITING", 1);
        INITING = liveInitStatus2;
        LiveInitStatus liveInitStatus3 = new LiveInitStatus("INITED", 2);
        INITED = liveInitStatus3;
        LiveInitStatus[] liveInitStatusArr = {liveInitStatus, liveInitStatus2, liveInitStatus3};
        $VALUES = liveInitStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveInitStatusArr);
    }

    public static LiveInitStatus valueOf(String str) {
        return (LiveInitStatus) Enum.valueOf(LiveInitStatus.class, str);
    }

    public LiveInitStatus(String str, int i) {
    }
}
