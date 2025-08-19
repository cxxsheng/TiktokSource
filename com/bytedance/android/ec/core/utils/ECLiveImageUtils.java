package com.bytedance.android.ec.core.utils;

import X.C0OVX;
import X.C1886280z4p;
import X.C1886380z4z;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.widget.ECPromotionImageView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotionBottomBanner;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public class ECLiveImageUtils {

    public static class ECNetImageInfo implements Serializable {
        public boolean autoPlayAnimations;
        public boolean autoScaleOneSide;
        public boolean disableFade;
        public boolean disablePlaceholder;
        public int placeholderImage;
        public int roundDp;
        public String url;
        public int width = -3;
        public int height = -3;
    }

    public static Object getCallerContextOf(GenericDraweeView genericDraweeView) {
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

    public static ImageRequest[] createImageRequests(List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build());
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
    }

    public static void loadIronBorderImage(ECPromotionImageView eCPromotionImageView, String str) {
        eCPromotionImageView.loadBorderImage(str);
    }

    public static ControllerListener<? super ImageInfo> createFrescoPlayOnceControllerListener(Function0<Unit> function0, Function0<Unit> function02) {
        return new C0OVX(function0, function02);
    }

    public static void loadPromotionSmallImage(SimpleDraweeView simpleDraweeView, String str) {
        loadPromotionSmallImage(simpleDraweeView, str, 2);
    }

    public static void bindImageToTargetSize(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel) {
        bindImageToTargetSize(simpleDraweeView, eCUrlModel, false);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void loadSimpleImage(SimpleDraweeView simpleDraweeView, String str) {
        if (simpleDraweeView != null && str != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(getCallerContextOf(simpleDraweeView));
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(str));
            simpleDraweeView.setController(pipelineDraweeControllerBuilder.build());
        }
    }

    public static void updateViewSize(SimpleDraweeView simpleDraweeView, ImageInfo imageInfo) {
        if (imageInfo != null) {
            simpleDraweeView.getLayoutParams().width = imageInfo.getWidth();
            simpleDraweeView.getLayoutParams().height = -2;
            simpleDraweeView.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
        }
    }

    public static void bindImageToTargetSize(SimpleDraweeView simpleDraweeView, ECUrlModel eCUrlModel, boolean z) {
        bindImageToTargetSize(simpleDraweeView, eCUrlModel, z, null);
    }

    public static /* synthetic */ Unit lambda$bindImageToTargetSize$0(SimpleDraweeView simpleDraweeView, ECNetImageInfo eCNetImageInfo, ImageInfo imageInfo) {
        updateViewSize(simpleDraweeView, imageInfo, eCNetImageInfo);
        return null;
    }

    public static void loadImage(SimpleDraweeView simpleDraweeView, String str, int i) {
        loadPromotionSmallImage(simpleDraweeView, str, 0, i, null);
    }

    public static ImageRequest createImageRequests(String str, ResizeOptions resizeOptions, Postprocessor postprocessor) {
        return createImageRequests(str, resizeOptions, Priority.MEDIUM, postprocessor, Bitmap.Config.RGB_565);
    }

    public static void loadPromotionSmallImage(SimpleDraweeView simpleDraweeView, String str, int i) {
        loadPromotionSmallImage(simpleDraweeView, str, i, 0, null);
    }

    public static void updateViewSize(SimpleDraweeView simpleDraweeView, ImageInfo imageInfo, ECNetImageInfo eCNetImageInfo) {
        if (imageInfo != null) {
            int width = eCNetImageInfo.width;
            if (width == -3) {
                width = imageInfo.getWidth();
            }
            int height = eCNetImageInfo.height;
            if (height == -3) {
                height = imageInfo.getHeight();
            }
            if (eCNetImageInfo.autoScaleOneSide) {
                ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                int i = eCNetImageInfo.width;
                int i2 = -2;
                if (i == -3) {
                    i = -2;
                }
                layoutParams.width = i;
                ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
                int i3 = eCNetImageInfo.height;
                if (i3 != -3) {
                    i2 = i3;
                }
                layoutParams2.height = i2;
            } else {
                simpleDraweeView.getLayoutParams().width = width;
                simpleDraweeView.getLayoutParams().height = height;
            }
            simpleDraweeView.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
        }
    }

    public static void bindImageToTargetSize(final SimpleDraweeView simpleDraweeView, final ECNetImageInfo eCNetImageInfo, EComTargetImageLoadListener eComTargetImageLoadListener) {
        if (simpleDraweeView != null && eCNetImageInfo != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            if (eComTargetImageLoadListener == null) {
                eComTargetImageLoadListener = new EComTargetImageLoadListener() { // from class: X.0OQr
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.bytedance.android.ec.core.utils.EComTargetImageLoadListener, com.bytedance.android.ec.core.utils.EComImageLoadListener
                    public final void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                        super.onIntermediateImageSet(str, imageInfo);
                    }

                    @Override // com.bytedance.android.ec.core.utils.EComTargetImageLoadListener, com.bytedance.android.ec.core.utils.EComImageLoadListener, com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                        super.onIntermediateImageSet(str, imageInfo);
                    }
                };
            }
            Context context = simpleDraweeView.getContext();
            if (eCNetImageInfo.width > 0 && eCNetImageInfo.height > 0) {
                simpleDraweeView.getLayoutParams().width = dip2px(context, eCNetImageInfo.width);
                simpleDraweeView.getLayoutParams().height = dip2px(context, eCNetImageInfo.height);
            }
            eComTargetImageLoadListener.setUpdateImageSize(new Function1() { // from class: X.0OQp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ECLiveImageUtils.lambda$bindImageToTargetSize$0(simpleDraweeView, eCNetImageInfo, (ImageInfo) obj);
                }
            });
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(eComTargetImageLoadListener);
            String str = eCNetImageInfo.url;
            if (str != null) {
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(eCNetImageInfo.autoPlayAnimations);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(getCallerContextOf(simpleDraweeView));
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
            if (context != null && hierarchy != null) {
                if (eCNetImageInfo.disableFade) {
                    hierarchy.setFadeDuration(0);
                }
                if (!eCNetImageInfo.disablePlaceholder) {
                    int i = eCNetImageInfo.placeholderImage;
                    if (i != 0) {
                        hierarchy.setPlaceholderImage(i);
                    } else {
                        hierarchy.setPlaceholderImage(R.drawable.__res_0x7f081a4a);
                    }
                }
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(dip2px(context, eCNetImageInfo.roundDp));
                hierarchy.setRoundingParams(roundingParams);
            }
        }
    }

    public static void loadBroadcastImageWithStatus(ECPromotionImageView eCPromotionImageView, String str, int i, boolean z) {
        loadImageWithStatus(eCPromotionImageView, str, i, null, true, z, false, null, 0);
    }

    public static void loadToolbarImageWithDraweeXigua(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        bindImageSupportEmptyUrl(simpleDraweeView, str, i, i2);
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f0819e9);
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            simpleDraweeView.setHierarchy(hierarchy);
        }
    }

    public static void loadBitmapSynchronized(String str, int i, int i2, final ConsumerC<Bitmap> consumerC) {
        ResizeOptions resizeOptions;
        ImagePipeline imagePipeline = ImagePipelineFactory.getInstance().getImagePipeline();
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        } else {
            resizeOptions = null;
        }
        final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(createImageRequests(str, resizeOptions, null), null);
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0XAb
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

    public static void bindImageSupportEmptyUrl(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        ResizeOptions resizeOptions;
        if (simpleDraweeView != null && !TextUtils.isEmpty(str)) {
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            if (str == null) {
                str = "";
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(getCallerContextOf(simpleDraweeView));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void bindImageToTargetSize(final SimpleDraweeView simpleDraweeView, final ECUrlModel eCUrlModel, final boolean z, Function1<DraweeController, Unit> function1) {
        ResizeOptions resizeOptions;
        if (simpleDraweeView != null && eCUrlModel != null && eCUrlModel.getUrlList() != null && !eCUrlModel.getUrlList().isEmpty()) {
            final int iDip2px = dip2px(simpleDraweeView.getContext(), eCUrlModel.getWidth());
            final int iDip2px2 = dip2px(simpleDraweeView.getContext(), eCUrlModel.getHeight());
            if (iDip2px > 0 && iDip2px2 > 0) {
                resizeOptions = new ResizeOptions(iDip2px, iDip2px2);
            } else {
                resizeOptions = null;
            }
            String str = eCUrlModel.getUrlList().get(0);
            if (str == null) {
                str = "";
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0OQn
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageSet(String str2, Object obj) {
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (z && iDip2px > 0 && iDip2px2 > 0) {
                        ECLiveImageUtils.ECNetImageInfo eCNetImageInfo = new ECLiveImageUtils.ECNetImageInfo();
                        eCNetImageInfo.width = iDip2px;
                        eCNetImageInfo.height = iDip2px2;
                        ECLiveImageUtils.updateViewSize(simpleDraweeView, imageInfo, eCNetImageInfo);
                    } else {
                        ECLiveImageUtils.updateViewSize(simpleDraweeView, imageInfo);
                    }
                    simpleDraweeView.setTag(R.id.f0i, eCUrlModel.getUri());
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (z && iDip2px > 0 && iDip2px2 > 0) {
                        ECLiveImageUtils.ECNetImageInfo eCNetImageInfo = new ECLiveImageUtils.ECNetImageInfo();
                        eCNetImageInfo.width = iDip2px;
                        eCNetImageInfo.height = iDip2px2;
                        ECLiveImageUtils.updateViewSize(simpleDraweeView, imageInfo, eCNetImageInfo);
                    } else {
                        ECLiveImageUtils.updateViewSize(simpleDraweeView, imageInfo);
                    }
                    simpleDraweeView.setTag(R.id.f0i, eCUrlModel.getUri());
                }
            });
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(getCallerContextOf(simpleDraweeView));
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            if (function1 != null) {
                function1.invoke(abstractDraweeControllerBuild);
            }
            simpleDraweeView.setController(abstractDraweeControllerBuild);
        }
    }

    public static ImageRequest createImageRequests(String str, ResizeOptions resizeOptions, Priority priority, Postprocessor postprocessor, Bitmap.Config config) {
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(config);
        imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
        if (postprocessor != null) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
        }
        if (resizeOptions != null) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        }
        return imageRequestBuilderNewBuilderWithSource.build();
    }

    public static void loadPromotionSmallImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, EComImageLoadListener eComImageLoadListener) {
        if (simpleDraweeView != null && str != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            if (eComImageLoadListener != null) {
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(eComImageLoadListener);
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(getCallerContextOf(simpleDraweeView));
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            Context context = simpleDraweeView.getContext();
            GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
            if (context != null && hierarchy != null) {
                if (i2 != 0) {
                    hierarchy.setPlaceholderImage(i2);
                } else {
                    hierarchy.setPlaceholderImage(R.drawable.__res_0x7f081a4a);
                }
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(dip2px(context, i));
                hierarchy.setRoundingParams(roundingParams);
            }
        }
    }

    public static void loadIronImageWithStatus(ECPromotionImageView eCPromotionImageView, ECUIPromotion eCUIPromotion, int i, boolean z, boolean z2, int i2) {
        loadImageWithStatus(eCPromotionImageView, eCUIPromotion.getImageUrl(), i, eCUIPromotion.soldHint, false, z, z2, eCUIPromotion.bottomBanner, i2);
    }

    public static void loadPromotionSmallImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, int i3, int i4) {
        loadPromotionSmallImage(simpleDraweeView, str, i, i2, i3, i4, null);
    }

    public static void loadPromotionSmallImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, int i3, int i4, EComImageLoadListener eComImageLoadListener) {
        loadPromotionSmallImage(simpleDraweeView, str, i, i2, i3, i4, 0, eComImageLoadListener);
    }

    public static void loadPromotionSmallImage(SimpleDraweeView simpleDraweeView, String str, int i, int i2, int i3, int i4, int i5, EComImageLoadListener eComImageLoadListener) {
        if (simpleDraweeView == null) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (eComImageLoadListener != null) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(eComImageLoadListener);
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext(getCallerContextOf(simpleDraweeView));
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        Context context = simpleDraweeView.getContext();
        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
        if (context != null && hierarchy != null) {
            if (i5 != 0) {
                hierarchy.setPlaceholderImage(i5);
            } else {
                hierarchy.setPlaceholderImage(R.drawable.__res_0x7f081a4a);
            }
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setCornersRadii(dip2px(context, i), dip2px(context, i2), dip2px(context, i3), dip2px(context, i4));
            hierarchy.setRoundingParams(roundingParams);
        }
    }

    public static void loadImageWithStatus(ECPromotionImageView eCPromotionImageView, String str, int i, String str2, boolean z, boolean z2, boolean z3, ECPromotionBottomBanner eCPromotionBottomBanner, int i2) {
        if (i == 1) {
            eCPromotionImageView.loadImage(str);
        } else if (z) {
            if (i == 3) {
                eCPromotionImageView.loadImageWithSoldOut(str);
            } else if (i == 4) {
                eCPromotionImageView.loadImageWithBlock(str);
            } else if (i == 5) {
                eCPromotionImageView.loadImageWithUnderStock(str);
            } else if (i == 7000) {
                eCPromotionImageView.loadImageWithPreheat(str);
            } else if (i != 8000 && i != 9000) {
                eCPromotionImageView.loadImageWithNoStock(str);
            } else {
                eCPromotionImageView.loadImage(str);
            }
        } else if (!TextUtils.isEmpty(str2)) {
            eCPromotionImageView.loadImageWithHint(str, str2);
        } else if (i != 4 && i != 3) {
            if (i == 5) {
                eCPromotionImageView.loadImageWithUnderStock(str);
            } else if (i == 2) {
                eCPromotionImageView.loadImageWithSellOut(str);
            } else if (i != 7000 && i != 8000 && i != 9000) {
                eCPromotionImageView.loadImageWithSellOut(str);
            } else {
                eCPromotionImageView.loadImage(str);
            }
        } else {
            eCPromotionImageView.loadImageWithSoldOut(str);
        }
        if (z2) {
            if (z) {
                z3 = false;
            }
            eCPromotionImageView.setStatusOnExplaining(z3, i2);
        }
        eCPromotionImageView.setBottomBannerInfo(z2, eCPromotionBottomBanner);
    }
}
