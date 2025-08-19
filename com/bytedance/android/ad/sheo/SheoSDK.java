package com.bytedance.android.ad.sheo;

import com.bytedance.android.ad.sheo.api.SheoInitService;
import com.bytedance.news.common.service.manager.ServiceManager;

/* loaded from: classes26.dex */
public final class SheoSDK {
    public static final SheoSDK INSTANCE = new SheoSDK();
    public static int globalCount;
    public static volatile boolean isInit;
    public static int preloadDuration;

    public final int getPreloadDuration() {
        return preloadDuration;
    }

    public final int getUseCount() {
        return globalCount;
    }

    public final void ensureInit() {
        globalCount++;
        if (!isInit) {
            init();
        }
    }

    private final void init() {
        SheoInitService sheoInitService = (SheoInitService) ServiceManager.getService(SheoInitService.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sheoInitService != null) {
            sheoInitService.init();
        }
        isInit = true;
        preloadDuration = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
    }
}
