package com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame;

import X.C774510UJq;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveCloudGameCloseStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveCloudGameCloseStatus[] $VALUES;
    public static final C774510UJq Companion;
    public static final LiveCloudGameCloseStatus FAIL;
    public static final LiveCloudGameCloseStatus FORCE_STOP;
    public static final LiveCloudGameCloseStatus SUCCESS;
    public static final LiveCloudGameCloseStatus TRIAL_TIME_OUT;
    public static final LiveCloudGameCloseStatus USER_STOP;
    public final int status;

    public static EnumEntries<LiveCloudGameCloseStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static LiveCloudGameCloseStatus[] values() {
        return (LiveCloudGameCloseStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0UJq] */
    static {
        LiveCloudGameCloseStatus liveCloudGameCloseStatus = new LiveCloudGameCloseStatus("FAIL", 0, 0);
        FAIL = liveCloudGameCloseStatus;
        LiveCloudGameCloseStatus liveCloudGameCloseStatus2 = new LiveCloudGameCloseStatus("SUCCESS", 1, 1);
        SUCCESS = liveCloudGameCloseStatus2;
        LiveCloudGameCloseStatus liveCloudGameCloseStatus3 = new LiveCloudGameCloseStatus("TRIAL_TIME_OUT", 2, 2);
        TRIAL_TIME_OUT = liveCloudGameCloseStatus3;
        LiveCloudGameCloseStatus liveCloudGameCloseStatus4 = new LiveCloudGameCloseStatus("USER_STOP", 3, 3);
        USER_STOP = liveCloudGameCloseStatus4;
        LiveCloudGameCloseStatus liveCloudGameCloseStatus5 = new LiveCloudGameCloseStatus("FORCE_STOP", 4, 4);
        FORCE_STOP = liveCloudGameCloseStatus5;
        LiveCloudGameCloseStatus[] liveCloudGameCloseStatusArr = {liveCloudGameCloseStatus, liveCloudGameCloseStatus2, liveCloudGameCloseStatus3, liveCloudGameCloseStatus4, liveCloudGameCloseStatus5};
        $VALUES = liveCloudGameCloseStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveCloudGameCloseStatusArr);
        Companion = new Object() { // from class: X.0UJq
        };
    }

    public static LiveCloudGameCloseStatus valueOf(String str) {
        return (LiveCloudGameCloseStatus) Enum.valueOf(LiveCloudGameCloseStatus.class, str);
    }

    public LiveCloudGameCloseStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
