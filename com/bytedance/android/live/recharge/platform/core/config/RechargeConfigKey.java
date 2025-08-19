package com.bytedance.android.live.recharge.platform.core.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class RechargeConfigKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RechargeConfigKey[] $VALUES;
    public static final RechargeConfigKey KEY_CASH_EXCHANGE_RATE_10F;
    public static final RechargeConfigKey KEY_CASH_EXCHANGE_REBATE;
    public static final RechargeConfigKey KEY_RECHARGE_EMPTY_TEXT;
    public static final RechargeConfigKey KEY_RECHARGE_SUPPORT_COMBINED_PAY;
    public final String des;

    public static EnumEntries<RechargeConfigKey> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static RechargeConfigKey[] values() {
        return (RechargeConfigKey[]) $VALUES.clone();
    }

    static {
        RechargeConfigKey rechargeConfigKey = new RechargeConfigKey("KEY_CASH_EXCHANGE_REBATE", 0, "是否支持换钻石返利");
        KEY_CASH_EXCHANGE_REBATE = rechargeConfigKey;
        RechargeConfigKey rechargeConfigKey2 = new RechargeConfigKey("KEY_CASH_EXCHANGE_RATE_10F", 1, "人民币兑换钻石的汇率");
        KEY_CASH_EXCHANGE_RATE_10F = rechargeConfigKey2;
        RechargeConfigKey rechargeConfigKey3 = new RechargeConfigKey("KEY_RECHARGE_EMPTY_TEXT", 2, "充值面板空文案");
        KEY_RECHARGE_EMPTY_TEXT = rechargeConfigKey3;
        RechargeConfigKey rechargeConfigKey4 = new RechargeConfigKey("KEY_RECHARGE_SUPPORT_COMBINED_PAY", 3, "充值是否支持组合支付");
        KEY_RECHARGE_SUPPORT_COMBINED_PAY = rechargeConfigKey4;
        RechargeConfigKey[] rechargeConfigKeyArr = {rechargeConfigKey, rechargeConfigKey2, rechargeConfigKey3, rechargeConfigKey4};
        $VALUES = rechargeConfigKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rechargeConfigKeyArr);
    }

    public static RechargeConfigKey valueOf(String str) {
        return (RechargeConfigKey) Enum.valueOf(RechargeConfigKey.class, str);
    }

    public RechargeConfigKey(String str, int i, String str2) {
        this.des = str2;
    }
}
