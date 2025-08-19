package com.bytedance.android.live.revlink.link.core.layoutstatus;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MainBackupStreamStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MainBackupStreamStatus[] $VALUES;
    public static final MainBackupStreamStatus BACKUP_FLAG_WITH_BACKUP_LINK_ID;
    public static final MainBackupStreamStatus BACKUP_FLAG_WITH_MAIN_LINK_ID;
    public static final MainBackupStreamStatus MAIN_FLAG_WITH_BACKUP_LINK_ID;
    public static final MainBackupStreamStatus MAIN_FLAG_WITH_MAIN_LINK_ID;

    public static EnumEntries<MainBackupStreamStatus> getEntries() {
        return $ENTRIES;
    }

    public static MainBackupStreamStatus[] values() {
        return (MainBackupStreamStatus[]) $VALUES.clone();
    }

    public final String getRefreshReason() {
        if (this == MAIN_FLAG_WITH_MAIN_LINK_ID) {
            return "handleRefreshMainStream";
        }
        if (this == BACKUP_FLAG_WITH_BACKUP_LINK_ID) {
            return "handleRefreshBackStream";
        }
        if (this == MAIN_FLAG_WITH_BACKUP_LINK_ID) {
            return "MAIN_FLAG_WITH_BACKUP_LINK_ID";
        }
        if (this == BACKUP_FLAG_WITH_MAIN_LINK_ID) {
            return "BACKUP_FLAG_WITH_MAIN_LINK_ID";
        }
        return "";
    }

    static {
        MainBackupStreamStatus mainBackupStreamStatus = new MainBackupStreamStatus("BACKUP_FLAG_WITH_MAIN_LINK_ID", 0);
        BACKUP_FLAG_WITH_MAIN_LINK_ID = mainBackupStreamStatus;
        MainBackupStreamStatus mainBackupStreamStatus2 = new MainBackupStreamStatus("MAIN_FLAG_WITH_BACKUP_LINK_ID", 1);
        MAIN_FLAG_WITH_BACKUP_LINK_ID = mainBackupStreamStatus2;
        MainBackupStreamStatus mainBackupStreamStatus3 = new MainBackupStreamStatus("MAIN_FLAG_WITH_MAIN_LINK_ID", 2);
        MAIN_FLAG_WITH_MAIN_LINK_ID = mainBackupStreamStatus3;
        MainBackupStreamStatus mainBackupStreamStatus4 = new MainBackupStreamStatus("BACKUP_FLAG_WITH_BACKUP_LINK_ID", 3);
        BACKUP_FLAG_WITH_BACKUP_LINK_ID = mainBackupStreamStatus4;
        MainBackupStreamStatus[] mainBackupStreamStatusArr = {mainBackupStreamStatus, mainBackupStreamStatus2, mainBackupStreamStatus3, mainBackupStreamStatus4};
        $VALUES = mainBackupStreamStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mainBackupStreamStatusArr);
    }

    public static MainBackupStreamStatus valueOf(String str) {
        return (MainBackupStreamStatus) Enum.valueOf(MainBackupStreamStatus.class, str);
    }

    public MainBackupStreamStatus(String str, int i) {
    }
}
