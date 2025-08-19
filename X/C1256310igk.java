package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.api.FeedModuleServiceImpl;
import com.ss.android.ugc.aweme.feed.api.IFeedModuleService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0igk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256310igk {
    public volatile boolean LIZ;
    public volatile long LIZIZ;
    public volatile C1233720i6J LIZJ;
    public final TransmitHandler LIZLLL;
    public final RunnableC1256320igl LJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0igl] */
    public C1256310igk() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPreloadDelegate$FeedPreload_<init>_uiHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = new Runnable() { // from class: X.0igl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1256310igk c1256310igk = this.a;
                synchronized (C1256330igm.class) {
                    IFeedModuleService iFeedModuleServiceLIZ = FeedModuleServiceImpl.LIZ();
                    iFeedModuleServiceLIZ.releaseRecommendFeedApiLock();
                    iFeedModuleServiceLIZ.preloadFeedRequest();
                    c1256310igk.LIZ = true;
                    c1256310igk.LIZIZ = System.currentTimeMillis();
                    c1256310igk.LIZJ = new C1233720i6J("back_preload");
                }
            }
        };
    }
}
