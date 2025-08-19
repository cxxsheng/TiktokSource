package com.byted.mgl.minigame.merge.interaction.init;

import com.byted.mgl.minigame.merge.interaction.container.InteractionGameContainerProvider;
import com.byted.mgl.minigame.merge.interaction.meta.InteractionMetaController;
import com.byted.mgl.minigame.merge.interaction.monitor.InteractionGameMonitorServiceImpl;
import com.byted.mgl.minigame.merge.interaction.preload.InteractionPreloader;
import com.bytedance.interaction.game.api.container.IGameContainerProvider;
import com.bytedance.interaction.game.api.init.InteractionGameInitService;
import com.bytedance.interaction.game.api.lifecycle.IGameMonitorService;
import com.bytedance.interaction.game.api.preload.IGamePreloadService;
import com.bytedance.interaction.game.api.service.InteractionServiceManager;

/* loaded from: classes4.dex */
public final class InteractionInitService implements InteractionGameInitService {
    public static final Companion Companion = new Companion();
    public static volatile boolean hasInit;

    public static final class Companion {
        public final boolean getHasInit() {
            return InteractionInitService.hasInit;
        }

        public final void setHasInit(boolean z) {
            InteractionInitService.hasInit = z;
        }
    }

    @Override // com.bytedance.interaction.game.api.init.InteractionGameInitService
    public void initMiniGame() {
        if (hasInit) {
            return;
        }
        hasInit = true;
        InteractionServiceManager interactionServiceManager = InteractionServiceManager.INSTANCE;
        interactionServiceManager.registerService(InteractionGameInitService.class, this, true);
        interactionServiceManager.registerService(IGamePreloadService.class, InteractionPreloader.INSTANCE, true);
        interactionServiceManager.registerService(InteractionMetaController.class, InteractionMetaController.INSTANCE, true);
        interactionServiceManager.registerService(IGameContainerProvider.class, new InteractionGameContainerProvider(), true);
        interactionServiceManager.registerService(IGameMonitorService.class, new InteractionGameMonitorServiceImpl(), true);
    }
}
