package com.byted.mgl.merge.ext.engine.krypton.player;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.lynx.canvas.KryptonVideoPlayer;
import com.lynx.canvas.KryptonVideoPlayerService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxKryptonVideoPlayerServiceImpl extends KryptonVideoPlayerService {
    public final BdpAppContext appContext;

    @Override // com.lynx.canvas.KryptonVideoPlayerService
    public KryptonVideoPlayer createVideoPlayer(Map<String, String> map) {
        return new LynxKryptonVideoPlayerImpl(this.appContext, map);
    }

    public LynxKryptonVideoPlayerServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }
}
