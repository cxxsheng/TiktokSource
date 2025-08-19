package com.bytedance.android.live.profit.lottery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ParticipateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ParticipateStatus[] $VALUES;
    public static final ParticipateStatus CHOOSEEND;
    public static final ParticipateStatus CHOOSEING;
    public static final ParticipateStatus ISLUCKY;
    public static final ParticipateStatus NOTPARTICIPATED;
    public static final ParticipateStatus PARTICIPATED;
    public static final ParticipateStatus PARTICIPATEINSUCCESS;
    public static final ParticipateStatus UNKNOWN;
    public final int status;

    public static EnumEntries<ParticipateStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static ParticipateStatus[] values() {
        return (ParticipateStatus[]) $VALUES.clone();
    }

    static {
        ParticipateStatus participateStatus = new ParticipateStatus("UNKNOWN", 0, 0);
        UNKNOWN = participateStatus;
        ParticipateStatus participateStatus2 = new ParticipateStatus("NOTPARTICIPATED", 1, 1);
        NOTPARTICIPATED = participateStatus2;
        ParticipateStatus participateStatus3 = new ParticipateStatus("PARTICIPATEINSUCCESS", 2, 2);
        PARTICIPATEINSUCCESS = participateStatus3;
        ParticipateStatus participateStatus4 = new ParticipateStatus("ISLUCKY", 3, 3);
        ISLUCKY = participateStatus4;
        ParticipateStatus participateStatus5 = new ParticipateStatus("PARTICIPATED", 4, 4);
        PARTICIPATED = participateStatus5;
        ParticipateStatus participateStatus6 = new ParticipateStatus("CHOOSEING", 5, 5);
        CHOOSEING = participateStatus6;
        ParticipateStatus participateStatus7 = new ParticipateStatus("CHOOSEEND", 6, 6);
        CHOOSEEND = participateStatus7;
        ParticipateStatus[] participateStatusArr = {participateStatus, participateStatus2, participateStatus3, participateStatus4, participateStatus5, participateStatus6, participateStatus7};
        $VALUES = participateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(participateStatusArr);
    }

    public static ParticipateStatus valueOf(String str) {
        return (ParticipateStatus) Enum.valueOf(ParticipateStatus.class, str);
    }

    public ParticipateStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
