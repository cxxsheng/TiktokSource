package com.bytedance.android.live.broadcast;

import X.C09TB;
import X.C1566205xx;
import X.C1756206nV;
import X.C21234017wV;
import com.bytedance.android.live.broadcast.api.IScopeCollectBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes25.dex */
public final class BroadcastScopeInitializer {
    public static final BroadcastScopeInitializer INSTANCE;

    public final void ensureInitialized() {
    }

    private final void manualRegister() {
        IScopeCollectBroadcastService iScopeCollectBroadcastService;
        LivePluginSPIManager.LJFF.getClass();
        if (LivePluginSPIManager.LIZIZ() && (iScopeCollectBroadcastService = (IScopeCollectBroadcastService) C1566205xx.LIZ.LIZIZ(IScopeCollectBroadcastService.class)) != null) {
            iScopeCollectBroadcastService.registerScopeService();
        }
    }

    static {
        BroadcastScopeInitializer broadcastScopeInitializer = new BroadcastScopeInitializer();
        INSTANCE = broadcastScopeInitializer;
        try {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            if (!C21234017wV.LIZIZ(companion)) {
                C09TB.LIZ();
                ScopeManager.LIZ.registerModule(C1756206nV.LIZ);
                broadcastScopeInitializer.manualRegister();
                C21234017wV.LIZ(companion);
            }
            ALogger.i("BroadcastScopeTag", "init");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.BroadcastScopeInitializer", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("BroadcastScopeTag", "init failed", th);
        }
    }
}
