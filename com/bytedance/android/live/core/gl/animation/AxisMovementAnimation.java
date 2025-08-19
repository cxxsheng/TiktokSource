package com.bytedance.android.live.core.gl.animation;

import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.android.live.core.gl.core.animation.IAnimation;
import com.bytedance.android.live.core.gl.core.model.ModelParams;
import com.bytedance.android.live.core.gl.core.scene.SceneParams;
import com.bytedance.android.live.core.gl.primitive.Axis;
import com.bytedance.android.live.core.gl.primitive.PositionAdapter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AxisMovementAnimation implements IAnimation {
    public final Axis LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final float LIZLLL;
    public final PositionAdapter LJ;
    public boolean LJFF;
    public boolean LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;

    @Override // com.bytedance.android.live.core.gl.core.animation.IAnimation
    public final boolean isFinished() {
        return this.LJI;
    }

    public final void setInfinite(boolean z) {
        this.LJFF = z;
    }

    @Override // com.bytedance.android.live.core.gl.core.animation.IAnimation
    public final boolean LIZ(RendererParams rendererParams, ModelParams modelParams, SceneParams sceneParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        Intrinsics.checkNotNullParameter(modelParams, "modelParams");
        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
        if (!this.LJIIIIZZ) {
            modelParams.getTransform().LIZLLL(this.LIZ, this.LIZIZ);
            this.LJIIIZ = rendererParams.LJ;
            this.LJIIIIZZ = true;
        }
        if (this.LJI) {
            return true;
        }
        long j = rendererParams.LJ;
        float f = (j - this.LJIIIZ) / this.LIZLLL;
        if (f >= 1.0f) {
            if (this.LJFF) {
                this.LJII = this.LIZIZ;
            } else {
                this.LJII = this.LIZJ;
                this.LJI = true;
            }
            this.LJIIIZ = j;
        } else {
            float f2 = this.LIZIZ;
            this.LJII = f2 + ((this.LIZJ - f2) * f);
        }
        modelParams.getTransform().LIZLLL(this.LIZ, this.LJII);
        return this.LJI;
    }

    public AxisMovementAnimation(Axis axis, float f, float f2, float f3, PositionAdapter positionAdapter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        positionAdapter = (i & 16) != 0 ? null : positionAdapter;
        Intrinsics.checkNotNullParameter(axis, "axis");
        this.LIZ = axis;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = positionAdapter;
    }
}
