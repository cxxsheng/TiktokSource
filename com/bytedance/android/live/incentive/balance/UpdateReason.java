package com.bytedance.android.live.incentive.balance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class UpdateReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateReason[] $VALUES;
    public static final UpdateReason AfterExchange;
    public static final UpdateReason EnterRoom;
    public static final UpdateReason OpenGiftPanel;
    public static final UpdateReason Unknown;

    public static EnumEntries<UpdateReason> getEntries() {
        return $ENTRIES;
    }

    public static UpdateReason[] values() {
        return (UpdateReason[]) $VALUES.clone();
    }

    static {
        UpdateReason updateReason = new UpdateReason("Unknown", 0);
        Unknown = updateReason;
        UpdateReason updateReason2 = new UpdateReason("EnterRoom", 1);
        EnterRoom = updateReason2;
        UpdateReason updateReason3 = new UpdateReason("OpenGiftPanel", 2);
        OpenGiftPanel = updateReason3;
        UpdateReason updateReason4 = new UpdateReason("AfterExchange", 3);
        AfterExchange = updateReason4;
        UpdateReason[] updateReasonArr = {updateReason, updateReason2, updateReason3, updateReason4};
        $VALUES = updateReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateReasonArr);
    }

    public static UpdateReason valueOf(String str) {
        return (UpdateReason) Enum.valueOf(UpdateReason.class, str);
    }

    public UpdateReason(String str, int i) {
    }
}
