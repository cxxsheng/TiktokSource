package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.GenericDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618880s7X {
    public static void LJFF(GenericDraweeView genericDraweeView) {
        GenericDraweeHierarchy hierarchy;
        if (genericDraweeView != null && (hierarchy = genericDraweeView.getHierarchy()) != null) {
            hierarchy.setFadeDuration(0);
        }
    }

    public static void LIZ(GenericDraweeView genericDraweeView, int i) {
        if (genericDraweeView == null) {
            return;
        }
        genericDraweeView.setImageURI(ImageRequestBuilder.newBuilderWithResourceId(i).build().getSourceUri());
    }

    public static void LJ(GenericDraweeView genericDraweeView, String str) {
        if (genericDraweeView != null && !TextUtils.isEmpty(str)) {
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            genericDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public static void LIZIZ(GenericDraweeView view, ImageModel imageModel) {
        C1884250z1Y c1884250z1Y;
        List<String> urls;
        String str;
        Boolean boolValueOf = Boolean.valueOf(C1884240z1X.LIZ);
        if (boolValueOf != null && boolValueOf.booleanValue() && imageModel != null && (urls = imageModel.getUrls()) != null && !urls.isEmpty() && (str = urls.get(0)) != null) {
            try {
                boolean zIsInBitmapMemoryCache = Fresco.getImagePipeline().isInBitmapMemoryCache(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build());
                Intrinsics.checkNotNullParameter(view, "view");
                c1884250z1Y = new C1884250z1Y(view, null, str, zIsInBitmapMemoryCache);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ima8.ima50", "getImageLoadListener", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            c1884250z1Y = null;
        }
        LIZLLL(view, imageModel, null, c1884250z1Y);
    }

    public static void LIZJ(GenericDraweeView genericDraweeView, ImageModel imageModel, int i) throws Resources.NotFoundException {
        Drawable drawable;
        ImageRequest[] imageRequestArr;
        ResizeOptions resizeOptions = null;
        if (i <= 0) {
            drawable = null;
        } else {
            drawable = C826900WPd.LIZLLL().getResources().getDrawable(i);
        }
        if (genericDraweeView != null && imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
            int measuredWidth = genericDraweeView.getMeasuredWidth();
            int measuredHeight = genericDraweeView.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                resizeOptions = new ResizeOptions(measuredWidth, measuredHeight);
            }
            if (imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : imageModel.getUrls()) {
                    if (!StringUtils.isEmpty(str)) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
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
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                if (drawable != null) {
                    if (genericDraweeView.getHierarchy() == null) {
                        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(genericDraweeView.getContext().getResources());
                        genericDraweeHierarchyBuilder.setFadeDuration(300);
                        genericDraweeHierarchyBuilder.setPlaceholderImage(drawable);
                        genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        genericDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                    } else {
                        GenericDraweeHierarchy hierarchy = genericDraweeView.getHierarchy();
                        hierarchy.setFadeDuration(300);
                        hierarchy.setPlaceholderImage(drawable);
                        genericDraweeView.setHierarchy(hierarchy);
                    }
                }
                genericDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }

    public static void LIZLLL(GenericDraweeView genericDraweeView, ImageModel imageModel, C1776620wDx c1776620wDx, C1884250z1Y c1884250z1Y) {
        ImageRequest[] imageRequestArr;
        if (genericDraweeView != null && imageModel != null && imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
            if (imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : imageModel.getUrls()) {
                    if (!StringUtils.isEmpty(str)) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                        if (c1776620wDx != null) {
                            imageRequestBuilderNewBuilderWithSource.setPostprocessor(c1776620wDx);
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
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(genericDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                if (c1884250z1Y != null) {
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c1884250z1Y);
                }
                genericDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }
}
