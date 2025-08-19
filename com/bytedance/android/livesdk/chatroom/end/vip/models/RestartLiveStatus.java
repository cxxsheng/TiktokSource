package com.bytedance.android.livesdk.chatroom.end.vip.models;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RestartLiveStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RestartLiveStatus[] $VALUES;
    public static final RestartLiveStatus ERROR;
    public static final RestartLiveStatus STREAMING;
    public static final RestartLiveStatus TIMEOUT;
    public static final RestartLiveStatus WAITING;

    public static EnumEntries<RestartLiveStatus> getEntries() {
        return $ENTRIES;
    }

    public static RestartLiveStatus[] values() {
        return (RestartLiveStatus[]) $VALUES.clone();
    }

    static {
        RestartLiveStatus restartLiveStatus = new RestartLiveStatus("WAITING", 0);
        WAITING = restartLiveStatus;
        RestartLiveStatus restartLiveStatus2 = new RestartLiveStatus("STREAMING", 1);
        STREAMING = restartLiveStatus2;
        RestartLiveStatus restartLiveStatus3 = new RestartLiveStatus("ERROR", 2);
        ERROR = restartLiveStatus3;
        RestartLiveStatus restartLiveStatus4 = new RestartLiveStatus("TIMEOUT", 3);
        TIMEOUT = restartLiveStatus4;
        RestartLiveStatus[] restartLiveStatusArr = {restartLiveStatus, restartLiveStatus2, restartLiveStatus3, restartLiveStatus4};
        $VALUES = restartLiveStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(restartLiveStatusArr);
    }

    public static RestartLiveStatus valueOf(String str) {
        return (RestartLiveStatus) Enum.valueOf(RestartLiveStatus.class, str);
    }

    public RestartLiveStatus(String str, int i) {
    }
}
