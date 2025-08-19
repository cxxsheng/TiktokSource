package com.bytedance.android.live.openplatform.impl.base;

import X.C04YG;
import X.InterfaceC1702306eo;
import android.content.Context;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformService;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService;
import com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class OpenPlatformOuterServiceImpl implements IOpenPlatformOuterService {
    public OpenPlatformOuterServiceImpl() {
        ServiceManager.registerService(IOpenPlatformOuterService.class, this);
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService
    public void openMiniGameAnchorPanel(Context context, JSONObject params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ((IOpenPlatformMgAnchorService) ServiceManager.LJIIJ(IOpenPlatformMgAnchorService.class)).openBottomFeaturePanel(context, params);
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService
    public void openExplainCardSettingDialog(String appId, JSONObject params, LiveOpenApiCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).openExplainCardSettingDialog(params);
        callback.onSuccess(null);
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService
    public void invokeLiveOpenApi(String appId, JSONObject params, LiveOpenApiCallback callback) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            ((IOpenPlatformService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).invokeLiveOpenApi(appId, params, callback);
        } else {
            ((IOpenPlatformService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).invokeLiveOpenApi(appId, params, callback);
        }
    }
}
