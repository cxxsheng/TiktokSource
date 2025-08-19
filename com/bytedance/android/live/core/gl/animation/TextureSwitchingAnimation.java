package com.bytedance.android.live.core.gl.animation;

import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.animation.IAnimation;
import com.bytedance.android.live.core.gl.core.model.ModelParams;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TextureSwitchingAnimation implements IAnimation {
    public final int[] LIZ;
    public final float LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public long LJ;
    public boolean LJFF;

    @Override // com.bytedance.android.live.core.gl.core.animation.IAnimation
    public final boolean isFinished() {
        return this.LJFF;
    }

    public final void setInfinite(boolean z) {
        this.LIZJ = z;
    }

    public TextureSwitchingAnimation(int[] textureIds, float f) {
        Intrinsics.checkNotNullParameter(textureIds, "textureIds");
        this.LIZ = textureIds;
        this.LIZIZ = f;
        this.LIZJ = true;
        this.LJ = -1L;
    }

    @Override // com.bytedance.android.live.core.gl.core.animation.IAnimation
    public final boolean LIZ(RendererParams rendererParams, ModelParams modelParams, SceneParams sceneParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        Intrinsics.checkNotNullParameter(modelParams, "modelParams");
        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
        boolean z = this.LJFF;
        if (z) {
            return z;
        }
        long j = rendererParams.LJ;
        if (j - this.LJ >= this.LIZIZ) {
            int i = this.LIZLLL + 1;
            this.LIZLLL = i;
            int[] iArr = this.LIZ;
            if (i >= iArr.length) {
                if (this.LIZJ) {
                    this.LIZLLL = 0;
                } else {
                    this.LIZLLL = iArr.length - 1;
                    this.LJFF = true;
                }
            }
            modelParams.LIZIZ = iArr[this.LIZLLL];
            this.LJ = j;
        }
        return this.LJFF;
    }
}
