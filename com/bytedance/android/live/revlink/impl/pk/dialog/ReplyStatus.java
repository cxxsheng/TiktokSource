package com.bytedance.android.live.revlink.impl.pk.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ReplyStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplyStatus[] $VALUES;
    public static final ReplyStatus Accept;
    public static final ReplyStatus RefuseByTimeOut;
    public static final ReplyStatus Reject;
    public static final ReplyStatus Undefined;
    public final int value;

    public static EnumEntries<ReplyStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ReplyStatus[] values() {
        return (ReplyStatus[]) $VALUES.clone();
    }

    static {
        ReplyStatus replyStatus = new ReplyStatus("Undefined", 0, 0);
        Undefined = replyStatus;
        ReplyStatus replyStatus2 = new ReplyStatus("Accept", 1, 1);
        Accept = replyStatus2;
        ReplyStatus replyStatus3 = new ReplyStatus("Reject", 2, 2);
        Reject = replyStatus3;
        ReplyStatus replyStatus4 = new ReplyStatus("RefuseByTimeOut", 3, 5);
        RefuseByTimeOut = replyStatus4;
        ReplyStatus[] replyStatusArr = {replyStatus, replyStatus2, replyStatus3, replyStatus4};
        $VALUES = replyStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replyStatusArr);
    }

    public static ReplyStatus valueOf(String str) {
        return (ReplyStatus) Enum.valueOf(ReplyStatus.class, str);
    }

    public ReplyStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
