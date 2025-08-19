package com.bytedance.android.livesdk.chatroom.vs_host;

import X.C09T9;
import X.C18430073p;
import com.bytedance.android.live.commonui.LIVE_VS_OPTIMIZE_CONFIG;
import com.bytedance.android.livesdkapi.model.VSOptimizeConfig;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import com.bytedance.android.scope.ScopeManager;

/* loaded from: classes34.dex */
public final class VSHostScopeInitializer {
    public VSHostScopeInitializer() {
        if (((VSOptimizeConfig) StrategyConvertHelper.getObjectStrategyValue("live_vs_optimize_config_smart", LIVE_VS_OPTIMIZE_CONFIG.INSTANCE.getValue(), true, true)).getScope()) {
            C09T9.LIZ("scope-modules");
            return;
        }
        C09T9.LIZ("scope");
        C18430073p c18430073p = C18430073p.LIZIZ;
        c18430073p.getClass();
        ScopeManager.LIZ.registerModule(c18430073p);
    }
}
