package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FailReason[] $VALUES;
    public static final FailReason AlreadyShowing;
    public static final FailReason PriorityLower;

    public static EnumEntries<FailReason> getEntries() {
        return $ENTRIES;
    }

    public static FailReason[] values() {
        return (FailReason[]) $VALUES.clone();
    }

    static {
        FailReason failReason = new FailReason("AlreadyShowing", 0);
        AlreadyShowing = failReason;
        FailReason failReason2 = new FailReason("PriorityLower", 1);
        PriorityLower = failReason2;
        FailReason[] failReasonArr = {failReason, failReason2};
        $VALUES = failReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(failReasonArr);
    }

    public static FailReason valueOf(String str) {
        return (FailReason) Enum.valueOf(FailReason.class, str);
    }

    public FailReason(String str, int i) {
    }
}
