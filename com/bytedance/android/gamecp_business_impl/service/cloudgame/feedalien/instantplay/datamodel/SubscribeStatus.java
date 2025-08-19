package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SubscribeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscribeStatus[] $VALUES;
    public static final SubscribeStatus SUBSCRIBED;
    public static final SubscribeStatus UNSUBSCRIBE;
    public final int value;

    public static EnumEntries<SubscribeStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SubscribeStatus[] values() {
        return (SubscribeStatus[]) $VALUES.clone();
    }

    static {
        SubscribeStatus subscribeStatus = new SubscribeStatus("UNSUBSCRIBE", 0, 0);
        UNSUBSCRIBE = subscribeStatus;
        SubscribeStatus subscribeStatus2 = new SubscribeStatus("SUBSCRIBED", 1, 1);
        SUBSCRIBED = subscribeStatus2;
        SubscribeStatus[] subscribeStatusArr = {subscribeStatus, subscribeStatus2};
        $VALUES = subscribeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscribeStatusArr);
    }

    public static SubscribeStatus valueOf(String str) {
        return (SubscribeStatus) Enum.valueOf(SubscribeStatus.class, str);
    }

    public SubscribeStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
