package com.bytedance.android.live.core.gl.core;

import android.opengl.GLSurfaceView;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RenderConstKt {
    public static final Scene getScene(GLSurfaceView gLSurfaceView) {
        Intrinsics.checkNotNullParameter(gLSurfaceView, "<this>");
        Object tag = gLSurfaceView.getTag(R.id.zxp);
        if (tag instanceof Scene) {
            return (Scene) tag;
        }
        return null;
    }

    public static final void setFpsStabilizer(GLSurfaceView gLSurfaceView, FpsStabilizer fpsStabilizer) {
        Intrinsics.checkNotNullParameter(gLSurfaceView, "<this>");
        Intrinsics.checkNotNullParameter(fpsStabilizer, "fpsStabilizer");
        gLSurfaceView.setTag(R.id.zx__res_0x7f0aa8e8, fpsStabilizer);
    }

    public static final void setScene(GLSurfaceView gLSurfaceView, Scene scene) {
        Intrinsics.checkNotNullParameter(gLSurfaceView, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        gLSurfaceView.setTag(R.id.zxp, scene);
    }
}
