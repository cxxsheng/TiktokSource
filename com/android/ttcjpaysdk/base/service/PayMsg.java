package com.android.ttcjpaysdk.base.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PayMsg {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayMsg[] $VALUES;
    public static final PayMsg BTN_DESC = new PayMsg("BTN_DESC", 0, "btn文案描述");
    public static final PayMsg PAY_AMOUNT = new PayMsg("PAY_AMOUNT", 1, "支付金额");
    public final String desc;

    public static final /* synthetic */ PayMsg[] $values() {
        return new PayMsg[]{BTN_DESC, PAY_AMOUNT};
    }

    public static EnumEntries<PayMsg> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static PayMsg[] values() {
        return (PayMsg[]) $VALUES.clone();
    }

    static {
        PayMsg[] payMsgArr$values = $values();
        $VALUES = payMsgArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(payMsgArr$values);
    }

    public static PayMsg valueOf(String str) {
        return (PayMsg) Enum.valueOf(PayMsg.class, str);
    }

    public PayMsg(String str, int i, String str2) {
        this.desc = str2;
    }
}
