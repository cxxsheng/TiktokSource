package com.bytedance.android.livehostapi.business.depend.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MatchRecordStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MatchRecordStatus[] $VALUES;
    public static final MatchRecordStatus CANCEL;
    public static final MatchRecordStatus FAIL;
    public static final MatchRecordStatus FINISH;
    public static final MatchRecordStatus PROGRESS;
    public static final MatchRecordStatus START;
    public static final MatchRecordStatus SUCCESS;
    public static final MatchRecordStatus UNKONW;
    public final int status;

    public static EnumEntries<MatchRecordStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static MatchRecordStatus[] values() {
        return (MatchRecordStatus[]) $VALUES.clone();
    }

    static {
        MatchRecordStatus matchRecordStatus = new MatchRecordStatus("UNKONW", 0, 0);
        UNKONW = matchRecordStatus;
        MatchRecordStatus matchRecordStatus2 = new MatchRecordStatus("FINISH", 1, 1);
        FINISH = matchRecordStatus2;
        MatchRecordStatus matchRecordStatus3 = new MatchRecordStatus("FAIL", 2, 2);
        FAIL = matchRecordStatus3;
        MatchRecordStatus matchRecordStatus4 = new MatchRecordStatus("CANCEL", 3, 3);
        CANCEL = matchRecordStatus4;
        MatchRecordStatus matchRecordStatus5 = new MatchRecordStatus("SUCCESS", 4, 4);
        SUCCESS = matchRecordStatus5;
        MatchRecordStatus matchRecordStatus6 = new MatchRecordStatus("START", 5, 5);
        START = matchRecordStatus6;
        MatchRecordStatus matchRecordStatus7 = new MatchRecordStatus("PROGRESS", 6, 6);
        PROGRESS = matchRecordStatus7;
        MatchRecordStatus[] matchRecordStatusArr = {matchRecordStatus, matchRecordStatus2, matchRecordStatus3, matchRecordStatus4, matchRecordStatus5, matchRecordStatus6, matchRecordStatus7};
        $VALUES = matchRecordStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(matchRecordStatusArr);
    }

    public static MatchRecordStatus valueOf(String str) {
        return (MatchRecordStatus) Enum.valueOf(MatchRecordStatus.class, str);
    }

    public MatchRecordStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
