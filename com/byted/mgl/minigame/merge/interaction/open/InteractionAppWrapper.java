package com.byted.mgl.minigame.merge.interaction.open;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.byted.mgl.minigame.merge.interaction.init.InteractionInitService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.interaction.game.api.config.InteractiveConfig;
import com.bytedance.interaction.game.api.container.IMergeInteractionAppService;
import com.bytedance.interaction.game.api.init.InteractionGameInitService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionAppWrapper implements IMergeInteractionAppService {
    public static final InteractionAppWrapper INSTANCE = new InteractionAppWrapper();
    public static final IMergeInteractionAppService realApp = (IMergeInteractionAppService) InteractionServiceManager.INSTANCE.getService(IMergeInteractionAppService.class);

    @Override // com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public void setDebug(boolean z) {
        IMergeInteractionAppService iMergeInteractionAppService = realApp;
        if (iMergeInteractionAppService != null) {
            iMergeInteractionAppService.setDebug(z);
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public boolean isInteractionGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        IMergeInteractionAppService iMergeInteractionAppService = realApp;
        if (iMergeInteractionAppService != null) {
            return iMergeInteractionAppService.isInteractionGame(appId);
        }
        return false;
    }

    @Override // com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public void registerGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        IMergeInteractionAppService iMergeInteractionAppService = realApp;
        if (iMergeInteractionAppService != null) {
            iMergeInteractionAppService.registerGame(appId);
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public void removeInteractionGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        IMergeInteractionAppService iMergeInteractionAppService = realApp;
        if (iMergeInteractionAppService != null) {
            iMergeInteractionAppService.removeInteractionGame(appId);
        }
    }

    @Override // com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public void init(Application application, InteractiveConfig interactiveConfig) {
        Intrinsics.checkNotNullParameter(application, "application");
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).initVmSdkIfNeed();
        IMergeInteractionAppService iMergeInteractionAppService = realApp;
        if (iMergeInteractionAppService != null) {
            iMergeInteractionAppService.init(application, interactiveConfig);
        }
        InteractionGameInitService interactionGameInitService = (InteractionGameInitService) InteractionServiceManager.INSTANCE.getService(InteractionGameInitService.class);
        if (interactionGameInitService != null) {
            interactionGameInitService.initMiniGame();
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        new InteractionInitService().initMiniGame();
    }

    @Override // com.bytedance.interaction.game.api.container.IMergeInteractionAppService
    public void open(Context context, Bundle extra, String originSchema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open interactive game schema: ");
        sb.append(originSchema);
        BdpLogger.i("InteractionAppWrapper", StringBuilderCache.release(sb));
        IMergeInteractionAppService iMergeInteractionAppService = realApp;
        if (iMergeInteractionAppService != null) {
            iMergeInteractionAppService.open(context, extra, originSchema);
        }
    }
}
