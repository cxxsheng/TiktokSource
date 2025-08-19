package com.bytedance.android.live.misc;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.toolbarservice.ToolbarServiceImpl;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;

/* loaded from: classes27.dex */
public class LiveService$$toolbarserviceimpl {
    public static void registerP1Service() {
        ServiceManager.registerService(IToolbarService.class, new ToolbarServiceImpl());
    }

    public static void registerService() {
        ServiceManager.registerService(IToolbarService.class, new ToolbarServiceImpl());
    }
}
