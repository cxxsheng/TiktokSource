package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1463170o4O;
import X.C1463530o4y;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466630o9y;
import X.InterfaceC1466690oA4;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenFeatureIconStateService implements InterfaceC1466690oA4, InterfaceC1466590o9u, InterfaceC1466630o9y {
    public final PluginContext a;

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
    }

    @Override // X.InterfaceC1466630o9y
    public final void onAppStartFail() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
    }

    @Override // X.InterfaceC1466630o9y
    public final void onAppStartSuc() {
        String strLJ;
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C1463530o4y c1463530o4yLJ = this.a.getPluginInfo().LJ();
        if (c1463530o4yLJ == null || (strLJ = c1463530o4yLJ.LJ()) == null) {
            strLJ = "";
        }
        rxBusLIZJ.LIZ(new C1463170o4O(strLJ, null, true, true, 2));
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        String strLJ;
        C1463530o4y c1463530o4yLJ = this.a.getPluginInfo().LJ();
        if (c1463530o4yLJ == null || (strLJ = c1463530o4yLJ.LJ()) == null) {
            strLJ = "";
        }
        if (strLJ.length() > 0 && !this.a.isPreview()) {
            RxBus.LIZJ().LIZ(new C1463170o4O(strLJ, ReloadPanelType.FROM_CAHCE, false, false, 4));
        }
    }

    @Override // X.InterfaceC1466630o9y
    public final void passMessage(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public OpenFeatureIconStateService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
    }
}
