package com.bytedance.android.live.misc;

import X.C1487030ogs;
import X.C1487060ogv;
import com.bytedance.android.live.multilink.external.api.IMultiLinkService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes25.dex */
public class LiveService$$multilinkintegration {
    public static final C1487030ogs serviceInitializer = new C1487030ogs();

    public static void registerP1Service() {
        serviceInitializer.LIZIZ();
    }

    public static void registerP2Service() {
        serviceInitializer.LIZ();
    }

    public static void registerP0Service() {
        ServiceManager.registerService(IMultiLinkService.class, new C1487060ogv());
        serviceInitializer.LIZJ();
    }

    public static void registerService() {
        ServiceManager.registerService(IMultiLinkService.class, new C1487060ogv());
        serviceInitializer.LIZJ();
    }
}
