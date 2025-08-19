package com.bytedance.android.live.core.gl.layer;

import android.opengl.GLSurfaceView;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AnimationLayer {
    public final GLSurfaceView LIZ;
    public final Scene LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationLayer)) {
            return false;
        }
        AnimationLayer animationLayer = (AnimationLayer) obj;
        return Intrinsics.areEqual(this.LIZ, animationLayer.LIZ) && Intrinsics.areEqual(this.LIZIZ, animationLayer.LIZIZ);
    }

    public final int hashCode() {
        GLSurfaceView gLSurfaceView = this.LIZ;
        int iHashCode = (gLSurfaceView == null ? 0 : gLSurfaceView.hashCode()) * 31;
        Scene scene = this.LIZIZ;
        return iHashCode + (scene != null ? scene.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationLayer(view=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Scene getScene() {
        return this.LIZIZ;
    }

    public final GLSurfaceView getView() {
        return this.LIZ;
    }

    public AnimationLayer() {
        this(null, null);
    }

    public AnimationLayer(GLSurfaceView gLSurfaceView, Scene scene) {
        this.LIZ = gLSurfaceView;
        this.LIZIZ = scene;
    }
}
