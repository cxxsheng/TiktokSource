package com.bytedance.android.live.misc;

import Y.AObjectS38S0000000_30;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService;
import com.bytedance.android.livesdk.feed.LiveFeedOuterService;
import com.bytedance.android.livesdk.feed.services.AppointmentService;
import com.bytedance.android.livesdk.feed.tab.FeedUrlService;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;

/* loaded from: classes25.dex */
public class LiveService$$livefeed {
    public static volatile boolean initComplete;

    public static /* synthetic */ LiveFeedOuterService lambda$semisugar$$init$$0() {
        return new LiveFeedOuterService();
    }

    public static void registerP1Service() {
    }

    public static void registerP0Service() {
        ServiceManager.registerService(ILiveFeedOuterService.class, new LiveFeedOuterService());
    }

    public static void registerP2Service() {
        ServiceManager.registerService(IAppointmentService.class, new AppointmentService());
        ServiceManager.registerService(IHostFeed.class, new FeedUrlService());
    }

    public static void registerService() {
        if (!initComplete) {
            synchronized (LiveService$$livefeed.class) {
                if (initComplete) {
                    return;
                }
                LiveInitAssistant.INSTANCE.getClass();
                if (LiveInitAssistant.LJFF.LIZ()) {
                    ServiceManager.LJIIIZ(ILiveFeedOuterService.class, new AObjectS38S0000000_30(0));
                } else {
                    ServiceManager.registerService(ILiveFeedOuterService.class, new LiveFeedOuterService());
                }
                ServiceManager.registerService(IAppointmentService.class, new AppointmentService());
                ServiceManager.registerService(IHostFeed.class, new FeedUrlService());
                initComplete = true;
            }
        }
    }
}
