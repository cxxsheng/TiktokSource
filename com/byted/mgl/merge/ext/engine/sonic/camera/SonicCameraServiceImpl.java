package com.byted.mgl.merge.ext.engine.sonic.camera;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.sonic.camera.SonicCameraConfig;
import com.bytedance.sonic.camera.SonicCameraService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicCameraServiceImpl extends SonicCameraService {
    public final String TAG;
    public final BdpAppContext appContext;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public SonicCameraServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.TAG = "SonicCameraServiceImpl";
    }

    @Override // com.bytedance.sonic.camera.SonicCameraService
    public SonicCameraService.SonicCamera requestCamera(SonicCameraConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new MglSonicCameraImpl(this.appContext, config);
    }
}
