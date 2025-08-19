package com.bytedance.android.ecom.arch.slice.render.widget.fresco;

import X.C1883750z0k;
import X.C1884660z2D;
import X.C1884780z2P;
import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes32.dex */
public final class SlcPipelineDraweeControllerBuilder {
    public static final C1883750z0k LJIIIZ = new BaseControllerListener<Object>() { // from class: X.0z0k
        @Override // com.facebook.drawee.controller.BaseControllerListener
        public final void onIntermediateImageSet(String str, Object obj, Animatable animatable) {
            super.onIntermediateImageSet(str, obj, animatable);
            if (animatable != null && !animatable.isRunning()) {
                animatable.start();
            }
        }

        @Override // com.facebook.drawee.controller.BaseControllerListener
        public final void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map map) {
            if (animatable != null) {
                animatable.start();
            }
        }
    };
    public static final NullPointerException LJIIJ = new NullPointerException("No image request was specified!");
    public static final AtomicLong LJIIJJI = new AtomicLong();
    public Object LIZ;
    public ImageRequest LIZIZ;
    public ImageRequest[] LIZJ;
    public BaseControllerListener<? super ImageInfo> LIZLLL;
    public boolean LJ;
    public SlcPipelineDraweeController LJFF;
    public C1884660z2D LJI;
    public final ImagePipeline LJII;
    public final C1884780z2P LJIIIIZZ;

    public enum CacheLevel {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    public final void LIZIZ() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = false;
        this.LJFF = null;
        this.LJI = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController LIZ() {
        /*
            r10 = this;
            com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController r7 = r10.LJFF
            java.util.concurrent.atomic.AtomicLong r0 = com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder.LJIIJJI
            long r0 = r0.getAndIncrement()
            java.lang.String r8 = java.lang.String.valueOf(r0)
            if (r7 != 0) goto L1b
            com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController r7 = new com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController
            com.bytedance.android.ecom.arch.slice.render.widget.fresco.AsyncDeferredReleaser r2 = com.bytedance.android.ecom.arch.slice.render.widget.fresco.AsyncDeferredReleaser.LIZJ
            X.0z2P r1 = r10.LJIIIIZZ
            com.facebook.common.executors.UiThreadImmediateExecutorService r0 = com.facebook.common.executors.UiThreadImmediateExecutorService.getInstance()
            r7.<init>(r2, r1, r0)
        L1b:
            com.facebook.imagepipeline.request.ImageRequest r1 = r10.LIZIZ
            r9 = 0
            if (r1 == 0) goto L49
            java.lang.Object r0 = r10.LIZ
            X.0z22 r3 = new X.0z22
            r3.<init>()
        L27:
            java.lang.Object r2 = r10.LIZ
            com.facebook.imagepipeline.request.ImageRequest r1 = r10.LIZIZ
            X.0z2D r0 = r10.LJI
            r7.f5353m = r1
            r7.n = r0
            r7.LIZJ(r8, r2)
            r7.l = r9
            r7.p = r3
            com.facebook.drawee.controller.BaseControllerListener<? super com.facebook.imagepipeline.image.ImageInfo> r0 = r10.LIZLLL
            if (r0 == 0) goto L3f
            r7.LIZ(r0)
        L3f:
            boolean r0 = r10.LJ
            if (r0 == 0) goto L48
            X.0z0k r0 = com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder.LJIIIZ
            r7.LIZ(r0)
        L48:
            return r7
        L49:
            com.facebook.imagepipeline.request.ImageRequest[] r6 = r10.LIZJ
            if (r6 == 0) goto L6c
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = r6.length
            r5.<init>(r0)
            int r4 = r6.length
            r3 = 0
        L55:
            if (r3 >= r4) goto L66
            r2 = r6[r3]
            java.lang.Object r1 = r10.LIZ
            X.0z22 r0 = new X.0z22
            r0.<init>()
            r5.add(r0)
            int r3 = r3 + 1
            goto L55
        L66:
            com.facebook.datasource.FirstAvailableDataSourceSupplier r3 = com.facebook.datasource.FirstAvailableDataSourceSupplier.create(r5)
            if (r3 != 0) goto L27
        L6c:
            java.lang.NullPointerException r0 = com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder.LJIIJ
            X.0z1K r3 = new X.0z1K
            r3.<init>(r0)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder.LIZ():com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController");
    }

    public SlcPipelineDraweeControllerBuilder(ImagePipeline imagePipeline, C1884780z2P c1884780z2P) {
        LIZIZ();
        this.LJII = imagePipeline;
        this.LJIIIIZZ = c1884780z2P;
    }
}
