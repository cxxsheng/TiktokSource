package com.bytedance.android.live.misc;

import com.bytedance.android.live.base.service.IVSReportService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.vs.report.VSReportServiceImpl;

/* loaded from: classes34.dex */
public class LiveService$$livevs {
    public static void registerP0Service() {
    }

    public static void registerP2Service() {
    }

    public static void registerP1Service() {
        ServiceManager.registerService(IVSReportService.class, new VSReportServiceImpl());
    }

    public static void registerService() {
        ServiceManager.registerService(IVSReportService.class, new VSReportServiceImpl());
    }
}
