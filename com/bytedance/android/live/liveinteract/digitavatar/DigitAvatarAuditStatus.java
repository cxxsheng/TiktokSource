package com.bytedance.android.live.liveinteract.digitavatar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class DigitAvatarAuditStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DigitAvatarAuditStatus[] $VALUES;
    public static final DigitAvatarAuditStatus AUDITING;
    public static final DigitAvatarAuditStatus NOT_PASS;
    public static final DigitAvatarAuditStatus PASS;
    public final int statusValue;

    public static EnumEntries<DigitAvatarAuditStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatusValue() {
        return this.statusValue;
    }

    public static DigitAvatarAuditStatus[] values() {
        return (DigitAvatarAuditStatus[]) $VALUES.clone();
    }

    static {
        DigitAvatarAuditStatus digitAvatarAuditStatus = new DigitAvatarAuditStatus("PASS", 0, 2);
        PASS = digitAvatarAuditStatus;
        DigitAvatarAuditStatus digitAvatarAuditStatus2 = new DigitAvatarAuditStatus("NOT_PASS", 1, 3);
        NOT_PASS = digitAvatarAuditStatus2;
        DigitAvatarAuditStatus digitAvatarAuditStatus3 = new DigitAvatarAuditStatus("AUDITING", 2, 1);
        AUDITING = digitAvatarAuditStatus3;
        DigitAvatarAuditStatus[] digitAvatarAuditStatusArr = {digitAvatarAuditStatus, digitAvatarAuditStatus2, digitAvatarAuditStatus3};
        $VALUES = digitAvatarAuditStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(digitAvatarAuditStatusArr);
    }

    public static DigitAvatarAuditStatus valueOf(String str) {
        return (DigitAvatarAuditStatus) Enum.valueOf(DigitAvatarAuditStatus.class, str);
    }

    public DigitAvatarAuditStatus(String str, int i, int i2) {
        this.statusValue = i2;
    }
}
