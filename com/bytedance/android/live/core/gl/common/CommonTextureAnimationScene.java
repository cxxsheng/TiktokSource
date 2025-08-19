package com.bytedance.android.live.core.gl.common;

import X.C1895420zJZ;
import com.bytedance.android.live.core.gl.camera.BaseCamera;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;
import com.bytedance.android.live.core.gl.core.shader.Shaders;
import com.bytedance.android.live.core.gl.primitive.Align;
import com.bytedance.android.live.core.gl.screen.IOpenGLScreen;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CommonTextureAnimationScene extends Scene {
    public IOpenGLScreen LJ;

    public CommonTextureAnimationScene() {
        this(null, 1, null);
    }

    public final void setOpenGLScreen(IOpenGLScreen iOpenGLScreen) {
        this.LJ = iOpenGLScreen;
    }

    @Override // com.bytedance.android.live.core.gl.core.scene.Scene
    public final void LIZIZ(RendererParams rendererParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        super.LIZIZ(rendererParams);
    }

    @Override // com.bytedance.android.live.core.gl.core.scene.Scene
    public final void LIZ(RendererParams rendererParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        this.LIZJ = rendererParams;
        C1895420zJZ c1895420zJZ = rendererParams.getManagers().LIZIZ;
        Shaders shader = Shaders.DEFAULT_TEXTURE_SHADER;
        c1895420zJZ.getClass();
        Intrinsics.checkNotNullParameter(shader, "shader");
        int iOrdinal = shader.ordinal();
        if (!c1895420zJZ.LIZ.containsKey(Integer.valueOf(iOrdinal))) {
            c1895420zJZ.LIZ.put(Integer.valueOf(iOrdinal), shader.createShader());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CommonTextureAnimationScene(SceneParams sp, int i, DefaultConstructorMarker defaultConstructorMarker) {
        sp = (i & 1) != 0 ? new SceneParams(0) : sp;
        Intrinsics.checkNotNullParameter(sp, "sp");
        super(sp);
    }

    @Override // com.bytedance.android.live.core.gl.core.scene.Scene
    public final void LIZJ(RendererParams rendererParams, int i, int i2) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        float openGLWidth = 1.0f;
        if (i > i2) {
            BaseCamera baseCamera = this.LIZ.LIZ;
            IOpenGLScreen iOpenGLScreen = this.LJ;
            if (iOpenGLScreen != null) {
                openGLWidth = iOpenGLScreen.getOpenGLWidth();
            }
            baseCamera.LJIIIZ = openGLWidth;
            baseCamera.LJIIIIZZ = 0.0f;
            baseCamera.LJIIJ = BaseCamera.ClampType.VERTICAL;
        } else {
            BaseCamera baseCamera2 = this.LIZ.LIZ;
            IOpenGLScreen iOpenGLScreen2 = this.LJ;
            if (iOpenGLScreen2 != null) {
                openGLWidth = iOpenGLScreen2.getOpenGLWidth();
            }
            baseCamera2.LJIIIIZZ = openGLWidth;
            baseCamera2.LJIIIZ = 0.0f;
            baseCamera2.LJIIJ = BaseCamera.ClampType.HORIZONTAL;
        }
        BaseCamera baseCamera3 = this.LIZ.LIZ;
        Align align = Align.CENTER;
        baseCamera3.getClass();
        Intrinsics.checkNotNullParameter(align, "align");
        baseCamera3.LJII = align;
        this.LIZ.LIZ.LIZ();
        super.LIZJ(rendererParams, i, i2);
    }
}
