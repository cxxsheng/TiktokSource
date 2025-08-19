package com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DiscardReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiscardReason[] $VALUES;
    public static final DiscardReason CONFLICT;
    public static final DiscardReason EXPIRED;
    public static final DiscardReason INVALID;
    public static final DiscardReason UNKNOW;

    public static EnumEntries<DiscardReason> getEntries() {
        return $ENTRIES;
    }

    public static DiscardReason[] values() {
        return (DiscardReason[]) $VALUES.clone();
    }

    static {
        DiscardReason discardReason = new DiscardReason("UNKNOW", 0);
        UNKNOW = discardReason;
        DiscardReason discardReason2 = new DiscardReason("INVALID", 1);
        INVALID = discardReason2;
        DiscardReason discardReason3 = new DiscardReason("EXPIRED", 2);
        EXPIRED = discardReason3;
        DiscardReason discardReason4 = new DiscardReason("CONFLICT", 3);
        CONFLICT = discardReason4;
        DiscardReason[] discardReasonArr = {discardReason, discardReason2, discardReason3, discardReason4};
        $VALUES = discardReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(discardReasonArr);
    }

    public static DiscardReason valueOf(String str) {
        return (DiscardReason) Enum.valueOf(DiscardReason.class, str);
    }

    public DiscardReason(String str, int i) {
    }
}
