package com.bytedance.android.live.room.api.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RemoveReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RemoveReason[] $VALUES;
    public static final RemoveReason Destroy;
    public static final RemoveReason UnRegister;
    public final String reason;

    public static EnumEntries<RemoveReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static RemoveReason[] values() {
        return (RemoveReason[]) $VALUES.clone();
    }

    static {
        RemoveReason removeReason = new RemoveReason("Destroy", 0, "Destroy");
        Destroy = removeReason;
        RemoveReason removeReason2 = new RemoveReason("UnRegister", 1, "UnRegister");
        UnRegister = removeReason2;
        RemoveReason[] removeReasonArr = {removeReason, removeReason2};
        $VALUES = removeReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(removeReasonArr);
    }

    public static RemoveReason valueOf(String str) {
        return (RemoveReason) Enum.valueOf(RemoveReason.class, str);
    }

    public RemoveReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
