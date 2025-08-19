package com.bytedance.android.ec.core.utils;

import X.C1886280z4p;
import X.C1886380z4z;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.imagex.ImageSettings;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import java.io.File;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Deprecated(message = "USE ImageHelper OR RemoteImage, @kepan.me")
/* loaded from: classes32.dex */
public class ECFrescoHelper {

    public interface Callback {
        void onFailure(Exception exc);

        void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource);
    }

    /* loaded from: classes45.dex */
    public interface ConsumerC<T> {
        void accept(T t2);
    }

    /* loaded from: classes7.dex */
    public static abstract class ECControllerListener implements ControllerListener<ImageInfo> {
        @Override // com.facebook.drawee.controller.ControllerListener
        public void onFailure(String str, Throwable th) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.facebook.drawee.controller.ControllerListener
        public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public void onIntermediateImageFailed(String str, Throwable th) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public void onIntermediateImageSet(String str, ImageInfo imageInfo) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public void onRelease(String str) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public void onSubmit(String str, Object obj) {
        }
    }

    public static boolean LJFF() {
        ImageSettings.INSTANCE.getClass();
        return ((Boolean) ImageSettings.LIZ.getValue()).booleanValue();
    }

    public static Object LJ(GenericDraweeView genericDraweeView) {
        if (genericDraweeView == null) {
            return ImageCallerContextRegistry.LIZ(null);
        }
        Object objLJIIIIZZ = ImageExtensionsKt.LJIIIIZZ(genericDraweeView);
        if (objLJIIIIZZ == null) {
            ImageCallerContextRegistry imageCallerContextRegistry = ImageCallerContextRegistry.INSTANCE;
            objLJIIIIZZ = ImageCallerContextRegistry.LIZ(genericDraweeView.getContext());
        }
        if (objLJIIIIZZ instanceof C1886380z4z) {
            C1886280z4p c1886280z4p = new C1886280z4p((C1886380z4z) objLJIIIIZZ);
            c1886280z4p.LJIL();
            c1886280z4p.LJIJJLI(genericDraweeView.getContext());
            c1886280z4p.LJJI(genericDraweeView);
            return c1886280z4p;
        }
        return objLJIIIIZZ;
    }

    public static String getImageFilePath(String str) {
        File file;
        if (str == null || str.isEmpty()) {
            return "";
        }
        Uri uri = Uri.parse(str);
        if (!isDownloaded(uri)) {
            return "";
        }
        BinaryResource resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
        if (resource == null || (file = ((FileBinaryResource) resource).getFile()) == null) {
            return "";
        }
        return file.getAbsolutePath();
    }

    public static boolean isDownloaded(Uri uri) {
        if (uri == null) {
            return false;
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(Fresco.getImagePipeline().getCacheKeyFactory().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
    }

    /* loaded from: classes7.dex */
    public static class SimpleAnimateImageController implements ControllerListener<ImageInfo> {
        @Override // com.facebook.drawee.controller.ControllerListener
        public final void onFailure(String str, Throwable th) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public final void onIntermediateImageFailed(String str, Throwable th) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public final void onRelease(String str) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public final void onSubmit(String str, Object obj) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
        }

        @Override // com.facebook.drawee.controller.ControllerListener
        public void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    public static void bindImage(GenericDraweeView genericDraweeView, String str) {
        bindImage(genericDraweeView, str, -1, -1);
    }

    public static void requestImage(ECUrlModel eCUrlModel, final Callback callback) {
        final ImageRequest[] imageRequestArrLIZJ = LIZJ(eCUrlModel, null, null);
        final ImagePipeline imagePipeline = Fresco.getImagePipeline();
        LIZLLL(imagePipeline, imageRequestArrLIZJ, 0, new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0z4l
            public int LIZ = 1;

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                callback.onSuccess(dataSource);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause = dataSource.getFailureCause();
                ImagePipeline imagePipeline2 = imagePipeline;
                ImageRequest[] imageRequestArr = imageRequestArrLIZJ;
                int i = this.LIZ;
                this.LIZ = i + 1;
                if (!ECFrescoHelper.LIZLLL(imagePipeline2, imageRequestArr, i, this)) {
                    callback.onFailure(new RuntimeException(failureCause));
                }
            }
        });
    }

    public static void bindImage(GenericDraweeView genericDraweeView, ECUrlModel eCUrlModel) {
        bindImage(genericDraweeView, eCUrlModel, -1, -1, (Postprocessor) null, (ControllerListener<? super ImageInfo>) null);
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, String str) {
        if (str != null && !str.isEmpty()) {
            try {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(new IterativeBoxBlurPostProcessor(2, 80));
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                simpleDraweeView.setController(pipelineDraweeControllerBuilder.build());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecf11", "bibluim", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void bindImage(GenericDraweeView genericDraweeView, ECUrlModel eCUrlModel, ControllerListener<? super ImageInfo> controllerListener) {
        bindImage(genericDraweeView, eCUrlModel, -1, -1, (Postprocessor) null, controllerListener);
    }

    public static ImageRequest[] LIZJ(ECUrlModel eCUrlModel, ResizeOptions resizeOptions, Postprocessor postprocessor) {
        if (eCUrlModel != null && eCUrlModel.getUrlList() != null && eCUrlModel.getUrlList().size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : eCUrlModel.getUrlList()) {
                if (!StringUtils.isEmpty(str)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    if (postprocessor != null) {
                        imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
                    }
                    if (resizeOptions != null) {
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                    }
                    arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                }
            }
            if (arrayList.size() == 0) {
                return new ImageRequest[0];
            }
            return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
        }
        return new ImageRequest[0];
    }

    public static void bindImage(GenericDraweeView genericDraweeView, String str, ControllerListener<? super ImageInfo> controllerListener) {
        if (genericDraweeView != null && !TextUtils.isEmpty(str)) {
            if (LJFF()) {
                ImageExtensionsKt.LJIIZILJ(genericDraweeView, str, null, null, null, null, null, null, controllerListener, true, null, null, null);
                return;
            }
            Object objLJ = LJ(genericDraweeView);
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(controllerListener);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(objLJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            if (objLJ instanceof C1886280z4p) {
                ((C1886280z4p) objLJ).LJIIIIZZ();
            }
            genericDraweeView.setController(abstractDraweeControllerBuild);
        }
    }

    public static void bindImage(GenericDraweeView genericDraweeView, String str, int i, int i2) {
        LIZIZ(genericDraweeView, str, i, i2, null);
    }

    public static boolean LIZLLL(ImagePipeline imagePipeline, ImageRequest[] imageRequestArr, int i, DataSubscriber<CloseableReference<CloseableImage>> dataSubscriber) {
        if (i >= imageRequestArr.length) {
            return false;
        }
        imagePipeline.fetchDecodedImage(imageRequestArr[i], null).subscribe(dataSubscriber, UiThreadImmediateExecutorService.getInstance());
        return true;
    }

    public static void bindImageResize(GenericDraweeView genericDraweeView, String str, int i, int i2) {
        int i3;
        int i4 = -2;
        if (i <= 0) {
            if (i2 <= 0) {
                i3 = 33;
                i = -2;
            } else {
                i3 = 1;
                i = -2;
                i4 = i2;
            }
        } else if (i2 <= 0) {
            i3 = 2;
        } else {
            i4 = i2;
            i3 = 0;
        }
        if (genericDraweeView.getLayoutParams() != null) {
            genericDraweeView.getLayoutParams().width = i;
            genericDraweeView.getLayoutParams().height = i4;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, new ViewGroup.LayoutParams(i, i4));
        }
        if (i3 != 0 && (genericDraweeView instanceof ECDraweeView)) {
            ((ECDraweeView) genericDraweeView).setAdjustMode(i3);
        }
        bindImage(genericDraweeView, str, -1, -1);
    }

    public static void loadBitmapSynchronized(ECUrlModel eCUrlModel, int i, int i2, final ConsumerC<Bitmap> consumerC) {
        ResizeOptions resizeOptions;
        LJFF();
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        ImageRequest[] imageRequestArrLIZJ = LIZJ(eCUrlModel, resizeOptions, null);
        if (imageRequestArrLIZJ.length != 0) {
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestArrLIZJ[0], null);
            dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0s2m
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    if (dataSource != null) {
                        dataSource.close();
                    }
                    consumerC.accept(null);
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                        consumerC.accept(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap));
                        dataSourceFetchDecodedImage.close();
                        return;
                    }
                    consumerC.accept(null);
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public static void bindImage(GenericDraweeView genericDraweeView, ECUrlModel eCUrlModel, int i, int i2) {
        bindImage(genericDraweeView, eCUrlModel, i, i2, (Postprocessor) null, (ControllerListener<? super ImageInfo>) null);
    }

    public static void LIZIZ(GenericDraweeView genericDraweeView, String str, int i, int i2, ECFrescoBindConfig eCFrescoBindConfig) {
        ResizeOptions resizeOptions;
        Function1<? super DraweeController, Unit> function1;
        Function1<? super DraweeController, Unit> function12;
        if (genericDraweeView != null && !TextUtils.isEmpty(str)) {
            ControllerListener<? super ImageInfo> controllerListener = null;
            if (LJFF()) {
                if (eCFrescoBindConfig != null) {
                    controllerListener = eCFrescoBindConfig.LIZ;
                    function12 = eCFrescoBindConfig.LIZIZ;
                } else {
                    function12 = null;
                }
                ImageExtensionsKt.LJIIZILJ(genericDraweeView, str, null, null, Integer.valueOf(i), Integer.valueOf(i2), null, null, controllerListener, true, null, function12, null);
                return;
            }
            Object objLJ = LJ(genericDraweeView);
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(objLJ);
            if (eCFrescoBindConfig != null) {
                controllerListener = eCFrescoBindConfig.LIZ;
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(controllerListener);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            if (eCFrescoBindConfig != null && (function1 = eCFrescoBindConfig.LIZIZ) != null) {
                function1.invoke(abstractDraweeControllerBuild);
            }
            if (objLJ instanceof C1886280z4p) {
                C1886280z4p c1886280z4p = (C1886280z4p) objLJ;
                c1886280z4p.LJJ(resizeOptions);
                c1886280z4p.LJIIIIZZ();
            }
            genericDraweeView.setController(abstractDraweeControllerBuild);
        }
    }

    public static void bindImage(GenericDraweeView genericDraweeView, ECUrlModel eCUrlModel, int i, int i2, Postprocessor postprocessor, ControllerListener<? super ImageInfo> controllerListener) {
        ResizeOptions resizeOptions;
        if (genericDraweeView != null && eCUrlModel != null && eCUrlModel.getUrlList() != null && eCUrlModel.getUrlList().size() != 0) {
            if (LJFF()) {
                ImageExtensionsKt.LJIILLIIL(genericDraweeView, eCUrlModel, null, null, Integer.valueOf(i), Integer.valueOf(i2), null, postprocessor, controllerListener, true, null, null, null, null);
                return;
            }
            Object objLJ = LJ(genericDraweeView);
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            ImageRequest[] imageRequestArrLIZJ = LIZJ(eCUrlModel, resizeOptions, postprocessor);
            if (imageRequestArrLIZJ != null && imageRequestArrLIZJ.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZJ);
                if (controllerListener != null) {
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(controllerListener);
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(objLJ);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                if (objLJ instanceof C1886280z4p) {
                    C1886280z4p c1886280z4p = (C1886280z4p) objLJ;
                    c1886280z4p.LJJ(resizeOptions);
                    c1886280z4p.LJIIIIZZ();
                }
                genericDraweeView.setController(abstractDraweeControllerBuild);
            }
        }
    }

    public static void bindImage(GenericDraweeView genericDraweeView, String str, int i, int i2, Bitmap.Config config, ControllerListener<? super ImageInfo> controllerListener) {
        ResizeOptions resizeOptions;
        if (genericDraweeView != null && !TextUtils.isEmpty(str)) {
            if (LJFF()) {
                ImageExtensionsKt.LJIIZILJ(genericDraweeView, str, null, null, Integer.valueOf(i), Integer.valueOf(i2), config, null, controllerListener, true, null, null, null);
                return;
            }
            Object objLJ = LJ(genericDraweeView);
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            if (config != null) {
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setBitmapConfig(config);
                imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(controllerListener);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(objLJ);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            if (objLJ instanceof C1886280z4p) {
                C1886280z4p c1886280z4p = (C1886280z4p) objLJ;
                c1886280z4p.LJJ(resizeOptions);
                c1886280z4p.LJIIIIZZ();
            }
            genericDraweeView.setController(abstractDraweeControllerBuild);
        }
    }
}
