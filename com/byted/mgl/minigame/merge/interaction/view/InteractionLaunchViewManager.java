package com.byted.mgl.minigame.merge.interaction.view;

import android.view.View;
import com.byted.mgl.minigame.merge.interaction.context.InteractionAppContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.view.LaunchLoadingView;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.ALambdaS109S1000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class InteractionLaunchViewManager {
    public static final InteractionLaunchViewManager INSTANCE = new InteractionLaunchViewManager();
    public static AtomicReference<LaunchLoadingView> launchViewCache = new AtomicReference<>();

    public final View getLoadView(SchemaInfo schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        LaunchLoadingView andSet = launchViewCache.getAndSet(null);
        if (andSet == null) {
            return createLoadView(schemaInfo.toSchema());
        }
        return andSet;
    }

    public final void preloadLoadingView(String schemaInfo) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        if (launchViewCache.get() != null) {
            return;
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS109S1000000_11(schemaInfo, 1));
    }

    public final LaunchLoadingView createLoadView(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(schema);
        if (schemaInfo == null) {
            return null;
        }
        return ((MiniGameLaunchViewService) InteractionAppContext.INSTANCE.getOrCreateAppContext(schemaInfo, schemaInfo.getAppId()).getService(MiniGameLaunchViewService.class)).createLoadingView();
    }
}
