package X;

import com.bytedance.android.live.ai.api.har.LiveHarService;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.ai.LiveHARConfig;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Zir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911660Zir extends LiveHarService implements InterfaceC912410Zk4 {
    public static long LIZIZ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static ScheduledFuture<?> LJFF;
    public static final C911660Zir LIZ = new C911660Zir();
    public static final LiveHARConfig LIZJ = C917970Zt2.LJI.getValue();
    public static final RunnableC911650Ziq LJI = new Runnable() { // from class: X.0Ziq
        public CallbackRunnable _d_p;
        public final LiveHARConfig a = C917970Zt2.LJI.getValue();

        @Override // java.lang.Runnable
        public final void run() {
            C911660Zir.LIZ.triggerSmartHarPredict();
            C911660Zir.LJFF = TTExecutors.getScheduledThreadPool().schedule(this, this.a.LJ(), TimeUnit.MILLISECONDS);
        }
    };

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final boolean eventTriggerEnable() {
        return !LIZJ.LJII;
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final boolean isLiveHarEnable() {
        return LIZJ.getEnable();
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final boolean reportEnable() {
        return LIZJ.LIZJ();
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final boolean timerTriggerEnable() {
        return LIZJ.LIZLLL();
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final boolean isEnable() {
        return C1606010rmm.LIZIZ.action().isHarServiceEnable();
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final int getLastStatus() {
        if (C1606010rmm.LIZIZ == null) {
            return -1;
        }
        return C1606010rmm.LIZIZ.action().getLastHarStatus();
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final void init() {
        InterfaceC912590ZkM featureManager;
        if (LJ) {
            return;
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("live_har_status", -1, FeatureType.DYNAMIC);
        }
        if (LIZJ.getAddPredictListenerEnable()) {
            C1606010rmm.LIZIZ.action().registerHarServiceObserver(this);
        }
        LJ = true;
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final boolean triggerSmartHarPredict() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ >= LIZJ.LIZ() && C1606010rmm.LIZIZ.action().triggerHarPredict()) {
            LIZIZ = jCurrentTimeMillis;
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC912410Zk4
    public final void LIZ(int i) {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJII(Integer.valueOf(i), "live_har_status");
        }
    }

    @Override // com.bytedance.android.live.ai.api.har.LiveHarService
    public final void timerTriggerSmartHarPredict(boolean z) {
        if (isEnable()) {
            LiveHARConfig liveHARConfig = LIZJ;
            if (liveHARConfig.LIZLLL()) {
                if (z) {
                    if (!LIZLLL) {
                        LIZLLL = true;
                        LJFF = TTExecutors.getScheduledThreadPool().schedule(LJI, liveHARConfig.LJ(), TimeUnit.MILLISECONDS);
                        return;
                    }
                    return;
                }
                ScheduledFuture<?> scheduledFuture = LJFF;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    LJFF = null;
                }
                LIZLLL = false;
            }
        }
    }
}
