package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0z0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883620z0X {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("%%from=im");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZLLL(final C1883630z0Y params) {
        ResizeOptions resizeOptions;
        ImageRequest[] imageRequestArr;
        ImageRequestBuilder imageRequestBuilderLIZJ;
        ImageRequest imageRequestBuild;
        List<String> urlList;
        ImageRequestBuilder imageRequestBuilderLIZJ2;
        ImageRequest imageRequestBuild2;
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && params.LIZ != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0z0Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1883620z0X.LIZLLL(params);
                }
            });
            return;
        }
        ImageView imageView = params.LIZ;
        boolean z = imageView instanceof SimpleDraweeView;
        if (z) {
            DraweeView draweeView = (DraweeView) imageView;
            GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
            Drawable drawable = params.LJIIIZ;
            if (drawable != null) {
                ScalingUtils.ScaleType scaleType = params.LJIIJ;
                if (scaleType != null) {
                    genericDraweeHierarchy.setPlaceholderImage(drawable, scaleType);
                } else {
                    genericDraweeHierarchy.setPlaceholderImage(drawable);
                }
            }
            Drawable drawable2 = params.LJIIJJI;
            if (drawable2 != null) {
                ScalingUtils.ScaleType scaleType2 = params.LJIIL;
                if (scaleType2 != null) {
                    genericDraweeHierarchy.setFailureImage(drawable2, scaleType2);
                } else {
                    genericDraweeHierarchy.setFailureImage(drawable2);
                }
            }
            Drawable drawable3 = params.LJIILIIL;
            if (drawable3 != null) {
                ScalingUtils.ScaleType scaleType3 = params.LJIILJJIL;
                if (scaleType3 != null) {
                    genericDraweeHierarchy.setRetryImage(drawable3, scaleType3);
                } else {
                    genericDraweeHierarchy.setRetryImage(drawable3);
                }
            }
            if (params.LJIIJJI == null) {
                genericDraweeHierarchy.setFailureImage(ContextCompat.getDrawable(draweeView.getContext(), R.color.__res_0x7f060040));
            }
        }
        int i2 = params.LJ;
        if (i2 > 0 && (i = params.LJFF) > 0) {
            resizeOptions = new ResizeOptions(i2, i);
        } else {
            resizeOptions = null;
        }
        UrlModel urlModel = params.LIZIZ;
        if (urlModel != null && urlModel.getUrlList() != null) {
            List<String> urlList2 = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList2);
            if (urlList2.size() > 0) {
                Priority priority = Priority.MEDIUM;
                Bitmap.Config config = params.LJI;
                if (config == null) {
                    config = Bitmap.Config.RGB_565;
                }
                UrlModel urlModel2 = params.LIZIZ;
                if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null && !urlList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    List<String> urlList3 = urlModel2.getUrlList();
                    Intrinsics.checkNotNull(urlList3);
                    for (String str : urlList3) {
                        if (str != null && str.length() != 0 && (imageRequestBuilderLIZJ2 = LIZJ(str, priority, config, resizeOptions, false)) != null && (imageRequestBuild2 = imageRequestBuilderLIZJ2.build()) != null) {
                            arrayList.add(imageRequestBuild2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        imageRequestArr = new ImageRequest[0];
                    } else {
                        imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
                    }
                } else {
                    imageRequestArr = new ImageRequest[0];
                }
                if (imageRequestArr.length != 0 && z) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    DraweeView draweeView2 = (DraweeView) imageView;
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView2.getController());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    if (!TextUtils.isEmpty(null) && (imageRequestBuilderLIZJ = LIZJ(null, Priority.MEDIUM, Bitmap.Config.RGB_565, resizeOptions, false)) != null && (imageRequestBuild = imageRequestBuilderLIZJ.build()) != null) {
                        pipelineDraweeControllerBuilder.setLowResImageRequest(imageRequestBuild);
                        pipelineDraweeControllerBuilder.setRetainImageOnFailure(true);
                    }
                    LIZIZ(pipelineDraweeControllerBuilder, params);
                    pipelineDraweeControllerBuilder.setCallerContext((Object) LIZ());
                    pipelineDraweeControllerBuilder.setAutoPlayAnimations(params.LJIIIIZZ);
                    if (params.LJIILIIL != null) {
                        pipelineDraweeControllerBuilder.setTapToRetryEnabled(true);
                    }
                    draweeView2.setController(pipelineDraweeControllerBuilder.build());
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(params.LIZJ)) {
            ImageRequestBuilder imageRequestBuilderLIZJ3 = LIZJ(params.LIZJ, null, params.LJI, resizeOptions, false);
            if (imageRequestBuilderLIZJ3 == null) {
                return;
            }
            if (params.LJI != null) {
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setBitmapConfig(params.LJI);
                imageDecodeOptionsBuilder.setForceStaticImage(false);
                imageRequestBuilderLIZJ3.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
            }
            if (z) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                DraweeView draweeView3 = (DraweeView) imageView;
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(draweeView3.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setImageRequest(imageRequestBuilderLIZJ3.build());
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2;
                LIZIZ(pipelineDraweeControllerBuilder2, params);
                pipelineDraweeControllerBuilder2.setAutoPlayAnimations(params.LJIIIIZZ);
                pipelineDraweeControllerBuilder2.setCallerContext((Object) LIZ());
                draweeView3.setController(pipelineDraweeControllerBuilder2.build());
                return;
            }
            return;
        }
        int i3 = params.LIZLLL;
        if (i3 != -1) {
            ImageRequest imageRequestBuild3 = ImageRequestBuilder.newBuilderWithResourceId(i3).build();
            if (z) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder3 = Fresco.newDraweeControllerBuilder();
                DraweeView draweeView4 = (DraweeView) imageView;
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setOldController(draweeView4.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setImageRequest(imageRequestBuild3);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder3 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder3;
                LIZIZ(pipelineDraweeControllerBuilder3, params);
                pipelineDraweeControllerBuilder3.setAutoPlayAnimations(params.LJIIIIZZ);
                pipelineDraweeControllerBuilder3.setCallerContext((Object) LIZ());
                draweeView4.setController(pipelineDraweeControllerBuilder3.build());
                return;
            }
            if (imageView != null) {
                imageView.setImageURI(imageRequestBuild3.getSourceUri());
            }
        }
    }

    public static void LIZIZ(PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder, final C1883630z0Y c1883630z0Y) {
        c1883630z0Y.getClass();
        if (TextUtils.isEmpty("")) {
            if (pipelineDraweeControllerBuilder != null) {
                pipelineDraweeControllerBuilder.setControllerListener(c1883630z0Y.LJII);
            }
        } else if (pipelineDraweeControllerBuilder != null) {
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0z0a
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onRelease(str);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onControllerStart(ImageRequest imageRequest, long j) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onControllerStart(imageRequest, j);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFailure(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageFailed(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageSet(String str, Object obj) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageSet(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onSubmit(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFinalImageSet(str, obj, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onIntermediateImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onIntermediateImageSet(str, imageInfo, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                    BaseControllerListener<ImageInfo> baseControllerListener = c1883630z0Y.LJII;
                    if (baseControllerListener != null) {
                        baseControllerListener.onFinalImageSet(str, imageInfo, animatable);
                    }
                }
            });
        }
    }

    public static ImageRequestBuilder LIZJ(String str, Priority priority, Bitmap.Config config, ResizeOptions resizeOptions, boolean z) {
        boolean z2;
        Uri uriFromFile;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = null;
        if (z2) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
            uriFromFile = Uri.fromFile(new File(str));
        } else {
            uriFromFile = Uri.parse(str);
        }
        if (uriFromFile != null) {
            imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uriFromFile);
            if (priority != null) {
                imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
            }
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            imageDecodeOptionsBuilder.setForceStaticImage(z);
            if (config != null) {
                imageDecodeOptionsBuilder.setBitmapConfig(config);
            }
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        }
        return imageRequestBuilderNewBuilderWithSource;
    }
}
