package com.bytedance.android.live.misc;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes25.dex */
public class LiveService$$livehybridimpl {
    public static void registerP0Service() {
    }

    public static void registerP2Service() {
    }

    public static void registerP1Service() {
        BrowserServiceImpl browserServiceImpl = new BrowserServiceImpl();
        ServiceManager.registerService(IBrowserService.class, browserServiceImpl);
        ServiceManager.registerService(IBaseBrowserService.class, browserServiceImpl);
    }

    public static void registerService() {
        BrowserServiceImpl browserServiceImpl = new BrowserServiceImpl();
        ServiceManager.registerService(IBrowserService.class, browserServiceImpl);
        ServiceManager.registerService(IBaseBrowserService.class, browserServiceImpl);
    }
}
