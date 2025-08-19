package com.bytedance.android.live.broadcast;

import X.C1453650np2;
import com.bytedance.android.live.broadcast.api.IScopeCollectBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.scope.ScopeManager;

/* loaded from: classes25.dex */
public class ScopeCollectBroadcastService implements IScopeCollectBroadcastService {
    public static volatile ScopeCollectBroadcastService a;

    public static ScopeCollectBroadcastService LIZIZ() {
        if (a == null) {
            synchronized (ScopeCollectBroadcastService.class) {
                if (a == null) {
                    a = new ScopeCollectBroadcastService();
                }
            }
        }
        return a;
    }

    @Override // com.bytedance.android.live.broadcast.api.IScopeCollectBroadcastService
    public final void registerScopeService() {
        ALogger.i("BroadcastGlobalScope", "registerScopeService");
        C1453650np2 c1453650np2 = C1453650np2.LIZIZ;
        c1453650np2.getClass();
        ScopeManager.LIZ.registerModule(c1453650np2);
    }
}
