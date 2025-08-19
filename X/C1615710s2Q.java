package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.TagCompat$TagMap;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.0s2Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615710s2Q {
    public final Context LIZ;
    public DraweeHolder<DraweeHierarchy> LIZJ;
    public boolean LIZLLL;
    public ControllerListener LJ;
    public Uri LJFF;
    public ImageModel LJI;
    public ResizeOptions LJII;
    public final ScalingUtils.ScaleType LJIIJ;
    public final ScalingUtils.ScaleType LJIIJJI;
    public final ScalingUtils.ScaleType LJIIL;
    public final ScalingUtils.ScaleType LJIILIIL;
    public ScalingUtils.ScaleType LJIILJJIL;
    public RoundingParams LJIILL;
    public ViewOnAttachStateChangeListenerC1615730s2S LIZIZ = null;
    public final int LJIIIIZZ = 300;
    public Drawable LJIIIZ = null;

    public C1615710s2Q(Context context) {
        this.LIZ = context.getApplicationContext();
        ScalingUtils.ScaleType scaleType = GenericDraweeHierarchyBuilder.DEFAULT_SCALE_TYPE;
        this.LJIIJ = scaleType;
        this.LJIIJJI = scaleType;
        this.LJIIL = scaleType;
        this.LJIILIIL = scaleType;
        this.LJIILJJIL = GenericDraweeHierarchyBuilder.DEFAULT_ACTUAL_IMAGE_SCALE_TYPE;
        this.LJIILL = null;
        this.LJ = null;
        this.LIZJ = null;
    }

    public final void LIZ(ImageView.ScaleType scaleType) {
        ScalingUtils.ScaleType scaleType2 = GenericDraweeHierarchyBuilder.DEFAULT_ACTUAL_IMAGE_SCALE_TYPE;
        switch (C846040X0t.LIZ[scaleType.ordinal()]) {
            case 1:
                scaleType2 = ScalingUtils.ScaleType.CENTER;
                break;
            case 2:
                scaleType2 = ScalingUtils.ScaleType.CENTER_CROP;
                break;
            case 3:
                scaleType2 = ScalingUtils.ScaleType.CENTER_INSIDE;
                break;
            case 4:
                scaleType2 = ScalingUtils.ScaleType.FIT_CENTER;
                break;
            case 5:
                scaleType2 = ScalingUtils.ScaleType.FIT_START;
                break;
            case 6:
                scaleType2 = ScalingUtils.ScaleType.FIT_END;
                break;
            case 7:
                scaleType2 = ScalingUtils.ScaleType.FIT_XY;
                break;
            case 8:
                scaleType2 = ScalingUtils.ScaleType.FOCUS_CROP;
                break;
        }
        this.LJIILJJIL = scaleType2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(HSImageView hSImageView) {
        Object obj;
        if (hSImageView == 0) {
            return;
        }
        if (this.LJFF == null && this.LJI == null) {
            return;
        }
        final String str = "DraweeHolder";
        final C963580b4b c963580b4b = null;
        if (this.LIZJ == null) {
            Object tag = hSImageView.getTag();
            if (!(tag instanceof TagCompat$TagMap) || (obj = ((HashMap) tag).get("DraweeHolder")) == null) {
                obj = null;
            }
            if (obj instanceof DraweeHolder) {
                this.LIZJ = (DraweeHolder) obj;
            }
        }
        if (this.LJII == null && hSImageView.getMeasuredWidth() > 0 && hSImageView.getMeasuredHeight() > 0) {
            this.LJII = new ResizeOptions(hSImageView.getMeasuredWidth(), hSImageView.getMeasuredHeight());
        }
        DraweeHolder<DraweeHierarchy> draweeHolder = this.LIZJ;
        if (draweeHolder == null) {
            this.LIZJ = DraweeHolder.create(null, hSImageView.getContext());
            if (this.LIZIZ == null) {
                this.LIZIZ = new ViewOnAttachStateChangeListenerC1615730s2S(this);
            }
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(hSImageView.getResources());
            genericDraweeHierarchyBuilder.setPlaceholderImage(this.LJIIIZ);
            genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(this.LJIIJ);
            genericDraweeHierarchyBuilder.setFailureImage((Drawable) null);
            genericDraweeHierarchyBuilder.setFailureImageScaleType(this.LJIIL);
            genericDraweeHierarchyBuilder.setProgressBarImage((Drawable) null);
            genericDraweeHierarchyBuilder.setProgressBarImageScaleType(this.LJIILIIL);
            genericDraweeHierarchyBuilder.setRetryImage((Drawable) null);
            genericDraweeHierarchyBuilder.setRetryImageScaleType(this.LJIIJJI);
            genericDraweeHierarchyBuilder.setFadeDuration(this.LJIIIIZZ);
            genericDraweeHierarchyBuilder.setActualImageFocusPoint(null);
            genericDraweeHierarchyBuilder.setActualImageColorFilter(null);
            genericDraweeHierarchyBuilder.setActualImageScaleType(this.LJIILJJIL);
            genericDraweeHierarchyBuilder.setBackground(null);
            genericDraweeHierarchyBuilder.setOverlays(null);
            genericDraweeHierarchyBuilder.setPressedStateOverlay(null);
            genericDraweeHierarchyBuilder.setRoundingParams(this.LJIILL);
            this.LIZJ.setHierarchy(genericDraweeHierarchyBuilder.build());
            ImageRequest[] imageRequestArrLIZIZ = LIZIZ(this.LJFF, this.LJI, this.LJII, this.LIZLLL);
            if (imageRequestArrLIZIZ != null && imageRequestArrLIZIZ.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.LJ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LIZJ.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setRetainImageOnFailure(false);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setTapToRetryEnabled(false);
                this.LIZJ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                if (hSImageView instanceof InterfaceC1615740s2T) {
                    ((InterfaceC1615740s2T) hSImageView).LIZ();
                }
                if (hSImageView.isAttachedToWindow()) {
                    this.LIZIZ.onViewAttachedToWindow(hSImageView);
                }
                hSImageView.addOnAttachStateChangeListener(this.LIZIZ);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView, this.LIZIZ);
                final DraweeHolder<DraweeHierarchy> draweeHolder2 = this.LIZJ;
                Object tag2 = hSImageView.getTag();
                if (tag2 instanceof TagCompat$TagMap) {
                    ((HashMap) tag2).put("DraweeHolder", draweeHolder2);
                } else {
                    hSImageView.setTag(new HashMap<String, Object>(str, draweeHolder2, c963580b4b) { // from class: com.bytedance.android.gamecp.common.utils.TagCompat$TagMap
                        {
                            put(str, draweeHolder2);
                        }
                    });
                }
            } else {
                return;
            }
        } else {
            draweeHolder.onDetach();
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder2 = new GenericDraweeHierarchyBuilder(hSImageView.getResources());
            genericDraweeHierarchyBuilder2.setPlaceholderImage(this.LJIIIZ);
            genericDraweeHierarchyBuilder2.setPlaceholderImageScaleType(this.LJIIJ);
            genericDraweeHierarchyBuilder2.setFailureImage((Drawable) null);
            genericDraweeHierarchyBuilder2.setFailureImageScaleType(this.LJIIL);
            genericDraweeHierarchyBuilder2.setProgressBarImage((Drawable) null);
            genericDraweeHierarchyBuilder2.setProgressBarImageScaleType(this.LJIILIIL);
            genericDraweeHierarchyBuilder2.setRetryImage((Drawable) null);
            genericDraweeHierarchyBuilder2.setRetryImageScaleType(this.LJIIJJI);
            genericDraweeHierarchyBuilder2.setFadeDuration(this.LJIIIIZZ);
            genericDraweeHierarchyBuilder2.setActualImageFocusPoint(null);
            genericDraweeHierarchyBuilder2.setActualImageColorFilter(null);
            genericDraweeHierarchyBuilder2.setActualImageScaleType(this.LJIILJJIL);
            genericDraweeHierarchyBuilder2.setBackground(null);
            genericDraweeHierarchyBuilder2.setOverlays(null);
            genericDraweeHierarchyBuilder2.setPressedStateOverlay(null);
            genericDraweeHierarchyBuilder2.setRoundingParams(this.LJIILL);
            this.LIZJ.setHierarchy(genericDraweeHierarchyBuilder2.build());
            ImageRequest[] imageRequestArrLIZIZ2 = LIZIZ(this.LJFF, this.LJI, this.LJII, this.LIZLLL);
            if (imageRequestArrLIZIZ2 == null || imageRequestArrLIZIZ2.length == 0) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(false);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(this.LJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests(imageRequestArrLIZIZ2);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(this.LIZJ.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setRetainImageOnFailure(false);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setTapToRetryEnabled(false);
            this.LIZJ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
            this.LIZJ.onAttach();
        }
        hSImageView.setImageDrawable(this.LIZJ.getTopLevelDrawable());
    }

    public static ImageRequest[] LIZIZ(Uri uri, ImageModel imageModel, ResizeOptions resizeOptions, boolean z) {
        if (uri == null && (imageModel == null || Lists.isEmpty(imageModel.getUrls()))) {
            return new ImageRequest[0];
        }
        ArrayList arrayList = new ArrayList();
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
        if (imageModel != null && !Lists.isEmpty(imageModel.getUrls())) {
            for (String str : imageModel.getUrls()) {
                if (!StringUtils.isEmpty(str)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    if (resizeOptions != null) {
                        imageRequestBuilderNewBuilderWithSource2.setResizeOptions(resizeOptions);
                    }
                    if (z) {
                        ImageDecodeOptionsBuilder imageDecodeOptionsBuilderNewBuilder = ImageDecodeOptions.newBuilder();
                        imageDecodeOptionsBuilderNewBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
                        imageRequestBuilderNewBuilderWithSource2.setImageDecodeOptions(imageDecodeOptionsBuilderNewBuilder.build());
                    }
                    arrayList.add(imageRequestBuilderNewBuilderWithSource2.build());
                }
            }
        }
        if (arrayList.size() == 0) {
            return new ImageRequest[0];
        }
        return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
    }
}
