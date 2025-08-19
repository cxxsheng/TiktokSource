package com.bytedance.android.livesdk.gift.platform.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class SendGiftStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SendGiftStrategy[] $VALUES;
    public static final SendGiftStrategy ONE_SEND_ONE_REQUEST;
    public static final SendGiftStrategy ONLY_SEND_ONCE;
    public static final SendGiftStrategy REQUEST_AFTER_RESPONSE;

    public static EnumEntries<SendGiftStrategy> getEntries() {
        return $ENTRIES;
    }

    public static SendGiftStrategy[] values() {
        return (SendGiftStrategy[]) $VALUES.clone();
    }

    static {
        SendGiftStrategy sendGiftStrategy = new SendGiftStrategy("ONE_SEND_ONE_REQUEST", 0);
        ONE_SEND_ONE_REQUEST = sendGiftStrategy;
        SendGiftStrategy sendGiftStrategy2 = new SendGiftStrategy("REQUEST_AFTER_RESPONSE", 1);
        REQUEST_AFTER_RESPONSE = sendGiftStrategy2;
        SendGiftStrategy sendGiftStrategy3 = new SendGiftStrategy("ONLY_SEND_ONCE", 2);
        ONLY_SEND_ONCE = sendGiftStrategy3;
        SendGiftStrategy[] sendGiftStrategyArr = {sendGiftStrategy, sendGiftStrategy2, sendGiftStrategy3};
        $VALUES = sendGiftStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sendGiftStrategyArr);
    }

    public static SendGiftStrategy valueOf(String str) {
        return (SendGiftStrategy) Enum.valueOf(SendGiftStrategy.class, str);
    }

    public SendGiftStrategy(String str, int i) {
    }
}
