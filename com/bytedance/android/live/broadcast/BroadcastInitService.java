package com.bytedance.android.live.broadcast;

import X.C1566205xx;
import X.C21234017wV;
import com.bytedance.android.live.broadcast.api.IScopeCollectBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BroadcastInitService implements IBroadcastInitService {
    public boolean hasRegisterOnce;

    public BroadcastInitService() {
        ALogger.i("BroadcastScopeTag", "init in init.");
        BroadcastScopeInitializer.INSTANCE.ensureInitialized();
    }

    private final void manualRegister() {
        IScopeCollectBroadcastService iScopeCollectBroadcastService;
        LivePluginSPIManager.LJFF.getClass();
        if (LivePluginSPIManager.LIZIZ() && (iScopeCollectBroadcastService = (IScopeCollectBroadcastService) C1566205xx.LIZ.LIZIZ(IScopeCollectBroadcastService.class)) != null) {
            iScopeCollectBroadcastService.registerScopeService();
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService
    public void start(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (NewShellFragmentConfig.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start from ");
            sb.append(source);
            ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb));
            BroadcastScopeInitializer.INSTANCE.ensureInitialized();
            if (!this.hasRegisterOnce) {
                this.hasRegisterOnce = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start from ");
                sb2.append(source);
                sb2.append(" once");
                ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb2));
                manualRegister();
                BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
                if (!C21234017wV.LIZIZ(companion)) {
                    ALogger.i("BroadcastScopeTag", "BroadcastOnlyGlobalScope enter.");
                    C21234017wV.LIZ(companion);
                }
            }
        }
    }
}
