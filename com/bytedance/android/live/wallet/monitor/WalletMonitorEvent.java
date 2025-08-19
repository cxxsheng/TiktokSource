package com.bytedance.android.live.wallet.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class WalletMonitorEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WalletMonitorEvent[] $VALUES;
    public static final WalletMonitorEvent CHARGE_ORDER;
    public static final WalletMonitorEvent CREAT_ORDER_START;
    public static final WalletMonitorEvent WALLET_ORDER_CHECKOUT;
    public static final WalletMonitorEvent WALLET_ORDER_RESULT_DATA_NULL;
    public static final WalletMonitorEvent WALLET_ORDER_RESULT_FAIL;
    public static final WalletMonitorEvent WALLET_ORDER_RESULT_SUCCESS;
    public static final WalletMonitorEvent WALLET_PAY_CASH_SHOW;
    public static final WalletMonitorEvent WALLET_PAY_CLICK;
    public static final WalletMonitorEvent WALLET_PAY_COUNTER_TRIGGER_FAILED;
    public static final WalletMonitorEvent WALLET_PAY_INSUFFICIENT_BALANCE;
    public static final WalletMonitorEvent WALLET_PAY_LOGIN_FAILURE;
    public static final WalletMonitorEvent WALLET_PAY_NETWORK_ERROR;
    public static final WalletMonitorEvent WALLET_PAY_PARAMS_ILLEGAL;
    public static final WalletMonitorEvent WALLET_PAY_RESULT_CANCELED;
    public static final WalletMonitorEvent WALLET_PAY_RESULT_FAILED;
    public static final WalletMonitorEvent WALLET_PAY_RESULT_OTHER;
    public static final WalletMonitorEvent WALLET_PAY_RESULT_PROCESSING;
    public static final WalletMonitorEvent WALLET_PAY_RESULT_SUCCEED;
    public static final WalletMonitorEvent WALLET_PAY_RESULT_TIMEOUT;
    public static final WalletMonitorEvent WALLET_QUERY_ORDER_PAY_FAILED;
    public static final WalletMonitorEvent WALLET_QUERY_ORDER_PAY_SUCCESS;
    public final String eventName;
    public final WalletMonitorService service;
    public final int statusCode;

    public static EnumEntries<WalletMonitorEvent> getEntries() {
        return $ENTRIES;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final WalletMonitorService getService() {
        return this.service;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public static WalletMonitorEvent[] values() {
        return (WalletMonitorEvent[]) $VALUES.clone();
    }

    static {
        WalletMonitorEvent walletMonitorEvent = new WalletMonitorEvent("CREAT_ORDER_START", 0, "", 10010, WalletMonitorService.WALLET_START_ORDER);
        CREAT_ORDER_START = walletMonitorEvent;
        WalletMonitorEvent walletMonitorEvent2 = new WalletMonitorEvent("CHARGE_ORDER", 1, "", 10020, WalletMonitorService.CHARGE_ORDER);
        CHARGE_ORDER = walletMonitorEvent2;
        WalletMonitorEvent walletMonitorEvent3 = new WalletMonitorEvent("WALLET_ORDER_RESULT_SUCCESS", 2, "success", 10030, WalletMonitorService.WALLET_ORDER_SUCCESS);
        WALLET_ORDER_RESULT_SUCCESS = walletMonitorEvent3;
        WalletMonitorService walletMonitorService = WalletMonitorService.WALLET_ORDER_DATA_FAIL;
        WalletMonitorEvent walletMonitorEvent4 = new WalletMonitorEvent("WALLET_ORDER_RESULT_FAIL", 3, "fail", 10040, walletMonitorService);
        WALLET_ORDER_RESULT_FAIL = walletMonitorEvent4;
        WalletMonitorEvent walletMonitorEvent5 = new WalletMonitorEvent("WALLET_ORDER_RESULT_DATA_NULL", 4, "data_null", 10050, walletMonitorService);
        WALLET_ORDER_RESULT_DATA_NULL = walletMonitorEvent5;
        WalletMonitorEvent walletMonitorEvent6 = new WalletMonitorEvent("WALLET_ORDER_CHECKOUT", 5, "", 10050, WalletMonitorService.ORDER_CHECKOUT);
        WALLET_ORDER_CHECKOUT = walletMonitorEvent6;
        WalletMonitorService walletMonitorService2 = WalletMonitorService.WALLET_CJ_ON_CALLEVENT;
        WalletMonitorEvent walletMonitorEvent7 = new WalletMonitorEvent("WALLET_PAY_CLICK", 6, "wallet_cashier_confirm_click", 10060, walletMonitorService2);
        WALLET_PAY_CLICK = walletMonitorEvent7;
        WalletMonitorEvent walletMonitorEvent8 = new WalletMonitorEvent("WALLET_PAY_CASH_SHOW", 7, "wallet_checkout_counter_show", 10070, walletMonitorService2);
        WALLET_PAY_CASH_SHOW = walletMonitorEvent8;
        WalletMonitorService walletMonitorService3 = WalletMonitorService.WALLET_CJ_ON_PAY_CALLBACK;
        WalletMonitorEvent walletMonitorEvent9 = new WalletMonitorEvent("WALLET_PAY_PARAMS_ILLEGAL", 8, "wallet_pay_params_illegal", 10080, walletMonitorService3);
        WALLET_PAY_PARAMS_ILLEGAL = walletMonitorEvent9;
        WalletMonitorEvent walletMonitorEvent10 = new WalletMonitorEvent("WALLET_PAY_COUNTER_TRIGGER_FAILED", 9, "wallet_pay_trgger_failed", 10090, walletMonitorService3);
        WALLET_PAY_COUNTER_TRIGGER_FAILED = walletMonitorEvent10;
        WalletMonitorEvent walletMonitorEvent11 = new WalletMonitorEvent("WALLET_PAY_RESULT_SUCCEED", 10, "wallet_pay_result_succeed", 10100, walletMonitorService3);
        WALLET_PAY_RESULT_SUCCEED = walletMonitorEvent11;
        WalletMonitorEvent walletMonitorEvent12 = new WalletMonitorEvent("WALLET_PAY_RESULT_PROCESSING", 11, "wallet_pay_result_processing", 10110, walletMonitorService3);
        WALLET_PAY_RESULT_PROCESSING = walletMonitorEvent12;
        WalletMonitorEvent walletMonitorEvent13 = new WalletMonitorEvent("WALLET_PAY_RESULT_FAILED", 12, "wallet_pay_result_failed", 10120, walletMonitorService3);
        WALLET_PAY_RESULT_FAILED = walletMonitorEvent13;
        WalletMonitorEvent walletMonitorEvent14 = new WalletMonitorEvent("WALLET_PAY_RESULT_TIMEOUT", 13, "wallet_pay_result_timeout", 10130, walletMonitorService3);
        WALLET_PAY_RESULT_TIMEOUT = walletMonitorEvent14;
        WalletMonitorEvent walletMonitorEvent15 = new WalletMonitorEvent("WALLET_PAY_NETWORK_ERROR", 14, "wallet_pay_network_error", 10140, walletMonitorService3);
        WALLET_PAY_NETWORK_ERROR = walletMonitorEvent15;
        WalletMonitorEvent walletMonitorEvent16 = new WalletMonitorEvent("WALLET_PAY_RESULT_CANCELED", 15, "wallet_pay_result_canceled", 10150, walletMonitorService3);
        WALLET_PAY_RESULT_CANCELED = walletMonitorEvent16;
        WalletMonitorEvent walletMonitorEvent17 = new WalletMonitorEvent("WALLET_PAY_INSUFFICIENT_BALANCE", 16, "wallet_pay_insufficient_balance", 10160, walletMonitorService3);
        WALLET_PAY_INSUFFICIENT_BALANCE = walletMonitorEvent17;
        WalletMonitorEvent walletMonitorEvent18 = new WalletMonitorEvent("WALLET_PAY_LOGIN_FAILURE", 17, "wallet_pay_login_failure", 10170, walletMonitorService3);
        WALLET_PAY_LOGIN_FAILURE = walletMonitorEvent18;
        WalletMonitorEvent walletMonitorEvent19 = new WalletMonitorEvent("WALLET_PAY_RESULT_OTHER", 18, "wallet_pay_result_other", 10180, walletMonitorService3);
        WALLET_PAY_RESULT_OTHER = walletMonitorEvent19;
        WalletMonitorService walletMonitorService4 = WalletMonitorService.WALLET_CHECK_ORDER_SUCCESS;
        WalletMonitorEvent walletMonitorEvent20 = new WalletMonitorEvent("WALLET_QUERY_ORDER_PAY_SUCCESS", 19, "query_order_pay_success", 10190, walletMonitorService4);
        WALLET_QUERY_ORDER_PAY_SUCCESS = walletMonitorEvent20;
        WalletMonitorEvent walletMonitorEvent21 = new WalletMonitorEvent("WALLET_QUERY_ORDER_PAY_FAILED", 20, "query_order_pay_failed", 10200, walletMonitorService4);
        WALLET_QUERY_ORDER_PAY_FAILED = walletMonitorEvent21;
        WalletMonitorEvent[] walletMonitorEventArr = {walletMonitorEvent, walletMonitorEvent2, walletMonitorEvent3, walletMonitorEvent4, walletMonitorEvent5, walletMonitorEvent6, walletMonitorEvent7, walletMonitorEvent8, walletMonitorEvent9, walletMonitorEvent10, walletMonitorEvent11, walletMonitorEvent12, walletMonitorEvent13, walletMonitorEvent14, walletMonitorEvent15, walletMonitorEvent16, walletMonitorEvent17, walletMonitorEvent18, walletMonitorEvent19, walletMonitorEvent20, walletMonitorEvent21};
        $VALUES = walletMonitorEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(walletMonitorEventArr);
    }

    public static WalletMonitorEvent valueOf(String str) {
        return (WalletMonitorEvent) Enum.valueOf(WalletMonitorEvent.class, str);
    }

    public WalletMonitorEvent(String str, int i, String str2, int i2, WalletMonitorService walletMonitorService) {
        this.eventName = str2;
        this.statusCode = i2;
        this.service = walletMonitorService;
    }
}
