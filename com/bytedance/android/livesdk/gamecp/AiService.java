package com.bytedance.android.livesdk.gamecp;

import X.InterfaceC910760ZhP;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.gamecp.IAiService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AiService implements IAiService {
    @Override // com.bytedance.android.livesdkapi.service.gamecp.IAiService
    public void stopGameDetailPreloadPredict() {
        com.bytedance.android.live.ai.api.IAiService iAiService = (com.bytedance.android.live.ai.api.IAiService) ServiceManager.getService(com.bytedance.android.live.ai.api.IAiService.class);
        if (iAiService != null) {
            iAiService.stopGameDetailPreloadPredict();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IAiService
    public void stopGamePredict() {
        com.bytedance.android.live.ai.api.IAiService iAiService = (com.bytedance.android.live.ai.api.IAiService) ServiceManager.getService(com.bytedance.android.live.ai.api.IAiService.class);
        if (iAiService != null) {
            iAiService.stopGamePredict();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IAiService
    public void triggerGameDetailPreloadPredict(JSONObject params, InterfaceC910760ZhP callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.bytedance.android.live.ai.api.IAiService iAiService = (com.bytedance.android.live.ai.api.IAiService) ServiceManager.getService(com.bytedance.android.live.ai.api.IAiService.class);
        if (iAiService != null) {
            iAiService.triggerGameDetailPreloadPredict(params, callback);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.IAiService
    public void triggerGamePredict(JSONObject params, InterfaceC910760ZhP callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.bytedance.android.live.ai.api.IAiService iAiService = (com.bytedance.android.live.ai.api.IAiService) ServiceManager.getService(com.bytedance.android.live.ai.api.IAiService.class);
        if (iAiService != null) {
            iAiService.triggerGamePredict(params, callback);
        }
    }
}
