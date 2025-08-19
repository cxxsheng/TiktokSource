package com.bytedance.android.live.room.discovery.drawer.processor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveEntranceStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveEntranceStatus[] $VALUES;
    public static final LiveEntranceStatus DISPLAYING;
    public static final LiveEntranceStatus DISPLAY_COMPLETED;
    public static final LiveEntranceStatus DISPLAY_ERROR;
    public static final LiveEntranceStatus DISPLAY_POST_INTERCEPT;
    public static final LiveEntranceStatus NOT_DISPLAYED;

    public static EnumEntries<LiveEntranceStatus> getEntries() {
        return $ENTRIES;
    }

    public static LiveEntranceStatus[] values() {
        return (LiveEntranceStatus[]) $VALUES.clone();
    }

    static {
        LiveEntranceStatus liveEntranceStatus = new LiveEntranceStatus("NOT_DISPLAYED", 0);
        NOT_DISPLAYED = liveEntranceStatus;
        LiveEntranceStatus liveEntranceStatus2 = new LiveEntranceStatus("DISPLAYING", 1);
        DISPLAYING = liveEntranceStatus2;
        LiveEntranceStatus liveEntranceStatus3 = new LiveEntranceStatus("DISPLAY_COMPLETED", 2);
        DISPLAY_COMPLETED = liveEntranceStatus3;
        LiveEntranceStatus liveEntranceStatus4 = new LiveEntranceStatus("DISPLAY_ERROR", 3);
        DISPLAY_ERROR = liveEntranceStatus4;
        LiveEntranceStatus liveEntranceStatus5 = new LiveEntranceStatus("DISPLAY_POST_INTERCEPT", 4);
        DISPLAY_POST_INTERCEPT = liveEntranceStatus5;
        LiveEntranceStatus[] liveEntranceStatusArr = {liveEntranceStatus, liveEntranceStatus2, liveEntranceStatus3, liveEntranceStatus4, liveEntranceStatus5};
        $VALUES = liveEntranceStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveEntranceStatusArr);
    }

    public static LiveEntranceStatus valueOf(String str) {
        return (LiveEntranceStatus) Enum.valueOf(LiveEntranceStatus.class, str);
    }

    public LiveEntranceStatus(String str, int i) {
    }
}
