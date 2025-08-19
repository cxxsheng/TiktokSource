package com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker;

import X.C1476500oPt;
import android.os.Bundle;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GameFpsMonitor {
    public final ILivePluginInstance LIZ;
    public final PluginContext LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final GameFpsMonitor$fpsCheckTask$1 LJFF;

    public final void LIZ() {
        if (!C1476500oPt.LIZ.getValue().LIZJ() || this.LIZJ > this.LIZLLL) {
            return;
        }
        MainThreadPostUtils.LIZJ(this.LJFF, this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker.GameFpsMonitor$fpsCheckTask$1] */
    public GameFpsMonitor(ILivePluginInstance iLivePluginInstance, PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.LIZ = iLivePluginInstance;
        this.LIZIZ = pluginContext;
        C1476500oPt c1476500oPt = C1476500oPt.LIZ;
        this.LIZLLL = c1476500oPt.getValue().LIZIZ();
        this.LJ = c1476500oPt.getValue().LIZ();
        this.LJFF = new Runnable() { // from class: com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker.GameFpsMonitor$fpsCheckTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ILivePluginInstance iLivePluginInstance2 = this.a.LIZ;
                if (iLivePluginInstance2 != null) {
                    iLivePluginInstance2.execCommandAsync("command_sonic_performance_timing", new Bundle(), new ALambdaS1015S0100000_30(this.a, 7));
                }
            }
        };
    }
}
