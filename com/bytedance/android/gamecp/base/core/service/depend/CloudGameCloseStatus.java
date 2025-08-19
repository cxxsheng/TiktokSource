package com.bytedance.android.gamecp.base.core.service.depend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CloudGameCloseStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloudGameCloseStatus[] $VALUES;
    public static final Companion Companion;
    public static final CloudGameCloseStatus FAIL;
    public static final CloudGameCloseStatus FAIL_EVENT_STOP;
    public static final CloudGameCloseStatus FAIL_INIT;
    public static final CloudGameCloseStatus FORCE_STOP;
    public static final CloudGameCloseStatus SUCCESS;
    public static final CloudGameCloseStatus TRIAL_TIME_OUT;
    public static final CloudGameCloseStatus USER_STOP;
    public final int status;

    public static EnumEntries<CloudGameCloseStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static CloudGameCloseStatus[] values() {
        return (CloudGameCloseStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus$Companion] */
    static {
        CloudGameCloseStatus cloudGameCloseStatus = new CloudGameCloseStatus("FAIL", 0, 0);
        FAIL = cloudGameCloseStatus;
        CloudGameCloseStatus cloudGameCloseStatus2 = new CloudGameCloseStatus("SUCCESS", 1, 1);
        SUCCESS = cloudGameCloseStatus2;
        CloudGameCloseStatus cloudGameCloseStatus3 = new CloudGameCloseStatus("TRIAL_TIME_OUT", 2, 2);
        TRIAL_TIME_OUT = cloudGameCloseStatus3;
        CloudGameCloseStatus cloudGameCloseStatus4 = new CloudGameCloseStatus("USER_STOP", 3, 3);
        USER_STOP = cloudGameCloseStatus4;
        CloudGameCloseStatus cloudGameCloseStatus5 = new CloudGameCloseStatus("FORCE_STOP", 4, 4);
        FORCE_STOP = cloudGameCloseStatus5;
        CloudGameCloseStatus cloudGameCloseStatus6 = new CloudGameCloseStatus("FAIL_INIT", 5, 5);
        FAIL_INIT = cloudGameCloseStatus6;
        CloudGameCloseStatus cloudGameCloseStatus7 = new CloudGameCloseStatus("FAIL_EVENT_STOP", 6, 6);
        FAIL_EVENT_STOP = cloudGameCloseStatus7;
        CloudGameCloseStatus[] cloudGameCloseStatusArr = {cloudGameCloseStatus, cloudGameCloseStatus2, cloudGameCloseStatus3, cloudGameCloseStatus4, cloudGameCloseStatus5, cloudGameCloseStatus6, cloudGameCloseStatus7};
        $VALUES = cloudGameCloseStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudGameCloseStatusArr);
        Companion = new Object() { // from class: com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus.Companion
            public final CloudGameCloseStatus from(Integer num) {
                for (CloudGameCloseStatus cloudGameCloseStatus8 : CloudGameCloseStatus.values()) {
                    int status = cloudGameCloseStatus8.getStatus();
                    if (num != null && status == num.intValue()) {
                        return cloudGameCloseStatus8;
                    }
                }
                return CloudGameCloseStatus.SUCCESS;
            }
        };
    }

    public static CloudGameCloseStatus valueOf(String str) {
        return (CloudGameCloseStatus) Enum.valueOf(CloudGameCloseStatus.class, str);
    }

    public CloudGameCloseStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
