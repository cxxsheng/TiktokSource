package com.bytedance.android.live.wallet.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class WalletMonitorService {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WalletMonitorService[] $VALUES;
    public static final WalletMonitorService CHARGE_ORDER;
    public static final WalletMonitorService CHARGE_PAY_SEQUENCE_ALL;
    public static final WalletMonitorService ORDER_CHECKOUT;
    public static final WalletMonitorService WALLET_CHECK_ORDER_FAIL;
    public static final WalletMonitorService WALLET_CHECK_ORDER_SUCCESS;
    public static final WalletMonitorService WALLET_CJ_ON_CALLEVENT;
    public static final WalletMonitorService WALLET_CJ_ON_PAY_CALLBACK;
    public static final WalletMonitorService WALLET_ORDER_DATA_FAIL;
    public static final WalletMonitorService WALLET_ORDER_SUCCESS;
    public static final WalletMonitorService WALLET_START_ORDER;
    public final String serviceName;

    public static EnumEntries<WalletMonitorService> getEntries() {
        return $ENTRIES;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public static WalletMonitorService[] values() {
        return (WalletMonitorService[]) $VALUES.clone();
    }

    static {
        WalletMonitorService walletMonitorService = new WalletMonitorService("WALLET_START_ORDER", 0, "ttlive_wallet_start_order");
        WALLET_START_ORDER = walletMonitorService;
        WalletMonitorService walletMonitorService2 = new WalletMonitorService("CHARGE_PAY_SEQUENCE_ALL", 1, "ttlive_charge_pay_sequence_all");
        CHARGE_PAY_SEQUENCE_ALL = walletMonitorService2;
        WalletMonitorService walletMonitorService3 = new WalletMonitorService("CHARGE_ORDER", 2, "ttlive_charge_order_all");
        CHARGE_ORDER = walletMonitorService3;
        WalletMonitorService walletMonitorService4 = new WalletMonitorService("WALLET_ORDER_SUCCESS", 3, "ttlive_wallet_order_data_success");
        WALLET_ORDER_SUCCESS = walletMonitorService4;
        WalletMonitorService walletMonitorService5 = new WalletMonitorService("WALLET_ORDER_DATA_FAIL", 4, "ttlive_wallet_order_data_fail");
        WALLET_ORDER_DATA_FAIL = walletMonitorService5;
        WalletMonitorService walletMonitorService6 = new WalletMonitorService("WALLET_CHECK_ORDER_SUCCESS", 5, "ttlive_wallet_check_order_success");
        WALLET_CHECK_ORDER_SUCCESS = walletMonitorService6;
        WalletMonitorService walletMonitorService7 = new WalletMonitorService("WALLET_CHECK_ORDER_FAIL", 6, "ttlive_wallet_check_order_fail");
        WALLET_CHECK_ORDER_FAIL = walletMonitorService7;
        WalletMonitorService walletMonitorService8 = new WalletMonitorService("ORDER_CHECKOUT", 7, "ttlive_wallet_order_to_checkout");
        ORDER_CHECKOUT = walletMonitorService8;
        WalletMonitorService walletMonitorService9 = new WalletMonitorService("WALLET_CJ_ON_CALLEVENT", 8, "ttlive_wallet_cj_on_callevent");
        WALLET_CJ_ON_CALLEVENT = walletMonitorService9;
        WalletMonitorService walletMonitorService10 = new WalletMonitorService("WALLET_CJ_ON_PAY_CALLBACK", 9, "ttlive_wallet_cj_on_pay_callback");
        WALLET_CJ_ON_PAY_CALLBACK = walletMonitorService10;
        WalletMonitorService[] walletMonitorServiceArr = {walletMonitorService, walletMonitorService2, walletMonitorService3, walletMonitorService4, walletMonitorService5, walletMonitorService6, walletMonitorService7, walletMonitorService8, walletMonitorService9, walletMonitorService10};
        $VALUES = walletMonitorServiceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(walletMonitorServiceArr);
    }

    public static WalletMonitorService valueOf(String str) {
        return (WalletMonitorService) Enum.valueOf(WalletMonitorService.class, str);
    }

    public WalletMonitorService(String str, int i, String str2) {
        this.serviceName = str2;
    }
}
