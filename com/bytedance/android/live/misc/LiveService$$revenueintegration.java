package com.bytedance.android.live.misc;

import X.C21083217Vr;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.revenue.IRevenueService;
import com.bytedance.android.live.revenue.RevenueServiceImpl;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes39.dex */
public class LiveService$$revenueintegration {
    public static final C21083217Vr serviceInitializer = new C21083217Vr();

    public static void registerP1Service() {
        serviceInitializer.LIZIZ();
    }

    public static void registerP2Service() {
        serviceInitializer.LIZ();
    }

    public static void registerP0Service() {
        RevenueServiceImpl revenueServiceImpl = new RevenueServiceImpl();
        ServiceManager.registerService(IRevenueService.class, revenueServiceImpl);
        ServiceManager.registerService(ILiveRevenueService.class, revenueServiceImpl);
        serviceInitializer.LIZLLL();
    }

    public static void registerService() {
        RevenueServiceImpl revenueServiceImpl = new RevenueServiceImpl();
        ServiceManager.registerService(IRevenueService.class, revenueServiceImpl);
        ServiceManager.registerService(ILiveRevenueService.class, revenueServiceImpl);
        serviceInitializer.LIZJ();
    }
}
