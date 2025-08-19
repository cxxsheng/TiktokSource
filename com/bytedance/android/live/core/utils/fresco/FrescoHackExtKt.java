package com.bytedance.android.live.core.utils.fresco;

import X.C1889550zA6;
import X.C1890170zB6;
import X.InterfaceC1890990zCQ;
import android.content.Context;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FrescoHackExtKt {
    public static final void LIZIZ(AnimatedDrawable2 animatedDrawable2) {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = C1889550zA6.LIZ;
        if (animatedDrawable2 != null) {
            final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
            C1889550zA6.LIZIZ(animatedDrawable2, new InterfaceC1890990zCQ(animationBackend) { // from class: X.0zCd
                public final C1891130zCe LIZ;
                public long LIZIZ = -1;

                @Override // X.InterfaceC1890990zCQ
                public final InterfaceC1890990zCQ LJ(InterfaceC1890990zCQ interfaceC1890990zCQ) {
                    return null;
                }

                @Override // X.InterfaceC1890990zCQ
                public final void setStartTime(long j) {
                }

                @Override // X.InterfaceC1890990zCQ
                public final boolean LIZLLL() {
                    this.LIZ.getClass();
                    return false;
                }

                @Override // X.InterfaceC1890990zCQ
                public final long LJFF() {
                    long j = this.LIZIZ;
                    if (j != -1) {
                        return j;
                    }
                    this.LIZIZ = 0L;
                    int frameCount = this.LIZ.getFrameCount();
                    for (int i = 0; i < frameCount; i++) {
                        this.LIZIZ += this.LIZ.getFrameDurationMs(i);
                    }
                    return this.LIZIZ;
                }

                {
                    this.LIZ = new C1891130zCe(animationBackend);
                }

                @Override // X.InterfaceC1890990zCQ
                public final long LIZIZ(int i) {
                    long frameDurationMs = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        frameDurationMs += this.LIZ.getFrameDurationMs(i);
                    }
                    return frameDurationMs;
                }

                @Override // X.InterfaceC1890990zCQ
                public final long LIZ(long j) {
                    long jLJFF = LJFF();
                    long frameDurationMs = 0;
                    if (jLJFF == 0) {
                        return -1L;
                    }
                    LIZLLL();
                    long jLJFF2 = j / LJFF();
                    this.LIZ.getClass();
                    if (jLJFF2 >= 1) {
                        return -1L;
                    }
                    long j2 = j % jLJFF;
                    int frameCount = this.LIZ.getFrameCount();
                    for (int i = 0; i < frameCount && frameDurationMs <= j2; i++) {
                        frameDurationMs += this.LIZ.getFrameDurationMs(i);
                    }
                    return j + (frameDurationMs - j2);
                }

                @Override // X.InterfaceC1890990zCQ
                public final int LIZJ(long j, long j2) {
                    LIZLLL();
                    long jLJFF = j / LJFF();
                    this.LIZ.getClass();
                    if (jLJFF >= 1) {
                        return -1;
                    }
                    int i = 0;
                    long frameDurationMs = 0;
                    do {
                        frameDurationMs += this.LIZ.getFrameDurationMs(i);
                        i++;
                    } while (j % LJFF() >= frameDurationMs);
                    return i - 1;
                }
            });
        }
    }

    public static final void setDropFramesFrameScheduler(AnimatedDrawable2 animatedDrawable2) {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = C1889550zA6.LIZ;
        if (animatedDrawable2 != null) {
            C1889550zA6.LIZIZ(animatedDrawable2, new C1890170zB6(animatedDrawable2.getAnimationBackend()));
        }
    }

    public static final void setFrameScheduler(AnimatedDrawable2 animatedDrawable2, InterfaceC1890990zCQ interfaceC1890990zCQ) {
        if (interfaceC1890990zCQ != null && animatedDrawable2 != null) {
            C1889550zA6.LIZIZ(animatedDrawable2, interfaceC1890990zCQ);
        }
    }

    public static void LIZ(PipelineDraweeController pipelineDraweeController, Context context, String sourceUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        C1889550zA6.LIZ(context, pipelineDraweeController, sourceUri, false);
    }
}
