package com.bytedance.android.live.core.gl.common;

import android.opengl.GLSurfaceView;
import com.bytedance.android.live.core.gl.screen.IOpenGLScreen;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FullScreenWithoutStatusBar implements IOpenGLScreen {
    public final GLSurfaceView LIZ;

    @Override // com.bytedance.android.live.core.gl.screen.IOpenGLScreen
    public float getOpenGLWidth() {
        return 375.0f;
    }

    public float getOpenGLHeight() {
        return ((this.LIZ.getHeight() * 1.0f) / this.LIZ.getWidth()) * getOpenGLWidth();
    }

    public FullScreenWithoutStatusBar(GLSurfaceView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }
}
