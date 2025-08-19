package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.emoji.view.ImEmojiImageView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883600z0V {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && (!urlList.isEmpty())) {
            return true;
        }
        return false;
    }

    public static void LJI(final ImageRequest imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (!Fresco.hasBeenInitialized()) {
            return;
        }
        Fresco.getImagePipeline().isInDiskCache(imageRequest).subscribe(new AbstractC1606960roJ() { // from class: X.0roI
            @Override // X.AbstractC1606960roJ
            public final void LIZ(DataSource<Boolean> dataSource) {
                Fresco.getImagePipeline().prefetchToDiskCache(imageRequest, null);
            }

            @Override // X.AbstractC1606960roJ
            public final void LIZIZ(boolean z) {
                if (!z) {
                    Fresco.getImagePipeline().prefetchToDiskCache(imageRequest, null);
                }
            }
        }, ThreadPoolHelper.getIOExecutor());
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.0hlQ] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0hlQ] */
    public static void LIZLLL(LoadParams loadParams) {
        boolean z;
        List<String> urlList;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        if (loadParams.LIZ == null && !loadParams.LJIILJJIL) {
            return;
        }
        RemoteImageView remoteImageView = loadParams.LIZ;
        UrlModel urlModel = loadParams.LIZIZ;
        final String str = loadParams.LIZJ;
        String str2 = "";
        boolean z2 = true;
        boolean zLJI = false;
        final String uri = null;
        if (LIZJ(urlModel)) {
            ArrayList arrayList = new ArrayList();
            if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null && (!urlList2.isEmpty())) {
                int size = urlList2.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(LIZ(urlList2.get(i), loadParams));
                }
            }
            ImageRequest[] imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[0]);
            if (imageRequestArr.length == 0) {
                return;
            }
            if (remoteImageView != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(remoteImageView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                if (loadParams.LJI && loadParams.LJII) {
                    z = true;
                } else {
                    z = false;
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(z);
                String str3 = loadParams.LJIIJ;
                if (str3 != null) {
                    str2 = str3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("%%from=im_emoji");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) StringBuilderCache.release(sb));
                final BaseControllerListener<ImageInfo> baseControllerListener = loadParams.LJIIL;
                final WeakReference weakReference = new WeakReference(remoteImageView);
                final ?? r4 = new BaseControllerListener<ImageInfo>() { // from class: X.0hlQ
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onRelease(String str4) {
                        ImEmojiImageView imEmojiImageView;
                        SimpleDraweeView simpleDraweeView = weakReference.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onRelease(str4);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onControllerStart(ImageRequest imageRequest, long j) {
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onControllerStart(imageRequest, j);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageFailed(String str4, Throwable th) {
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onIntermediateImageFailed(str4, th);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageSet(String str4, Object obj) {
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onIntermediateImageSet(str4, obj);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onSubmit(String str4, Object obj) {
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onSubmit(str4, obj);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onRelease(String str4, ImageRequest imageRequest) {
                        ImEmojiImageView imEmojiImageView;
                        SimpleDraweeView simpleDraweeView = weakReference.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onRelease(str4, imageRequest);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str4, Throwable th) {
                        ImEmojiImageView imEmojiImageView;
                        SimpleDraweeView simpleDraweeView = weakReference.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onFailure(str4, th);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onIntermediateImageSet(String str4, ImageInfo imageInfo, Animatable animatable) {
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onIntermediateImageSet(str4, imageInfo, animatable);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onFailure(String str4, ImageRequest imageRequest, Throwable th) {
                        ImEmojiImageView imEmojiImageView;
                        SimpleDraweeView simpleDraweeView = weakReference.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onFailure(str4, imageRequest, th);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str4, Object obj, Animatable animatable) {
                        ImEmojiImageView imEmojiImageView;
                        SimpleDraweeView simpleDraweeView = weakReference.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onFinalImageSet(str4, obj, animatable);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onFinalImageSet(String str4, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                        BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                        if (baseControllerListener2 != null) {
                            baseControllerListener2.onFinalImageSet(str4, imageInfo, animatable);
                        }
                    }
                };
                if ((remoteImageView instanceof ImEmojiImageView) && loadParams.LJI) {
                    ImEmojiImageView imEmojiImageView = (ImEmojiImageView) remoteImageView;
                    imEmojiImageView.getHierarchy().setBackgroundImage(null);
                    ScalingUtils.ScaleType actualImageScaleType = loadParams.LJJ;
                    if (actualImageScaleType == null) {
                        GenericDraweeHierarchy hierarchy = imEmojiImageView.getHierarchy();
                        if (hierarchy != null) {
                            actualImageScaleType = hierarchy.getActualImageScaleType();
                        } else {
                            actualImageScaleType = null;
                        }
                    }
                    if (urlModel != null && urlModel.getUrlList() != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
                        zLJI = imEmojiImageView.LJI(urlModel.getUri(), actualImageScaleType);
                    }
                } else {
                    remoteImageView.getHierarchy().setBackgroundImage(null);
                }
                Intrinsics.checkNotNull(pipelineDraweeControllerBuilderNewDraweeControllerBuilder);
                LIZJ(null);
                LIZIZ(loadParams, remoteImageView, zLJI);
                LJ(loadParams.LJIIL, zLJI);
                BaseControllerListener<ImageInfo> baseControllerListener2 = r4;
                if (loadParams.LJIIJJI) {
                    baseControllerListener2 = r4;
                    if (loadParams.LJI) {
                        int i2 = ImEmojiImageView.c;
                        if (urlModel != null) {
                            uri = urlModel.getUri();
                        }
                        baseControllerListener2 = new BaseControllerListener<ImageInfo>() { // from class: X.0z0d
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onRelease(String str4) {
                                super.onRelease(str4);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onRelease(str4);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onControllerStart(ImageRequest imageRequest, long j) {
                                super.onControllerStart(imageRequest, j);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onControllerStart(imageRequest, j);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onIntermediateImageFailed(String str4, Throwable th) {
                                super.onIntermediateImageFailed(str4, th);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onIntermediateImageFailed(str4, th);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onIntermediateImageSet(String str4, Object obj) {
                                super.onIntermediateImageSet(str4, obj);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onIntermediateImageSet(str4, obj);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onRelease(String str4, ImageRequest imageRequest) {
                                super.onRelease(str4, imageRequest);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onRelease(str4, imageRequest);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onSubmit(String str4, Object obj) {
                                super.onSubmit(str4, obj);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onSubmit(str4, obj);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFailure(String str4, Throwable th) {
                                super.onFailure(str4, th);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onFailure(str4, th);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onFailure(String str4, ImageRequest imageRequest, Throwable th) {
                                super.onFailure(str4, imageRequest, th);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onFailure(str4, imageRequest, th);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onIntermediateImageSet(String str4, ImageInfo imageInfo, Animatable animatable) {
                                super.onIntermediateImageSet(str4, imageInfo, animatable);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onIntermediateImageSet(str4, imageInfo, animatable);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str4, Object obj, Animatable animatable) {
                                ImageInfo imageInfo = (ImageInfo) obj;
                                super.onFinalImageSet(str4, imageInfo, animatable);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onFinalImageSet(str4, imageInfo, animatable);
                                }
                                if (IMExtensionsKt.isNonNullOrEmpty(uri) && !TextUtils.isEmpty(uri)) {
                                    EmojiServiceProxy.get().LJJIFFI();
                                    C1887140z6D c1887140z6D = C1887140z6D.LIZ;
                                    if (!c1887140z6D.LJ(uri) && (imageInfo instanceof CloseableAnimatedImage)) {
                                        EmojiServiceProxy.get().LJJIFFI();
                                        c1887140z6D.LIZIZ(uri, (CloseableAnimatedImage) imageInfo);
                                    }
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onFinalImageSet(String str4, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                                super.onFinalImageSet(str4, imageInfo, animatable, imageRequest, map);
                                BaseControllerListener<ImageInfo> baseControllerListener3 = r4;
                                if (baseControllerListener3 != null) {
                                    baseControllerListener3.onFinalImageSet(str4, imageInfo, animatable, imageRequest, map);
                                }
                            }
                        };
                    }
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener2);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                remoteImageView.setController(abstractDraweeControllerBuild);
                return;
            }
            if (loadParams.LJIILJJIL) {
                if (loadParams.LJIILL) {
                    LJI((ImageRequest) ArraysKt___ArraysKt.first(imageRequestArr));
                    return;
                }
                ImageRequest imageRequest = (ImageRequest) ArraysKt___ArraysKt.first(imageRequestArr);
                if (urlModel != null) {
                    uri = urlModel.getUri();
                }
                LJFF(uri, imageRequest);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ImageRequest imageRequestLIZ = LIZ(str, loadParams);
            if (remoteImageView != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(remoteImageView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setImageRequest(imageRequestLIZ);
                if (!loadParams.LJI || !loadParams.LJII) {
                    z2 = false;
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(z2);
                String str4 = loadParams.LJIIJ;
                if (str4 != null) {
                    str2 = str4;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("%%from=im_emoji");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setCallerContext((Object) StringBuilderCache.release(sb2));
                final BaseControllerListener<ImageInfo> baseControllerListener3 = loadParams.LJIIL;
                final WeakReference weakReference2 = new WeakReference(remoteImageView);
                final ?? r42 = new BaseControllerListener<ImageInfo>() { // from class: X.0hlQ
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onRelease(String str42) {
                        ImEmojiImageView imEmojiImageView2;
                        SimpleDraweeView simpleDraweeView = weakReference2.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView2 = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView2.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onRelease(str42);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onControllerStart(ImageRequest imageRequest2, long j) {
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onControllerStart(imageRequest2, j);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageFailed(String str42, Throwable th) {
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onIntermediateImageFailed(str42, th);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageSet(String str42, Object obj) {
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onIntermediateImageSet(str42, obj);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onSubmit(String str42, Object obj) {
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onSubmit(str42, obj);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onRelease(String str42, ImageRequest imageRequest2) {
                        ImEmojiImageView imEmojiImageView2;
                        SimpleDraweeView simpleDraweeView = weakReference2.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView2 = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView2.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onRelease(str42, imageRequest2);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str42, Throwable th) {
                        ImEmojiImageView imEmojiImageView2;
                        SimpleDraweeView simpleDraweeView = weakReference2.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView2 = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView2.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onFailure(str42, th);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onIntermediateImageSet(String str42, ImageInfo imageInfo, Animatable animatable) {
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onIntermediateImageSet(str42, imageInfo, animatable);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onFailure(String str42, ImageRequest imageRequest2, Throwable th) {
                        ImEmojiImageView imEmojiImageView2;
                        SimpleDraweeView simpleDraweeView = weakReference2.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView2 = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView2.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onFailure(str42, imageRequest2, th);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str42, Object obj, Animatable animatable) {
                        ImEmojiImageView imEmojiImageView2;
                        SimpleDraweeView simpleDraweeView = weakReference2.get();
                        if ((simpleDraweeView instanceof ImEmojiImageView) && (imEmojiImageView2 = (ImEmojiImageView) simpleDraweeView) != null) {
                            imEmojiImageView2.LJIIL();
                        }
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onFinalImageSet(str42, obj, animatable);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener
                    public final void onFinalImageSet(String str42, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest2, Map map) {
                        BaseControllerListener<ImageInfo> baseControllerListener22 = baseControllerListener3;
                        if (baseControllerListener22 != null) {
                            baseControllerListener22.onFinalImageSet(str42, imageInfo, animatable);
                        }
                    }
                };
                if ((remoteImageView instanceof ImEmojiImageView) && loadParams.LJI) {
                    ImEmojiImageView imEmojiImageView2 = (ImEmojiImageView) remoteImageView;
                    imEmojiImageView2.getHierarchy().setBackgroundImage(null);
                    zLJI = imEmojiImageView2.LJI(str, loadParams.LJJ);
                } else {
                    remoteImageView.getHierarchy().setBackgroundImage(null);
                }
                Intrinsics.checkNotNull(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2);
                LIZJ(null);
                LIZIZ(loadParams, remoteImageView, zLJI);
                LJ(loadParams.LJIIL, zLJI);
                BaseControllerListener<ImageInfo> baseControllerListener4 = r42;
                if (loadParams.LJIIJJI) {
                    baseControllerListener4 = r42;
                    if (loadParams.LJI) {
                        int i3 = ImEmojiImageView.c;
                        baseControllerListener4 = new BaseControllerListener<ImageInfo>() { // from class: X.0z0d
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onRelease(String str42) {
                                super.onRelease(str42);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onRelease(str42);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onControllerStart(ImageRequest imageRequest2, long j) {
                                super.onControllerStart(imageRequest2, j);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onControllerStart(imageRequest2, j);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onIntermediateImageFailed(String str42, Throwable th) {
                                super.onIntermediateImageFailed(str42, th);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onIntermediateImageFailed(str42, th);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onIntermediateImageSet(String str42, Object obj) {
                                super.onIntermediateImageSet(str42, obj);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onIntermediateImageSet(str42, obj);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onRelease(String str42, ImageRequest imageRequest2) {
                                super.onRelease(str42, imageRequest2);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onRelease(str42, imageRequest2);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onSubmit(String str42, Object obj) {
                                super.onSubmit(str42, obj);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onSubmit(str42, obj);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFailure(String str42, Throwable th) {
                                super.onFailure(str42, th);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onFailure(str42, th);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onFailure(String str42, ImageRequest imageRequest2, Throwable th) {
                                super.onFailure(str42, imageRequest2, th);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onFailure(str42, imageRequest2, th);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onIntermediateImageSet(String str42, ImageInfo imageInfo, Animatable animatable) {
                                super.onIntermediateImageSet(str42, imageInfo, animatable);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onIntermediateImageSet(str42, imageInfo, animatable);
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str42, Object obj, Animatable animatable) {
                                ImageInfo imageInfo = (ImageInfo) obj;
                                super.onFinalImageSet(str42, imageInfo, animatable);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onFinalImageSet(str42, imageInfo, animatable);
                                }
                                if (IMExtensionsKt.isNonNullOrEmpty(str) && !TextUtils.isEmpty(str)) {
                                    EmojiServiceProxy.get().LJJIFFI();
                                    C1887140z6D c1887140z6D = C1887140z6D.LIZ;
                                    if (!c1887140z6D.LJ(str) && (imageInfo instanceof CloseableAnimatedImage)) {
                                        EmojiServiceProxy.get().LJJIFFI();
                                        c1887140z6D.LIZIZ(str, (CloseableAnimatedImage) imageInfo);
                                    }
                                }
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener
                            public final void onFinalImageSet(String str42, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest2, Map map) {
                                super.onFinalImageSet(str42, imageInfo, animatable, imageRequest2, map);
                                BaseControllerListener<ImageInfo> baseControllerListener32 = r42;
                                if (baseControllerListener32 != null) {
                                    baseControllerListener32.onFinalImageSet(str42, imageInfo, animatable, imageRequest2, map);
                                }
                            }
                        };
                    }
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(baseControllerListener4);
                remoteImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
                return;
            }
            if (!loadParams.LJIILJJIL) {
                return;
            }
            if (loadParams.LJIILL) {
                LJI(imageRequestLIZ);
                return;
            } else {
                LJFF(str, imageRequestLIZ);
                return;
            }
        }
        Integer num = loadParams.LJIIIZ;
        if (num == null || !(remoteImageView instanceof SimpleDraweeView)) {
            return;
        }
        Intrinsics.checkNotNull(num);
        remoteImageView.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(num.intValue()).build().getSourceUri());
    }

    public static void LJ(BaseControllerListener baseControllerListener, boolean z) {
        C1752580vbB c1752580vbB;
        if (z && (baseControllerListener instanceof C1752580vbB) && (c1752580vbB = (C1752580vbB) baseControllerListener) != null) {
            c1752580vbB.LIZIZ = Long.valueOf(System.currentTimeMillis() - c1752580vbB.LIZ.LJFF);
            c1752580vbB.LIZJ = true;
        }
    }

    public static ImageRequest LIZ(String str, LoadParams loadParams) {
        boolean z;
        int i;
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        boolean z2 = false;
        if (loadParams.LIZ == null && loadParams.LJIILJJIL) {
            z = true;
        } else {
            z = false;
        }
        imageDecodeOptionsBuilder.setBitmapConfig(loadParams.LJIIIIZZ);
        imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
        imageDecodeOptionsBuilder.setDecodePreviewFrame(true);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        if (z && loadParams.LJI) {
            z2 = true;
        }
        imageDecodeOptionsBuilder.setForceStaticImage(z2);
        ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
        int i2 = loadParams.LIZLLL;
        if (i2 > 0 && (i = loadParams.LJ) > 0) {
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i2, i));
        }
        if (loadParams.LJIILLIIL) {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
        } else {
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
        }
        Priority priority = loadParams.LJIILIIL;
        if (priority != null) {
            imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
        }
        imageRequestBuilderNewBuilderWithSource.setRequestListener(loadParams.LJFF);
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "build(...)");
        return imageRequestBuild;
    }

    public static void LJFF(final String str, final ImageRequest imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (!Fresco.hasBeenInitialized()) {
            return;
        }
        boolean zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequest);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preLoadToMemoryCache inBitmapMemoryCache:");
        sb.append(zIsInBitmapMemoryCache);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!zIsInBitmapMemoryCache) {
            Fresco.getImagePipeline().prefetchToBitmapCache(imageRequest, null).subscribe(new BaseDataSubscriber<Void>() { // from class: X.0z0W
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<Void> dataSource) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFailureImpl dataSource:");
                    sb2.append(dataSource);
                    IMLog.LIZ(StringBuilderCache.release(sb2));
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<Void> dataSource) {
                    C1887140z6D c1887140z6D = C1887140z6D.LIZ;
                    if (!c1887140z6D.LJ(str) && Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequest)) {
                        c1887140z6D.LIZ(Fresco.getImagePipeline().getCachedImage(Fresco.getImagePipeline().getCacheKey(imageRequest, null)), str);
                    }
                }
            }, ThreadPoolHelper.getIOExecutor());
            return;
        }
        C1887140z6D c1887140z6D = C1887140z6D.LIZ;
        if (c1887140z6D.LJ(str)) {
            return;
        }
        c1887140z6D.LIZ(Fresco.getImagePipeline().getCachedImage(Fresco.getImagePipeline().getCacheKey(imageRequest, null)), str);
    }

    public static void LIZIZ(LoadParams loadParams, RemoteImageView remoteImageView, boolean z) {
        GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
        if (!z) {
            Drawable drawable = loadParams.LJIIZILJ;
            if (drawable != null) {
                ScalingUtils.ScaleType scaleType = loadParams.LJIJ;
                if (scaleType != null) {
                    if (hierarchy != null) {
                        hierarchy.setPlaceholderImage(drawable, scaleType);
                    }
                } else if (hierarchy != null) {
                    hierarchy.setPlaceholderImage(drawable);
                }
            } else if (hierarchy != null) {
                hierarchy.setPlaceholderImage((Drawable) null);
            }
        } else if (hierarchy != null) {
            hierarchy.setPlaceholderImage((Drawable) null);
        }
        Drawable drawable2 = loadParams.LJIJI;
        if (drawable2 != null) {
            ScalingUtils.ScaleType scaleType2 = loadParams.LJIJJ;
            if (scaleType2 != null) {
                hierarchy.setFailureImage(drawable2, scaleType2);
            } else {
                hierarchy.setFailureImage(drawable2);
            }
        }
        ScalingUtils.ScaleType scaleType3 = loadParams.LJJ;
        if (scaleType3 != null) {
            hierarchy.setActualImageScaleType(scaleType3);
        }
        Drawable drawable3 = loadParams.LJIJJLI;
        if (drawable3 != null) {
            ScalingUtils.ScaleType scaleType4 = loadParams.LJIL;
            if (scaleType4 != null) {
                hierarchy.setRetryImage(drawable3, scaleType4);
            } else {
                hierarchy.setRetryImage(drawable3);
            }
        }
    }
}
