package com.bytedance.android.live.core.gl.layer;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AnimationLayers {
    public final AnimationLayer LIZ;
    public final AnimationLayer LIZIZ;
    public final AnimationLayer LIZJ;

    public AnimationLayers() {
        this(null, null, null, 7, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationLayers)) {
            return false;
        }
        AnimationLayers animationLayers = (AnimationLayers) obj;
        return Intrinsics.areEqual(this.LIZ, animationLayers.LIZ) && Intrinsics.areEqual(this.LIZIZ, animationLayers.LIZIZ) && Intrinsics.areEqual(this.LIZJ, animationLayers.LIZJ);
    }

    public final int hashCode() {
        AnimationLayer animationLayer = this.LIZ;
        int iHashCode = (animationLayer == null ? 0 : animationLayer.hashCode()) * 31;
        AnimationLayer animationLayer2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (animationLayer2 == null ? 0 : animationLayer2.hashCode())) * 31;
        AnimationLayer animationLayer3 = this.LIZJ;
        return iHashCode2 + (animationLayer3 != null ? animationLayer3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationLayers(backgroundLayer=");
        sb.append(this.LIZ);
        sb.append(", frontendLayer=");
        sb.append(this.LIZIZ);
        sb.append(", overMp4Layer=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnimationLayer getFrontendLayer() {
        return this.LIZIZ;
    }

    public AnimationLayers(AnimationLayer animationLayer, AnimationLayer animationLayer2, AnimationLayer animationLayer3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        animationLayer = (i & 1) != 0 ? null : animationLayer;
        animationLayer2 = (i & 2) != 0 ? null : animationLayer2;
        animationLayer3 = (i & 4) != 0 ? null : animationLayer3;
        this.LIZ = animationLayer;
        this.LIZIZ = animationLayer2;
        this.LIZJ = animationLayer3;
    }
}
