package com.bytedance.android.live.recharge.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RechargeMonitorService {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RechargeMonitorService[] $VALUES;
    public static final RechargeMonitorService TTLIVE_CHARGE_CHARGE_PACKAGE_API;
    public static final RechargeMonitorService TTLIVE_CHARGE_PAGE_CLICK;
    public static final RechargeMonitorService TTLIVE_CHARGE_PAGE_SHOW;
    public static final RechargeMonitorService TTLIVE_RECHARGE_PAGE_ENTRANCE_PARAMS_LACK;
    public final String serviceName;

    public static EnumEntries<RechargeMonitorService> getEntries() {
        return $ENTRIES;
    }

    public final String getServiceName() {
        return this.serviceName;
    }

    public static RechargeMonitorService[] values() {
        return (RechargeMonitorService[]) $VALUES.clone();
    }

    static {
        RechargeMonitorService rechargeMonitorService = new RechargeMonitorService("TTLIVE_CHARGE_CHARGE_PACKAGE_API", 0, "ttlive_charge_package_list_api_all");
        TTLIVE_CHARGE_CHARGE_PACKAGE_API = rechargeMonitorService;
        RechargeMonitorService rechargeMonitorService2 = new RechargeMonitorService("TTLIVE_CHARGE_PAGE_CLICK", 1, "ttlive_recharge_page_pay_click");
        TTLIVE_CHARGE_PAGE_CLICK = rechargeMonitorService2;
        RechargeMonitorService rechargeMonitorService3 = new RechargeMonitorService("TTLIVE_CHARGE_PAGE_SHOW", 2, "ttlive_charge_page_show");
        TTLIVE_CHARGE_PAGE_SHOW = rechargeMonitorService3;
        RechargeMonitorService rechargeMonitorService4 = new RechargeMonitorService("TTLIVE_RECHARGE_PAGE_ENTRANCE_PARAMS_LACK", 3, "ttlive_recharge_page_entrance_params_lack");
        TTLIVE_RECHARGE_PAGE_ENTRANCE_PARAMS_LACK = rechargeMonitorService4;
        RechargeMonitorService[] rechargeMonitorServiceArr = {rechargeMonitorService, rechargeMonitorService2, rechargeMonitorService3, rechargeMonitorService4};
        $VALUES = rechargeMonitorServiceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rechargeMonitorServiceArr);
    }

    public static RechargeMonitorService valueOf(String str) {
        return (RechargeMonitorService) Enum.valueOf(RechargeMonitorService.class, str);
    }

    public RechargeMonitorService(String str, int i, String str2) {
        this.serviceName = str2;
    }
}
