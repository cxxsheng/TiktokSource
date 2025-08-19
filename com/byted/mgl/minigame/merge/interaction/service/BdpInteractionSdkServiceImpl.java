package com.byted.mgl.minigame.merge.interaction.service;

import com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.interaction.game.api.container.IMergeInteractionAppService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;
import com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class BdpInteractionSdkServiceImpl implements BdpInteractionSdkService {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService
    public String getDebugInteractiveUrl() {
        return null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService
    public boolean isInteractionGame(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        IMergeInteractionAppService iMergeInteractionAppService = (IMergeInteractionAppService) InteractionServiceManager.INSTANCE.getService(IMergeInteractionAppService.class);
        if (iMergeInteractionAppService != null) {
            return iMergeInteractionAppService.isInteractionGame(appId);
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService
    public void cacheInteractionLaunchInfo(MiniAppMetaInfo miniAppMetaInfo, SchemaInfo schemaInfo, MetaInvalidEvent metaInvalidEvent) {
        InteractionMetaController interactionMetaController = InteractionMetaController.INSTANCE;
        interactionMetaController.setMetaInvalidEvent(metaInvalidEvent);
        interactionMetaController.setInteractionGameMeta(miniAppMetaInfo);
        interactionMetaController.setOpenSchemaInfo(schemaInfo);
    }
}
