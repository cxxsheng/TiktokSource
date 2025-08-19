package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.wormhole.WormholePreview;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.0Zdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC908510Zdm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WormholePreview a;

    public RunnableC908510Zdm(WormholePreview wormholePreview) {
        this.a = wormholePreview;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC912590ZkM featureManager;
        if (this.a.LIZLLL() && this.a.LJIIJ()) {
            WormholePreview wormholePreview = this.a;
            if (!wormholePreview.LJJII) {
                if (wormholePreview.LJJ == 0) {
                    wormholePreview.LJJII(null, false);
                    return;
                }
                Lazy lazy = ServiceCache.LIZ;
                IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
                if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
                    return;
                }
                featureManager.LJII(Boolean.TRUE, "next_wormhole_predict_start");
                return;
            }
            if (wormholePreview.isInWormhole()) {
                QmiHandler.removeCallbacks2(wormholePreview.LIZJ, wormholePreview.LJJIJIIJI);
                wormholePreview.LJJIJIIJI.run();
                QmiHandler.removeCallbacks2(wormholePreview.LIZJ, wormholePreview.LJJIJIIJIL);
                wormholePreview.LJJIJIIJIL.run();
            }
            if (wormholePreview.LIZIZ == 0) {
                wormholePreview.LIZIZ = 1;
            }
            Long l = wormholePreview.LJIILIIL;
            if (l != null && l.longValue() == 0) {
                wormholePreview.LJIILIIL = wormholePreview.LJIILJJIL;
                wormholePreview.LJIILJJIL = null;
            } else {
                wormholePreview.LJIILJJIL = null;
            }
            wormholePreview.LJJII = false;
            wormholePreview.LJFF();
            return;
        }
        this.a.LJFF();
    }
}
