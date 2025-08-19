package com.byted.mgl.merge.ext.engine.sonic.player;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.sonic.canvas.video.SonicPlayerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicPlayerServiceImpl extends SonicPlayerService {
    public final BdpAppContext appContext;

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService
    public SonicPlayerService.SonicPlayer createPlayer() {
        return new SonicPlayerImpl(this.appContext);
    }

    public SonicPlayerServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }
}
