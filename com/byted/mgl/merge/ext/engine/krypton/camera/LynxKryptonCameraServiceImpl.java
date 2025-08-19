package com.byted.mgl.merge.ext.engine.krypton.camera;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.lynx.canvas.KryptonCamera;
import com.lynx.canvas.KryptonCameraService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxKryptonCameraServiceImpl extends KryptonCameraService {
    public final BdpAppContext context;

    @Override // com.lynx.canvas.KryptonCameraService
    public KryptonCamera createCamera() {
        return new LynxKryptonCameraImpl(this.context);
    }

    public LynxKryptonCameraServiceImpl(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }
}
