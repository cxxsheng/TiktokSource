package com.bytedance.android.live.recharge.trace;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RechargeTraceStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RechargeTraceStep[] $VALUES;
    public static final RechargeTraceStep STEP_CJ_CALLBACK;
    public static final RechargeTraceStep STEP_CLICK_DEAL;
    public static final RechargeTraceStep STEP_CUSTOM_RECHARGE;
    public static final RechargeTraceStep STEP_DEALS_LOADED;
    public static final RechargeTraceStep STEP_DIAMOND_BUY;
    public static final RechargeTraceStep STEP_DIAMOND_BUY_PRE;
    public static final RechargeTraceStep STEP_IAP_RECHARGE_CJ_RESULT;
    public static final RechargeTraceStep STEP_NO_PASSWORD_PANEL_SHOW;
    public static final RechargeTraceStep STEP_NO_PASSWORD_SIGN_INFO;
    public static final RechargeTraceStep STEP_NO_PASSWORD_SIGN_RESULT;
    public static final RechargeTraceStep STEP_PAY_CLICK;
    public static final RechargeTraceStep STEP_QUERY_ORDER;
    public static final RechargeTraceStep STEP_RECHARGE_FAIL;
    public static final RechargeTraceStep STEP_RECHARGE_PANEL_CLOSE;
    public static final RechargeTraceStep STEP_RECHARGE_PANEL_CREATE;
    public static final RechargeTraceStep STEP_RECHARGE_SUCCESS;
    public static final RechargeTraceStep STEP_WALLET_INFO;
    public final String value;

    public static EnumEntries<RechargeTraceStep> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RechargeTraceStep[] values() {
        return (RechargeTraceStep[]) $VALUES.clone();
    }

    static {
        RechargeTraceStep rechargeTraceStep = new RechargeTraceStep("STEP_WALLET_INFO", 0, "wallet_info");
        STEP_WALLET_INFO = rechargeTraceStep;
        RechargeTraceStep rechargeTraceStep2 = new RechargeTraceStep("STEP_RECHARGE_PANEL_CREATE", 1, "recharge_panel_create");
        STEP_RECHARGE_PANEL_CREATE = rechargeTraceStep2;
        RechargeTraceStep rechargeTraceStep3 = new RechargeTraceStep("STEP_NO_PASSWORD_SIGN_INFO", 2, "recharge_no_password_sign_info");
        STEP_NO_PASSWORD_SIGN_INFO = rechargeTraceStep3;
        RechargeTraceStep rechargeTraceStep4 = new RechargeTraceStep("STEP_NO_PASSWORD_SIGN_RESULT", 3, "recharge_no_password_sign_result");
        STEP_NO_PASSWORD_SIGN_RESULT = rechargeTraceStep4;
        RechargeTraceStep rechargeTraceStep5 = new RechargeTraceStep("STEP_NO_PASSWORD_PANEL_SHOW", 4, "recharge_no_password_panel_show");
        STEP_NO_PASSWORD_PANEL_SHOW = rechargeTraceStep5;
        RechargeTraceStep rechargeTraceStep6 = new RechargeTraceStep("STEP_DEALS_LOADED", 5, "recharge_deals_loaded");
        STEP_DEALS_LOADED = rechargeTraceStep6;
        RechargeTraceStep rechargeTraceStep7 = new RechargeTraceStep("STEP_CLICK_DEAL", 6, "recharge_deal_click");
        STEP_CLICK_DEAL = rechargeTraceStep7;
        RechargeTraceStep rechargeTraceStep8 = new RechargeTraceStep("STEP_CUSTOM_RECHARGE", 7, "custom_recharge_panel_create");
        STEP_CUSTOM_RECHARGE = rechargeTraceStep8;
        RechargeTraceStep rechargeTraceStep9 = new RechargeTraceStep("STEP_PAY_CLICK", 8, "recharge_pay_click");
        STEP_PAY_CLICK = rechargeTraceStep9;
        RechargeTraceStep rechargeTraceStep10 = new RechargeTraceStep("STEP_DIAMOND_BUY_PRE", 9, "diamond_buy_pre");
        STEP_DIAMOND_BUY_PRE = rechargeTraceStep10;
        RechargeTraceStep rechargeTraceStep11 = new RechargeTraceStep("STEP_DIAMOND_BUY", 10, "diamond_buy_result");
        STEP_DIAMOND_BUY = rechargeTraceStep11;
        RechargeTraceStep rechargeTraceStep12 = new RechargeTraceStep("STEP_CJ_CALLBACK", 11, "cj_callback");
        STEP_CJ_CALLBACK = rechargeTraceStep12;
        RechargeTraceStep rechargeTraceStep13 = new RechargeTraceStep("STEP_QUERY_ORDER", 12, "query_order");
        STEP_QUERY_ORDER = rechargeTraceStep13;
        RechargeTraceStep rechargeTraceStep14 = new RechargeTraceStep("STEP_RECHARGE_SUCCESS", 13, "recharge_success");
        STEP_RECHARGE_SUCCESS = rechargeTraceStep14;
        RechargeTraceStep rechargeTraceStep15 = new RechargeTraceStep("STEP_RECHARGE_FAIL", 14, "recharge_fail");
        STEP_RECHARGE_FAIL = rechargeTraceStep15;
        RechargeTraceStep rechargeTraceStep16 = new RechargeTraceStep("STEP_RECHARGE_PANEL_CLOSE", 15, "recharge_panel_close");
        STEP_RECHARGE_PANEL_CLOSE = rechargeTraceStep16;
        RechargeTraceStep rechargeTraceStep17 = new RechargeTraceStep("STEP_IAP_RECHARGE_CJ_RESULT", 16, "iap_recharge_cj_result");
        STEP_IAP_RECHARGE_CJ_RESULT = rechargeTraceStep17;
        RechargeTraceStep[] rechargeTraceStepArr = {rechargeTraceStep, rechargeTraceStep2, rechargeTraceStep3, rechargeTraceStep4, rechargeTraceStep5, rechargeTraceStep6, rechargeTraceStep7, rechargeTraceStep8, rechargeTraceStep9, rechargeTraceStep10, rechargeTraceStep11, rechargeTraceStep12, rechargeTraceStep13, rechargeTraceStep14, rechargeTraceStep15, rechargeTraceStep16, rechargeTraceStep17};
        $VALUES = rechargeTraceStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rechargeTraceStepArr);
    }

    public static RechargeTraceStep valueOf(String str) {
        return (RechargeTraceStep) Enum.valueOf(RechargeTraceStep.class, str);
    }

    public RechargeTraceStep(String str, int i, String str2) {
        this.value = str2;
    }
}
