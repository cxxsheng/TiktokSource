package com.bytedance.android.live.profit.format.voicechat.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class CloseReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloseReason[] $VALUES;
    public static final CloseReason COUNT_DOWN;
    public static final CloseReason OTHER;
    public static final CloseReason UNKNOWN;
    public static final CloseReason USER_CLOSE;
    public final int type;

    public static EnumEntries<CloseReason> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CloseReason[] values() {
        return (CloseReason[]) $VALUES.clone();
    }

    static {
        CloseReason closeReason = new CloseReason("UNKNOWN", 0, 0);
        UNKNOWN = closeReason;
        CloseReason closeReason2 = new CloseReason("COUNT_DOWN", 1, 1);
        COUNT_DOWN = closeReason2;
        CloseReason closeReason3 = new CloseReason("USER_CLOSE", 2, 2);
        USER_CLOSE = closeReason3;
        CloseReason closeReason4 = new CloseReason("OTHER", 3, 3);
        OTHER = closeReason4;
        CloseReason[] closeReasonArr = {closeReason, closeReason2, closeReason3, closeReason4};
        $VALUES = closeReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(closeReasonArr);
    }

    public static CloseReason valueOf(String str) {
        return (CloseReason) Enum.valueOf(CloseReason.class, str);
    }

    public CloseReason(String str, int i, int i2) {
        this.type = i2;
    }
}
