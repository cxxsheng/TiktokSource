package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884710z2I extends AbstractC337040D3b {
    public static final C1884710z2I LIZ = new C1884710z2I();
    public static C1884780z2P LIZIZ;
    public static WeakReference<Drawable> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0227  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [T] */
    /* JADX WARN: Type inference failed for: r0v50, types: [T, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v76, types: [com.facebook.imagepipeline.request.ImageRequest[]] */
    /* JADX WARN: Type inference failed for: r0v85 */
    @Override // X.AbstractC337040D3b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.net.Uri r21, final com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView r22, final X.C1884660z2D r23, java.lang.Object r24, final X.C1884610z28 r25, kotlin.jvm.functions.Function1 r26) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1884710z2I.LIZLLL(android.net.Uri, com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView, X.0z2D, java.lang.Object, X.0z28, kotlin.jvm.functions.Function1):boolean");
    }

    public static void LJ(ImageRequest[] imageRequestArr, final SlcAsyncImageElementView slcAsyncImageElementView, final Object obj, final C1884660z2D c1884660z2D, C1884680z2F c1884680z2F, final ControllerListener controllerListener, final InterfaceC1884700z2H interfaceC1884700z2H) {
        ImageRequest imageRequest;
        C1886380z4z c1886380z4z;
        C1886280z4p c1886280z4p;
        CacheKey bitmapCacheKey;
        final CloseableReference<CloseableImage> closeableReferenceLIZJ;
        Drawable drawable;
        C1886280z4p c1886280z4p2;
        C1886280z4p c1886280z4p3;
        if (imageRequestArr != null && imageRequestArr.length != 0) {
            c1884680z2F.getClass();
            boolean z = obj instanceof C1886280z4p;
            if (z && (c1886280z4p3 = (C1886280z4p) obj) != null && c1886280z4p3.LJIIJ() != null && imageRequestArr != null) {
                imageRequest = (ImageRequest) ArraysKt___ArraysKt.firstOrNull(imageRequestArr);
            } else {
                imageRequest = null;
            }
            c1884680z2F.LIZJ = imageRequest;
            if (obj instanceof C1886380z4z) {
                c1886380z4z = (C1886380z4z) obj;
            } else {
                c1886380z4z = null;
            }
            final ImageRequest[] first = ImageExtensionsKt.LJJIJ(c1886380z4z, imageRequestArr, null).getFirst();
            ImagePipeline imagePipeline = Fresco.getImagePipelineFactory().getImagePipeline();
            for (final ImageRequest imageRequest2 : first) {
                CacheKeyFactory cacheKeyFactory = imagePipeline.getCacheKeyFactory();
                if (cacheKeyFactory != null && imageRequest2 != null) {
                    if (imageRequest2.getPostprocessor() != null) {
                        bitmapCacheKey = cacheKeyFactory.getPostprocessedBitmapCacheKey(imageRequest2, obj);
                    } else {
                        bitmapCacheKey = cacheKeyFactory.getBitmapCacheKey(imageRequest2, obj);
                    }
                    if (bitmapCacheKey != null && ((closeableReferenceLIZJ = C1884750z2M.LIZJ(Fresco.getImagePipelineFactory().getImagePipeline().getBitmapMemoryCache(), bitmapCacheKey)) != null || (closeableReferenceLIZJ = Fresco.getImagePipelineFactory().getImagePipeline().getCachedImage(bitmapCacheKey)) != null)) {
                        C1884780z2P c1884780z2P = LIZIZ;
                        if (c1884780z2P == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("defaultDrawableFactory");
                            c1884780z2P = null;
                        }
                        WeakReference<Drawable> weakReference = LIZJ;
                        if (weakReference != null) {
                            drawable = weakReference.get();
                        } else {
                            drawable = null;
                        }
                        final Drawable drawableLIZ = C1884750z2M.LIZ(closeableReferenceLIZJ, c1884780z2P, drawable);
                        if (drawableLIZ != null) {
                            UiThreadImmediateExecutorService.getInstance().execute(new Runnable() { // from class: X.0z2G
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Animatable animatable;
                                    Object obj2 = drawableLIZ;
                                    if (obj2 instanceof Animatable) {
                                        animatable = (Animatable) obj2;
                                    } else {
                                        animatable = null;
                                    }
                                    C1884710z2I.LIZJ = new WeakReference<>(drawableLIZ);
                                    interfaceC1884700z2H.LIZ(closeableReferenceLIZJ, drawableLIZ);
                                    if (animatable != null) {
                                        animatable.start();
                                    }
                                    C0OL0.LIZ(closeableReferenceLIZJ.get(), imageRequest2, obj);
                                }
                            });
                            RequestListener requestListenerForRequest = imagePipeline.getRequestListenerForRequest(imageRequest2, null);
                            requestListenerForRequest.onRequestStart(imageRequest2, obj, GeckoXAdapter.INVALID_BUCKET_ID, false);
                            requestListenerForRequest.onRequestSuccess(imageRequest2, GeckoXAdapter.INVALID_BUCKET_ID, false);
                            if (z && (c1886280z4p2 = (C1886280z4p) obj) != null) {
                                long jNanoTime = System.nanoTime();
                                long j = c1886280z4p2.LJIJ;
                                long j2 = c1886280z4p2.LJIJI;
                                if (j <= j2 && j2 <= jNanoTime) {
                                    long j3 = c1886280z4p2.LJIIZILJ;
                                    if (j >= j3) {
                                        if (Long.valueOf((jNanoTime - j2) + (j - j3)).longValue() > 0) {
                                            c1886280z4p2.LJ("ec_local_duration", Double.valueOf(r5.longValue() / 1000000.0f));
                                        }
                                    }
                                }
                                c1886280z4p2.LJIIZILJ = -1L;
                                c1886280z4p2.LJIJ = -1L;
                                c1886280z4p2.LJIJI = -1L;
                                c1886280z4p2.LJIJJ = -1L;
                                c1886280z4p2.LJIJJLI = -1L;
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            if (z && (c1886280z4p = (C1886280z4p) obj) != null) {
                c1886280z4p.LJIJJ = System.nanoTime();
            }
            C1884750z2M.LJ(new Runnable() { // from class: X.0z25
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    BaseControllerListener<? super ImageInfo> baseControllerListener;
                    C1886280z4p c1886280z4p4;
                    C1886280z4p c1886280z4p5;
                    Object obj2 = obj;
                    if ((obj2 instanceof C1886280z4p) && (c1886280z4p5 = (C1886280z4p) obj2) != null) {
                        c1886280z4p5.LJIJJLI = System.nanoTime();
                    }
                    SlcPipelineDraweeControllerBuilder controllerBuilder = slcAsyncImageElementView.getControllerBuilder();
                    SlcPipelineDraweeController controller = slcAsyncImageElementView.getController();
                    controllerBuilder.LIZIZ();
                    controllerBuilder.LJ = true;
                    controllerBuilder.LJFF = controller;
                    C1884660z2D c1884660z2D2 = c1884660z2D;
                    if (c1884660z2D2 != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    SlcDebug.LIZ(z2, null, null);
                    controllerBuilder.LJI = c1884660z2D2;
                    Object obj3 = obj;
                    ImageRequest[] imageRequestArr2 = first;
                    ControllerListener<? super ImageInfo> controllerListener2 = controllerListener;
                    if (obj3 != null) {
                        controllerBuilder.LIZ = obj3;
                    }
                    if (imageRequestArr2.length > 1) {
                        controllerBuilder.LIZJ = imageRequestArr2;
                    } else {
                        controllerBuilder.LIZIZ = (ImageRequest) ArraysKt___ArraysKt.firstOrNull(imageRequestArr2);
                    }
                    if (controllerListener2 instanceof BaseControllerListener) {
                        baseControllerListener = (BaseControllerListener) controllerListener2;
                    } else {
                        baseControllerListener = null;
                    }
                    controllerBuilder.LIZLLL = baseControllerListener;
                    slcAsyncImageElementView.setDraweeController(controllerBuilder.LIZ());
                    Object obj4 = obj;
                    if ((obj4 instanceof C1886280z4p) && (c1886280z4p4 = (C1886280z4p) obj4) != null) {
                        long jNanoTime2 = System.nanoTime();
                        long j4 = c1886280z4p4.LJIJJ;
                        long j5 = c1886280z4p4.LJIJJLI;
                        if (j4 <= j5 && j5 <= jNanoTime2) {
                            long j6 = c1886280z4p4.LJIJI;
                            if (j4 >= j6) {
                                long j7 = c1886280z4p4.LJIJ;
                                if (j6 >= j7) {
                                    long j8 = c1886280z4p4.LJIIZILJ;
                                    if (j7 >= j8) {
                                        if (Long.valueOf((jNanoTime2 - j5) + (j4 - j6) + (j7 - j8)).longValue() > 0) {
                                            c1886280z4p4.LJ("ec_local_duration", Double.valueOf(r5.longValue() / 1000000.0f));
                                        }
                                    }
                                }
                            }
                        }
                        c1886280z4p4.LJIIZILJ = -1L;
                        c1886280z4p4.LJIJ = -1L;
                        c1886280z4p4.LJIJI = -1L;
                        c1886280z4p4.LJIJJ = -1L;
                        c1886280z4p4.LJIJJLI = -1L;
                    }
                }
            });
        }
    }
}
