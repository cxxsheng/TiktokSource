package com.bytedance.android.live.broadcastgame;

import X.AbstractC1459490nyS;
import X.C1425110n50;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.broadcast.service.InteractPluginService;
import com.bytedance.android.live.broadcast.widget.InteractToolPerformanceWidget;
import com.bytedance.android.live.broadcast.widget.InteractToolsServiceWidget;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AnchorInteractToolsService implements IBroadcastInteractToolsService {
    public final Lazy interactPluginService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(191));

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public Class<? extends Widget> getInteractToolPerformanceWidgetClass() {
        return InteractToolPerformanceWidget.class;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public LiveWidget getInteractToolsServiceWidget() {
        return new InteractToolsServiceWidget();
    }

    public final IInteractPluginService getInteractPluginService() {
        return (IInteractPluginService) this.interactPluginService$delegate.getValue();
    }

    public AnchorInteractToolsService() {
        ServiceManager.registerService(IInteractPluginService.class, new InteractPluginService());
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public Set<String> getRunningInteractPlugins() {
        Set<String> runningInteractPlugins;
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService == null || (runningInteractPlugins = interactPluginService.getRunningInteractPlugins()) == null) {
            return SetsKt__SetsKt.emptySet();
        }
        return runningInteractPlugins;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public List<String> getRunningInteractToolsIds() {
        List<String> runningPluginIds;
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService == null || (runningPluginIds = interactPluginService.getRunningPluginIds()) == null) {
            return new ArrayList();
        }
        return runningPluginIds;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public boolean closeAllInteractPlugin(boolean z) {
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService != null) {
            return interactPluginService.closeAllPlugin(z);
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public void removeInteractToolsMobInfo(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService != null) {
            interactPluginService.removeInteractToolsMobInfo(pluginId);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public C1425110n50 getInteractToolsMobInfo(String pluginId) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService != null) {
            return interactPluginService.getInteractToolsMobInfo(pluginId);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public void hideInteractPluginCard(String pluginId) {
        IInteractPluginService interactPluginService;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        if (pluginId.length() != 0 && (interactPluginService = getInteractPluginService()) != null) {
            interactPluginService.hidePlugin(pluginId);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public boolean showInteractPluginCard(String pluginId) {
        IInteractPluginService interactPluginService;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        if (pluginId.length() == 0 || (interactPluginService = getInteractPluginService()) == null) {
            return false;
        }
        return interactPluginService.showPlugin(pluginId);
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public boolean closeInteractPluginCard(String pluginId, boolean z) {
        IInteractPluginService interactPluginService;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        if (pluginId.length() == 0 || (interactPluginService = getInteractPluginService()) == null) {
            return false;
        }
        return interactPluginService.closePlugin(pluginId, z);
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public void createInteractPluginCard(String pluginId, View view) {
        IInteractPluginService interactPluginService;
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        if (pluginId.length() != 0 && view != null && (interactPluginService = getInteractPluginService()) != null) {
            interactPluginService.startPlugin(pluginId, view, null);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public AbstractC1459490nyS getInteractPluginWidget(Fragment fragment, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService != null) {
            return interactPluginService.getInteractToolsWidget(fragment, fragmentManager);
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public void putInteractToolsMobInfo(String pluginId, C1425110n50 info) {
        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
        Intrinsics.checkNotNullParameter(info, "info");
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService != null) {
            interactPluginService.putInteractToolsMobInfo(pluginId, info);
        }
    }

    @Override // com.bytedance.android.live.broadcast.api.interacttools.IBroadcastInteractToolsService
    public boolean openPluginMiniApp(String schema, String str, String str2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        IInteractPluginService interactPluginService = getInteractPluginService();
        if (interactPluginService != null) {
            return interactPluginService.openInteractivePluginMiniApp(schema, str, map, str2);
        }
        return false;
    }
}
