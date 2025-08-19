package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.chatroom.broadcast.LiveBroadcastShellFragment;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;

/* renamed from: X.0noP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453260noP extends C0BUW {
    @Override // X.C0BUW, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0BUW
    public final void Ig() {
        C1453160noF c1453160noF;
        IPerformanceManager iPerformanceManager;
        C1453030no2 c1453030no2 = this.a;
        if (c1453030no2 != null && (c1453160noF = (C1453160noF) c1453030no2.LIZJ()) != null && c1453160noF.LJI && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.setIsMultiProcess(2);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C1453160noF c1453160noF;
        super.onCreate();
        C1453030no2 c1453030no2 = this.a;
        int i = 0;
        if (c1453030no2 != null && (c1453160noF = (C1453160noF) c1453030no2.LIZJ()) != null && c1453160noF.LJI) {
            LiveBroadcastShellFragment.N = true;
            if (ServiceManager.getService(IBroadcastService.class) != null) {
                ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).createStartLiveFragment();
            }
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.setIsAnchor(true);
            }
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager2 != null) {
                iPerformanceManager2.setIsMultiProcess(1);
            }
            IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager3 != null) {
                iPerformanceManager3.monitorPerformance("create_live_preview");
            }
            IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
            if (iHostCommerceServiceLive != null) {
                iHostCommerceServiceLive.callInjection();
            }
            IHostLiveAd iHostLiveAd = (IHostLiveAd) ServiceManager.getService(IHostLiveAd.class);
            if (iHostLiveAd != null) {
                iHostLiveAd.callInjectMessage();
            }
            IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
            if (iHostLiveLocalLife != null) {
                iHostLiveLocalLife.callInjectMessage();
                return;
            }
            return;
        }
        if (LiveBroadcastShellFragment.N) {
            i = 2;
        }
        IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager4 == null) {
            return;
        }
        iPerformanceManager4.setIsMultiProcess(i);
    }
}
