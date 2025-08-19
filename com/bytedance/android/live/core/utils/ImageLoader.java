package com.bytedance.android.live.core.utils;

import X.C1615660s2L;
import X.C1621630sBy;
import X.C1885700z3t;
import X.C21248617yr;
import X.C286290B3w;
import X.InterfaceC1611690rvw;
import Y.ARunnableS164S0200000_32;
import Y.ARunnableS368S0100000_32;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;

/* loaded from: classes27.dex */
public class ImageLoader {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImageLoader_<clinit>_HANDLER_MAIN");
        LIZ = transmitHandler;
    }

    public static C286290B3w load(String str) {
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUri(str);
        return new C286290B3w(iImageModel);
    }

    public static void LJFF(HSImageView hSImageView, IImageModel iImageModel) {
        LJIILJJIL(hSImageView, iImageModel, null, -1, -1, null, null, false);
    }

    public static void LJIIJJI(SimpleDraweeView simpleDraweeView, IImageModel iImageModel) {
        LJIILJJIL(simpleDraweeView, iImageModel, null, -1, -1, null, null, false);
    }

    public static void LIZIZ(HSImageView hSImageView, int i) {
        if (hSImageView == null) {
            return;
        }
        hSImageView.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(i).build().getSourceUri());
    }

    public static void LJIIJ(HSImageView hSImageView, String str) {
        if (hSImageView != null && !TextUtils.isEmpty(str)) {
            hSImageView.setImageURI(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build().getSourceUri());
        }
    }

    public static void LJIILL(SimpleDraweeView simpleDraweeView, String str) {
        if (simpleDraweeView != null && !TextUtils.isEmpty(str)) {
            simpleDraweeView.setImageURI(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build().getSourceUri());
        }
    }

    public static void preload(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(str), context);
        }
    }

    public static void LIZJ(HSImageView hSImageView, IImageModel iImageModel) {
        ImageRequest[] imageRequestArrLJIIZILJ;
        if (iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0 && (imageRequestArrLJIIZILJ = LJIIZILJ(iImageModel, null, null, false)) != null && imageRequestArrLJIIZILJ.length != 0) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIIZILJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void LJIJ(String str, BaseBitmapDataSubscriber baseBitmapDataSubscriber) {
        Uri uri;
        if (str != null && (uri = Uri.parse(str)) != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
            Fresco.getImagePipeline().fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(baseBitmapDataSubscriber, CallerThreadExecutor.getInstance());
        }
    }

    public static void LJIJJ(ImageRequest[] imageRequestArr, final InterfaceC1611690rvw interfaceC1611690rvw) {
        if (imageRequestArr != null && imageRequestArr.length != 0) {
            final DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = ImagePipelineFactory.getInstance().getImagePipeline().fetchDecodedImage(imageRequestArr[0], null);
            dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0rvv
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    if (dataSource != null) {
                        dataSource.close();
                    }
                    InterfaceC1611690rvw interfaceC1611690rvw2 = interfaceC1611690rvw;
                    if (interfaceC1611690rvw2 != null) {
                        ImageLoader.LIZ.post(new ARunnableS368S0100000_32(interfaceC1611690rvw2, 0));
                    }
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                        ImageLoader.LIZ.post(new ARunnableS164S0200000_32(interfaceC1611690rvw, bitmap.copy(Bitmap.Config.ARGB_8888, true), 0));
                    } else {
                        InterfaceC1611690rvw interfaceC1611690rvw2 = interfaceC1611690rvw;
                        if (interfaceC1611690rvw2 != null) {
                            ImageLoader.LIZ.post(new ARunnableS368S0100000_32(interfaceC1611690rvw2, 1));
                        }
                    }
                    dataSourceFetchDecodedImage.close();
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public static void LJIJJLI(HSImageView hSImageView, String str) {
        if (hSImageView != null && !TextUtils.isEmpty(str)) {
            if (!str.startsWith("file://")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            hSImageView.setImageURI(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build().getSourceUri());
        }
    }

    public static void LJIL(Context context, IImageModel iImageModel) {
        if (context != null && iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri(iImageModel.getUrls().get(0)), context);
        }
    }

    public static void LJIIIIZZ(HSImageView hSImageView, IImageModel iImageModel, ImageLoadListener imageLoadListener) {
        LJIILJJIL(hSImageView, iImageModel, null, -1, -1, null, imageLoadListener, false);
    }

    public static void LJIIIZ(HSImageView hSImageView, IImageModel iImageModel, Postprocessor postprocessor) {
        LJIILJJIL(hSImageView, iImageModel, null, -1, -1, postprocessor, null, false);
    }

    public static void bindImage(HSImageView hSImageView, IImageModel iImageModel, int i) {
        Drawable drawable;
        if (i <= 0) {
            drawable = null;
        } else {
            drawable = C1621630sBy.LJI().getResources().getDrawable(i);
        }
        LJIILJJIL(hSImageView, iImageModel, drawable, -1, -1, null, null, false);
    }

    public static void LIZLLL(HSImageView hSImageView, IImageModel iImageModel, BaseControllerListener baseControllerListener) {
        if (hSImageView != null && iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            ImageRequest[] imageRequestArrLJIIZILJ = LJIIZILJ(iImageModel, null, null, false);
            if (imageRequestArrLJIIZILJ.length == 0) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(hSImageView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIIZILJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void LIZ(HSImageView hSImageView, IImageModel iImageModel, int i, int i2) {
        LJIILJJIL(hSImageView, iImageModel, null, i, i2, null, null, false);
    }

    public static void LJI(HSImageView hSImageView, IImageModel iImageModel, int i, int i2) {
        LJIILJJIL(hSImageView, iImageModel, null, i, i2, null, null, false);
    }

    public static void LJIILLIIL(HSImageView hSImageView, IImageModel iImageModel, ImageLoadListenerAdapter imageLoadListenerAdapter, boolean z) {
        LJIILJJIL(hSImageView, iImageModel, null, -1, -1, null, imageLoadListenerAdapter, z);
    }

    public static void LJ(int i, int i2, HSImageView hSImageView, String str) {
        if (hSImageView != null && !TextUtils.isEmpty(str)) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            if (i > 0 && i2 > 0) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i, i2));
            }
            hSImageView.setImageURI(imageRequestBuilderNewBuilderWithSource.build().getSourceUri());
        }
    }

    public static void LJIJI(String str, int i, int i2, InterfaceC1611690rvw interfaceC1611690rvw) {
        ResizeOptions resizeOptions = null;
        if (i > 0 && i2 > 0) {
            resizeOptions = new ResizeOptions(i, i2);
        }
        ArrayList arrayList = new ArrayList();
        Uri uri = Uri.parse(str);
        if (uri != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            if (imageRequestBuild != null) {
                arrayList.add(imageRequestBuild);
            }
        }
        LJIJJ((ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]), interfaceC1611690rvw);
    }

    public static ImageRequest[] LJIIZILJ(IImageModel iImageModel, ResizeOptions resizeOptions, Postprocessor postprocessor, boolean z) {
        if (iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            ArrayList arrayList = new ArrayList();
            C1885700z3t c1885700z3t = new C1885700z3t();
            for (String str : iImageModel.getUrls()) {
                if (!StringUtils.isEmpty(str)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    if (postprocessor != null) {
                        imageRequestBuilderNewBuilderWithSource.setPostprocessor(postprocessor);
                    }
                    if (resizeOptions != null) {
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                    }
                    c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource);
                    if (LiveInfraSettingKeys.LIVE_BLUR_CACHE_KEY_OPT.getValue().booleanValue() && z) {
                        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
                        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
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

    public static void LJII(HSImageView hSImageView, IImageModel iImageModel, int i, int i2, ImageLoadListener imageLoadListener) {
        LJIILJJIL(hSImageView, iImageModel, null, i, i2, null, imageLoadListener, false);
    }

    public static void LJIILJJIL(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, Drawable drawable, int i, int i2, Postprocessor postprocessor, ImageLoadListener imageLoadListener, boolean z) {
        LJIIL(simpleDraweeView, iImageModel, drawable, 300, i, i2, postprocessor, imageLoadListener, z, false, true);
    }

    public static void LJIIL(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, Drawable drawable, int i, int i2, int i3, Postprocessor postprocessor, ImageLoadListener imageLoadListener, boolean z, boolean z2, boolean z3) {
        LJIILIIL(simpleDraweeView, iImageModel, drawable, i, i2, i3, postprocessor, imageLoadListener, z, z2, z3, false);
    }

    public static void LJIILIIL(SimpleDraweeView simpleDraweeView, IImageModel iImageModel, Drawable drawable, int i, int i2, int i3, Postprocessor postprocessor, ImageLoadListener imageLoadListener, boolean z, boolean z2, boolean z3, boolean z4) {
        ResizeOptions resizeOptions;
        if (simpleDraweeView != null && iImageModel != null && iImageModel.getUrls() != null && iImageModel.getUrls().size() != 0) {
            if (z3 && (i2 < 0 || i3 < 0)) {
                i2 = simpleDraweeView.getMeasuredWidth();
                i3 = simpleDraweeView.getMeasuredHeight();
            }
            if (i2 > 0 && i3 > 0) {
                resizeOptions = new ResizeOptions(i2, i3);
            } else {
                resizeOptions = null;
            }
            ImageRequest[] imageRequestArrLJIIZILJ = LJIIZILJ(iImageModel, resizeOptions, postprocessor, z2);
            if (imageRequestArrLJIIZILJ != null && imageRequestArrLJIIZILJ.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJIIZILJ);
                if (z) {
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                }
                if (drawable != null) {
                    if (simpleDraweeView.getHierarchy() == null) {
                        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(simpleDraweeView.getContext().getResources());
                        genericDraweeHierarchyBuilder.setFadeDuration(i);
                        genericDraweeHierarchyBuilder.setPlaceholderImage(drawable);
                        genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                    } else {
                        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                        hierarchy.setFadeDuration(i);
                        hierarchy.setPlaceholderImage(drawable);
                        simpleDraweeView.setHierarchy(hierarchy);
                    }
                } else if (simpleDraweeView.getHierarchy() == null) {
                    GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder2 = new GenericDraweeHierarchyBuilder(simpleDraweeView.getContext().getResources());
                    genericDraweeHierarchyBuilder2.setFadeDuration(i);
                    simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder2.build());
                } else {
                    GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
                    hierarchy2.setFadeDuration(i);
                    simpleDraweeView.setHierarchy(hierarchy2);
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1615660s2L(iImageModel, imageLoadListener, z4));
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                if (iImageModel.getImageContent() != null && !TextUtils.isEmpty(iImageModel.getImageContent().getAccessibilityText())) {
                    simpleDraweeView.setFocusable(true);
                    simpleDraweeView.setImportantForAccessibility(1);
                    LiveAccessibilityHelper.LIZ(simpleDraweeView, iImageModel.getImageContent().getAccessibilityText());
                    return;
                }
                simpleDraweeView.setImportantForAccessibility(2);
            }
        }
    }
}
