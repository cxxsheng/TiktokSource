package com.bytedance.android.live.broadcastgame.opengame.service;

import X.InterfaceC1466590o9u;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class TrackLynxService extends TrackCommonService implements InterfaceC1466590o9u {
    public final PluginContext e;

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

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.service.TrackCommonService
    public final PluginContext LIZIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        LIZLLL();
        LIZJ();
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
        this.b = System.currentTimeMillis();
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackLynxService(PluginContext pluginContext) {
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.e = pluginContext;
    }
}
