package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.service.plug.image.fresco.TagCompat;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0zFC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892710zFC {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZIZ(Context context) {
        AtomicBoolean atomicBoolean = LIZ;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (atomicBoolean) {
            if (atomicBoolean.get()) {
                return;
            }
            ImagePipelineConfig.Builder builderNewBuilder = ImagePipelineConfig.newBuilder(context);
            builderNewBuilder.setBitmapsConfig(Bitmap.Config.RGB_565);
            builderNewBuilder.setDownsampleEnabled(true);
            Fresco.initialize(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), builderNewBuilder.build());
            atomicBoolean.set(true);
        }
    }

    public static Bitmap LJ(Bitmap bitmap, BdpLoadImageOptions bdpLoadImageOptions) {
        int height;
        float width = bdpLoadImageOptions.targetWidth / bitmap.getWidth();
        float height2 = bdpLoadImageOptions.targetHeight / bitmap.getHeight();
        int width2 = bitmap.getWidth();
        int height3 = bitmap.getHeight();
        Matrix matrix = new Matrix();
        int width3 = 0;
        if (width > height2) {
            height3 = (int) Math.ceil(bitmap.getHeight() * (height2 / width));
            height = (bitmap.getHeight() - height3) / 2;
            height2 = bdpLoadImageOptions.targetHeight / height3;
        } else {
            width2 = (int) Math.ceil(bitmap.getWidth() * (width / height2));
            width3 = (bitmap.getWidth() - width2) / 2;
            width = bdpLoadImageOptions.targetWidth / width2;
            height = 0;
        }
        matrix.preScale(width, height2);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, width3, height, width2, height3, matrix, true);
    }

    public static void LIZJ(Context context, final BdpLoadImageOptions bdpLoadImageOptions) throws Exception {
        ImageView imageView;
        Object obj;
        if (context != null && bdpLoadImageOptions != null) {
            LIZIZ(context);
            C1892720zFD c1892720zFD = new C1892720zFD(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
            View view = bdpLoadImageOptions.targetView;
            C1892750zFG c1892750zFG = null;
            if (view instanceof ImageView) {
                imageView = (ImageView) view;
            } else {
                try {
                    throw new Exception("There needs an ImageView");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.ima.fre.ima51", "loim", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("frescoImageLoader", e);
                    imageView = null;
                }
            }
            String str = bdpLoadImageOptions.url;
            if (str != null) {
                Uri uri = Uri.parse(str);
                c1892720zFD.LJ = uri;
                c1892720zFD.LJIILLIIL = ImageRequestBuilder.newBuilderWithSource(uri);
            } else {
                File file = bdpLoadImageOptions.file;
                if (file != null) {
                    Uri uriFromFile = Uri.fromFile(file);
                    c1892720zFD.LJ = uriFromFile;
                    c1892720zFD.LJIILLIIL = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
                } else {
                    int i = bdpLoadImageOptions.drawableResId;
                    if (i != 0) {
                        Uri uriBuild = new Uri.Builder().scheme("res").path(String.valueOf(i)).build();
                        c1892720zFD.LJ = uriBuild;
                        c1892720zFD.LJIILLIIL = ImageRequestBuilder.newBuilderWithSource(uriBuild);
                    } else {
                        Uri uri2 = bdpLoadImageOptions.uri;
                        if (uri2 != null) {
                            c1892720zFD.LJ = uri2;
                            c1892720zFD.LJIILLIIL = ImageRequestBuilder.newBuilderWithSource(uri2);
                        } else {
                            throw new NullPointerException("no image to load");
                        }
                    }
                }
            }
            if (bdpLoadImageOptions.clearTag) {
                TagCompat.LIZ(imageView, null);
            }
            if (bdpLoadImageOptions.targetHeight > 0 && bdpLoadImageOptions.targetWidth > 0) {
                c1892720zFD.LIZLLL = new BasePostprocessor() { // from class: X.0wGq
                    @Override // com.facebook.imagepipeline.request.BasePostprocessor
                    public final void process(Bitmap bitmap, Bitmap bitmap2) {
                        super.process(bitmap, bitmap2);
                    }

                    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                        BdpLoadImageOptions bdpLoadImageOptions2 = bdpLoadImageOptions;
                        int i2 = bdpLoadImageOptions2.targetHeight;
                        int i3 = bdpLoadImageOptions2.targetWidth;
                        if (bdpLoadImageOptions2.isCenterInside) {
                            float width = bitmap.getWidth() / bitmap.getHeight();
                            if (bitmap.getHeight() > bitmap.getWidth()) {
                                i2 = bdpLoadImageOptions.targetHeight;
                            } else {
                                i2 = (int) (bdpLoadImageOptions.targetWidth / width);
                            }
                            if (bitmap.getHeight() > bitmap.getWidth()) {
                                i3 = (int) (bdpLoadImageOptions.targetHeight * width);
                            } else {
                                i3 = bdpLoadImageOptions.targetWidth;
                            }
                        }
                        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(i3, i2);
                        try {
                            Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
                            BdpLoadImageOptions bdpLoadImageOptions3 = bdpLoadImageOptions;
                            if (bdpLoadImageOptions3.isCenterCrop) {
                                C1892710zFC.LIZ(C1892710zFC.LJ(bitmap, bdpLoadImageOptions3), bitmap2, bdpLoadImageOptions);
                            } else if (bdpLoadImageOptions3.isFitStart) {
                                float width2 = bdpLoadImageOptions3.targetWidth / bitmap.getWidth();
                                Math.ceil(bitmap.getHeight() * width2);
                                Matrix matrix = new Matrix();
                                matrix.preScale(width2, width2);
                                C1892710zFC.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true), bitmap2, bdpLoadImageOptions);
                            } else {
                                C1892710zFC.LIZLLL(bitmap, bitmap2, i2, i3, bdpLoadImageOptions3);
                            }
                            return CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                        } finally {
                            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                        }
                    }
                };
            }
            if (bdpLoadImageOptions.isCenterInside) {
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
                ScalingUtils.ScaleType scaleType2 = ScalingUtils.ScaleType.FIT_CENTER;
                c1892720zFD.LJIILIIL = C1892720zFD.LIZ(scaleType, scaleType2);
                c1892720zFD.LJIIJJI = C1892720zFD.LIZ(ImageView.ScaleType.FIT_CENTER, scaleType2);
                c1892720zFD.LJIIJ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_CENTER, scaleType2);
                c1892720zFD.LJIIIZ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_CENTER, scaleType2);
            } else if (bdpLoadImageOptions.isCenterCrop) {
                ImageView.ScaleType scaleType3 = ImageView.ScaleType.FIT_CENTER;
                ScalingUtils.ScaleType scaleType4 = ScalingUtils.ScaleType.FIT_CENTER;
                c1892720zFD.LJIILIIL = C1892720zFD.LIZ(scaleType3, scaleType4);
                c1892720zFD.LJIIJJI = C1892720zFD.LIZ(ImageView.ScaleType.FIT_CENTER, scaleType4);
                c1892720zFD.LJIIJ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_CENTER, scaleType4);
                c1892720zFD.LJIIIZ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_CENTER, scaleType4);
            } else if (bdpLoadImageOptions.isFitXY) {
                ImageView.ScaleType scaleType5 = ImageView.ScaleType.FIT_XY;
                ScalingUtils.ScaleType scaleType6 = ScalingUtils.ScaleType.FIT_CENTER;
                c1892720zFD.LJIILIIL = C1892720zFD.LIZ(scaleType5, scaleType6);
                c1892720zFD.LJIIJJI = C1892720zFD.LIZ(ImageView.ScaleType.FIT_XY, scaleType6);
                c1892720zFD.LJIIJ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_XY, scaleType6);
                c1892720zFD.LJIIIZ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_XY, scaleType6);
            } else if (bdpLoadImageOptions.isFitStart) {
                ImageView.ScaleType scaleType7 = ImageView.ScaleType.FIT_START;
                ScalingUtils.ScaleType scaleType8 = ScalingUtils.ScaleType.FIT_CENTER;
                c1892720zFD.LJIILIIL = C1892720zFD.LIZ(scaleType7, scaleType8);
                c1892720zFD.LJIIJJI = C1892720zFD.LIZ(ImageView.ScaleType.FIT_START, scaleType8);
                c1892720zFD.LJIIJ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_START, scaleType8);
                c1892720zFD.LJIIIZ = C1892720zFD.LIZ(ImageView.ScaleType.FIT_START, scaleType8);
            }
            int i2 = bdpLoadImageOptions.errorResId;
            if (i2 != 0) {
                c1892720zFD.LJIIIIZZ = c1892720zFD.LIZ.getResources().getDrawable(i2);
            }
            int i3 = bdpLoadImageOptions.placeholderResId;
            if (i3 != 0) {
                c1892720zFD.LJII = c1892720zFD.LIZ.getResources().getDrawable(i3);
            }
            float f = bdpLoadImageOptions.bitmapAngle;
            if ((f != 0.0f || bdpLoadImageOptions.bitmapAngles != null) && (bdpLoadImageOptions.targetHeight <= 0 || bdpLoadImageOptions.targetWidth <= 0)) {
                if (bdpLoadImageOptions.isFitXY) {
                    float[] fArr = bdpLoadImageOptions.bitmapAngles;
                    if (fArr != null) {
                        float f2 = fArr[0];
                        float f3 = fArr[1];
                        float f4 = fArr[2];
                        float f5 = fArr[3];
                        if (c1892720zFD.LJIILJJIL == null) {
                            c1892720zFD.LJIILJJIL = new RoundingParams();
                        }
                        c1892720zFD.LJIILJJIL.setCornersRadii(f2, f3, f4, f5);
                    } else if (f != 0.0f) {
                        int i4 = (int) f;
                        if (c1892720zFD.LJIILJJIL == null) {
                            c1892720zFD.LJIILJJIL = new RoundingParams();
                        }
                        c1892720zFD.LJIILJJIL.setCornersRadius(i4);
                    }
                } else {
                    c1892720zFD.LIZLLL = new BasePostprocessor() { // from class: X.0wGp
                        @Override // com.facebook.imagepipeline.request.BasePostprocessor
                        public final void process(Bitmap bitmap, Bitmap bitmap2) {
                            super.process(bitmap, bitmap2);
                        }

                        @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                        public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                            CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap.getWidth(), bitmap.getHeight());
                            try {
                                C1892710zFC.LJFF(bitmap, closeableReferenceCreateBitmap.get(), (int) bdpLoadImageOptions.bitmapAngle);
                                return CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                            }
                        }
                    };
                }
            }
            int i5 = bdpLoadImageOptions.borderColor;
            if (i5 != 0) {
                float f6 = bdpLoadImageOptions.borderWidth;
                if (f6 != 0.0f) {
                    if (c1892720zFD.LJIILJJIL == null) {
                        c1892720zFD.LJIILJJIL = new RoundingParams();
                    }
                    c1892720zFD.LJIILJJIL.setBorder(i5, f6);
                }
            }
            if (bdpLoadImageOptions.skipMemoryCache) {
                c1892720zFD.LJFF = ImageRequest.RequestLevel.DISK_CACHE;
            }
            if (bdpLoadImageOptions.skipDiskCache) {
                c1892720zFD.LJFF = ImageRequest.RequestLevel.FULL_FETCH;
            }
            C1892730zFE c1892730zFE = new C1892730zFE(bdpLoadImageOptions.bitmapLoadCallBack, c1892720zFD);
            c1892720zFD.LJIILL = true;
            if (imageView != null && c1892720zFD.LJ != null) {
                if (c1892720zFD.LIZJ == null) {
                    Object tag = imageView.getTag();
                    if (!(tag instanceof TagCompat.TagMap) || (obj = ((HashMap) tag).get("DraweeHolder")) == null) {
                        obj = null;
                    }
                    if (obj instanceof DraweeHolder) {
                        c1892720zFD.LIZJ = (DraweeHolder) obj;
                    }
                }
                DraweeHolder<DraweeHierarchy> draweeHolder = c1892720zFD.LIZJ;
                if (draweeHolder == null) {
                    c1892720zFD.LIZJ = DraweeHolder.create(null, imageView.getContext());
                    if (c1892720zFD.LIZIZ == null) {
                        c1892720zFD.LIZIZ = new ViewOnAttachStateChangeListenerC1892740zFF(c1892720zFD);
                    }
                    GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(imageView.getResources());
                    genericDraweeHierarchyBuilder.setPlaceholderImage(c1892720zFD.LJII);
                    genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(c1892720zFD.LJIIIZ);
                    genericDraweeHierarchyBuilder.setFailureImage(c1892720zFD.LJIIIIZZ);
                    genericDraweeHierarchyBuilder.setFailureImageScaleType(c1892720zFD.LJIIJJI);
                    genericDraweeHierarchyBuilder.setProgressBarImage((Drawable) null);
                    genericDraweeHierarchyBuilder.setProgressBarImageScaleType(c1892720zFD.LJIIL);
                    genericDraweeHierarchyBuilder.setRetryImage((Drawable) null);
                    genericDraweeHierarchyBuilder.setRetryImageScaleType(c1892720zFD.LJIIJ);
                    genericDraweeHierarchyBuilder.setFadeDuration(c1892720zFD.LJI);
                    genericDraweeHierarchyBuilder.setActualImageFocusPoint(null);
                    genericDraweeHierarchyBuilder.setActualImageColorFilter(null);
                    genericDraweeHierarchyBuilder.setActualImageScaleType(c1892720zFD.LJIILIIL);
                    genericDraweeHierarchyBuilder.setBackground(null);
                    genericDraweeHierarchyBuilder.setOverlays(null);
                    genericDraweeHierarchyBuilder.setPressedStateOverlay(null);
                    genericDraweeHierarchyBuilder.setRoundingParams(c1892720zFD.LJIILJJIL);
                    c1892720zFD.LIZJ.setHierarchy(genericDraweeHierarchyBuilder.build());
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setForceStaticImage(true);
                    ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(c1892720zFD.LJ);
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
                    imageRequestBuilderNewBuilderWithSource.setAutoRotateEnabled(false);
                    imageRequestBuilderNewBuilderWithSource.setLocalThumbnailPreviewsEnabled(c1892720zFD.LJIILL);
                    imageRequestBuilderNewBuilderWithSource.setPostprocessor(c1892720zFD.LIZLLL);
                    imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(false);
                    imageRequestBuilderNewBuilderWithSource.setResizeOptions(null);
                    ImageRequest.RequestLevel requestLevel = c1892720zFD.LJFF;
                    if (requestLevel != null) {
                        imageRequestBuilderNewBuilderWithSource.setLowestPermittedRequestLevel(requestLevel);
                    }
                    ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c1892730zFE);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(c1892720zFD.LIZJ.getController());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setRetainImageOnFailure(false);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setTapToRetryEnabled(false);
                    c1892720zFD.LIZJ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    if (imageView instanceof InterfaceC1892760zFH) {
                        ((InterfaceC1892760zFH) imageView).LIZ();
                    }
                    if (imageView.isAttachedToWindow()) {
                        c1892750zFG = new C1892750zFG(c1892720zFD.LIZJ.getTopLevelDrawable());
                        c1892730zFE.LIZLLL = c1892750zFG;
                        c1892720zFD.LIZIZ.onViewAttachedToWindow(imageView);
                    }
                    imageView.addOnAttachStateChangeListener(c1892720zFD.LIZIZ);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, c1892720zFD.LIZIZ);
                    TagCompat.LIZ(imageView, c1892720zFD.LIZJ);
                    if (c1892750zFG == null) {
                    }
                    imageView.setImageDrawable(c1892750zFG);
                } else {
                    draweeHolder.onDetach();
                    GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder2 = new GenericDraweeHierarchyBuilder(imageView.getResources());
                    genericDraweeHierarchyBuilder2.setPlaceholderImage(c1892720zFD.LJII);
                    genericDraweeHierarchyBuilder2.setPlaceholderImageScaleType(c1892720zFD.LJIIIZ);
                    genericDraweeHierarchyBuilder2.setFailureImage(c1892720zFD.LJIIIIZZ);
                    genericDraweeHierarchyBuilder2.setFailureImageScaleType(c1892720zFD.LJIIJJI);
                    genericDraweeHierarchyBuilder2.setProgressBarImage((Drawable) null);
                    genericDraweeHierarchyBuilder2.setProgressBarImageScaleType(c1892720zFD.LJIIL);
                    genericDraweeHierarchyBuilder2.setRetryImage((Drawable) null);
                    genericDraweeHierarchyBuilder2.setRetryImageScaleType(c1892720zFD.LJIIJ);
                    genericDraweeHierarchyBuilder2.setFadeDuration(c1892720zFD.LJI);
                    genericDraweeHierarchyBuilder2.setActualImageFocusPoint(null);
                    genericDraweeHierarchyBuilder2.setActualImageColorFilter(null);
                    genericDraweeHierarchyBuilder2.setActualImageScaleType(c1892720zFD.LJIILIIL);
                    genericDraweeHierarchyBuilder2.setBackground(null);
                    genericDraweeHierarchyBuilder2.setOverlays(null);
                    genericDraweeHierarchyBuilder2.setPressedStateOverlay(null);
                    genericDraweeHierarchyBuilder2.setRoundingParams(c1892720zFD.LJIILJJIL);
                    c1892720zFD.LIZJ.setHierarchy(genericDraweeHierarchyBuilder2.build());
                    ImageRequestBuilder imageRequestBuilder = c1892720zFD.LJIILLIIL;
                    imageRequestBuilder.setAutoRotateEnabled(false);
                    imageRequestBuilder.setLocalThumbnailPreviewsEnabled(c1892720zFD.LJIILL);
                    imageRequestBuilder.setPostprocessor(c1892720zFD.LIZLLL);
                    imageRequestBuilder.setProgressiveRenderingEnabled(false);
                    imageRequestBuilder.setResizeOptions(null);
                    ImageRequest imageRequestBuild2 = c1892720zFD.LJIILLIIL.build();
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(false);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(null);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setImageRequest(imageRequestBuild2);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(c1892720zFD.LIZJ.getController());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setRetainImageOnFailure(false);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setTapToRetryEnabled(false);
                    c1892720zFD.LIZJ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
                }
                c1892750zFG = new C1892750zFG(c1892720zFD.LIZJ.getTopLevelDrawable());
                c1892730zFE.LIZLLL = c1892750zFG;
                imageView.setImageDrawable(c1892750zFG);
            }
            c1892720zFD.LIZJ.onAttach();
            c1892720zFD.LIZJ.onVisibilityChange(true);
        }
    }

    public static void LJFF(Bitmap bitmap, Bitmap bitmap2, int i) {
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f = i;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
    }

    public static void LIZ(Bitmap bitmap, Bitmap bitmap2, BdpLoadImageOptions bdpLoadImageOptions) {
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-12434878);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (bdpLoadImageOptions.bitmapAngle != 0.0f) {
            RectF rectF = new RectF(rect);
            float f = bdpLoadImageOptions.bitmapAngle;
            canvas.drawRoundRect(rectF, f, f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        canvas.drawBitmap(bitmap, rect, rect, paint);
    }

    public static void LIZLLL(Bitmap bitmap, Bitmap bitmap2, int i, int i2, BdpLoadImageOptions bdpLoadImageOptions) {
        Matrix matrix = new Matrix();
        Canvas canvas = new Canvas(bitmap2);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        matrix.postScale(i2 / bitmap.getWidth(), i / bitmap.getHeight());
        if (bdpLoadImageOptions.bitmapAngle != 0.0f) {
            RectF rectF = new RectF(new Rect(0, 0, i2, i));
            float f = bdpLoadImageOptions.bitmapAngle;
            canvas.drawRoundRect(rectF, f, f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        }
        canvas.drawBitmap(bitmap, matrix, paint);
    }
}
