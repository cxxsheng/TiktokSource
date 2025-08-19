package com.bytedance.android.live.misc;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.dslservice.DSLServiceImpl;

/* loaded from: classes25.dex */
public class LiveService$$dslserviceimpl {
    public static void registerP1Service() {
        ServiceManager.registerService(IDSLManagerService.class, new DSLServiceImpl());
    }

    public static void registerService() {
        ServiceManager.registerService(IDSLManagerService.class, new DSLServiceImpl());
    }
}
