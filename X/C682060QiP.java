package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.postprocessors.BlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0QiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682060QiP {
    public static final /* synthetic */ int LIZ = 0;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "ImageLoader_<clinit>_HANDLER_MAIN");
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, final ImageModel imageModel, Drawable drawable, int i, int i2, BlurPostProcessor blurPostProcessor, final C922740a0j c922740a0j) {
        ResizeOptions resizeOptions;
        ImageRequest[] imageRequestArr;
        if (simpleDraweeView != null && imageModel != null && imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
            if (i < 0 || i2 < 0) {
                i = simpleDraweeView.getMeasuredWidth();
                i2 = simpleDraweeView.getMeasuredHeight();
            }
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            if (imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : imageModel.getUrls()) {
                    if (!StringUtils.isEmpty(str)) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                        if (blurPostProcessor != null) {
                            imageRequestBuilderNewBuilderWithSource.setPostprocessor(blurPostProcessor);
                        }
                        if (resizeOptions != null) {
                            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                        }
                        arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                    }
                }
                if (arrayList.size() == 0) {
                    imageRequestArr = new ImageRequest[0];
                } else {
                    imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
                    if (imageRequestArr == null) {
                        return;
                    }
                }
            } else {
                imageRequestArr = new ImageRequest[0];
            }
            if (imageRequestArr.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                if (drawable != null) {
                    if (simpleDraweeView.getHierarchy() == null) {
                        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(simpleDraweeView.getContext().getResources());
                        genericDraweeHierarchyBuilder.setFadeDuration(300);
                        genericDraweeHierarchyBuilder.setPlaceholderImage(drawable);
                        genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                    } else {
                        GenericDraweeHierarchy hierarchy = simpleDraweeView.getHierarchy();
                        hierarchy.setFadeDuration(300);
                        hierarchy.setPlaceholderImage(drawable);
                        simpleDraweeView.setHierarchy(hierarchy);
                    }
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new ControllerListener<ImageInfo>(imageModel, c922740a0j) { // from class: X.0sBz
                    public final ImageModel LIZ;
                    public final InterfaceC1621670sC2 LIZIZ;

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageFailed(String str2, Throwable th) {
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onRelease(String str2) {
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str2, ImageInfo imageInfo) {
                    }

                    {
                        this.LIZ = imageModel;
                        this.LIZIZ = c922740a0j;
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onSubmit(String str2, Object obj) {
                        InterfaceC1621670sC2 interfaceC1621670sC2 = this.LIZIZ;
                        if (interfaceC1621670sC2 != null) {
                            interfaceC1621670sC2.onLoadStarted();
                        }
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str2, Throwable th) {
                        InterfaceC1621670sC2 interfaceC1621670sC2 = this.LIZIZ;
                        if (interfaceC1621670sC2 != null) {
                            new RuntimeException(th);
                            interfaceC1621670sC2.onLoadFailed();
                        }
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                        int width;
                        ImageInfo imageInfo2 = imageInfo;
                        C1621650sC0 c1621650sC0 = C1621650sC0.LIZLLL;
                        ImageModel imageModel2 = this.LIZ;
                        c1621650sC0.getClass();
                        if (imageModel2 != null && !Lists.isEmpty(imageModel2.getUrls())) {
                            synchronized (c1621650sC0.LIZJ) {
                                Iterator<String> it = imageModel2.getUrls().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (((LinkedList) c1621650sC0.LIZIZ).contains(it.next())) {
                                        break;
                                    }
                                }
                            }
                        }
                        int height = -1;
                        if (imageInfo2 != null) {
                            width = imageInfo2.getWidth();
                            height = imageInfo2.getHeight();
                        } else {
                            width = -1;
                        }
                        ImageModel imageModel3 = this.LIZ;
                        if (imageModel3 != null) {
                            final C1621650sC0 c1621650sC02 = C1621650sC0.LIZLLL;
                            c1621650sC02.getClass();
                            final List<String> urls = imageModel3.getUrls();
                            if (urls != null && !urls.isEmpty()) {
                                c1621650sC02.LIZ.execute(new Runnable() { // from class: X.0sC1
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        synchronized (c1621650sC02.LIZJ) {
                                            c1621650sC02.LIZIZ.removeAll(urls);
                                        }
                                    }
                                });
                            }
                            this.LIZ.setLoaded(true);
                        }
                        InterfaceC1621670sC2 interfaceC1621670sC2 = this.LIZIZ;
                        if (interfaceC1621670sC2 != null) {
                            interfaceC1621670sC2.LIZ(width, height);
                        }
                    }
                });
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                if (imageModel.getImageContent() != null && !TextUtils.isEmpty(imageModel.getImageContent().getAccessibilityText())) {
                    simpleDraweeView.setFocusable(true);
                }
            }
        }
    }
}
