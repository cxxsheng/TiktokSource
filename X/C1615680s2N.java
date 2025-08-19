package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.fresco.TagCompat;
import com.bytedance.android.livesdk.config.InteractCustomDiskConfig;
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
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.ArrayList;

/* renamed from: X.0s2N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615680s2N {
    public final Context LIZ;
    public DraweeHolder<DraweeHierarchy> LIZJ;
    public Postprocessor LIZLLL;
    public ControllerListener LJ;
    public Uri LJFF;
    public IImageModel LJI;
    public ResizeOptions LJII;
    public String LJIIIIZZ;
    public ScalingUtils.ScaleType LJIIJJI;
    public final ScalingUtils.ScaleType LJIIL;
    public final ScalingUtils.ScaleType LJIILIIL;
    public final ScalingUtils.ScaleType LJIILJJIL;
    public ScalingUtils.ScaleType LJIILL;
    public RoundingParams LJIILLIIL;
    public boolean LJIIZILJ;
    public ViewOnAttachStateChangeListenerC1615690s2O LIZIZ = null;
    public int LJIIIZ = 300;
    public Drawable LJIIJ = null;

    public final void LJIIJ() {
        if (this.LJIILLIIL == null) {
            this.LJIILLIIL = new RoundingParams();
        }
        this.LJIILLIIL.setRoundAsCircle(true);
    }

    public final void LJII(String str) {
        this.LJFF = Uri.parse(str);
    }

    public static C1615680s2N LJIIJJI(Context context) {
        if (context != null) {
            return new C1615680s2N(context);
        }
        throw new IllegalArgumentException("appContext == null");
    }

    public final void LIZ(ImageView.ScaleType scaleType) {
        this.LJIILL = LIZIZ(scaleType, GenericDraweeHierarchyBuilder.DEFAULT_ACTUAL_IMAGE_SCALE_TYPE);
    }

    public final void LJIIIIZZ(int i) {
        this.LJIIJ = this.LIZ.getResources().getDrawable(i);
    }

    public final void LIZLLL(int i) {
        if (this.LJIILLIIL == null) {
            this.LJIILLIIL = new RoundingParams();
        }
        this.LJIILLIIL.setCornersRadius(i);
    }

    public final void LJI(int i) {
        this.LJFF = new Uri.Builder().scheme("res").path(String.valueOf(i)).build();
    }

    public C1615680s2N(Context context) {
        this.LIZ = context.getApplicationContext();
        ScalingUtils.ScaleType scaleType = GenericDraweeHierarchyBuilder.DEFAULT_SCALE_TYPE;
        this.LJIIJJI = scaleType;
        this.LJIIL = scaleType;
        this.LJIILIIL = scaleType;
        this.LJIILJJIL = scaleType;
        this.LJIILL = GenericDraweeHierarchyBuilder.DEFAULT_ACTUAL_IMAGE_SCALE_TYPE;
        this.LJIILLIIL = null;
        this.LJIIZILJ = false;
        this.LIZLLL = null;
        this.LJ = null;
        this.LIZJ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(ImageView imageView) {
        if (imageView == 0) {
            return;
        }
        if (this.LJFF == null && this.LJI == null) {
            return;
        }
        if (this.LIZJ == null) {
            Object objLIZ = TagCompat.LIZ(imageView, "DraweeHolder");
            if (objLIZ instanceof DraweeHolder) {
                this.LIZJ = (DraweeHolder) objLIZ;
            }
        }
        if (this.LJII == null && imageView.getMeasuredWidth() > 0 && imageView.getMeasuredHeight() > 0) {
            LJIIIZ(imageView.getMeasuredWidth(), imageView.getMeasuredHeight());
        }
        DraweeHolder<DraweeHierarchy> draweeHolder = this.LIZJ;
        if (draweeHolder == null) {
            this.LIZJ = DraweeHolder.create(null, imageView.getContext());
            if (this.LIZIZ == null) {
                this.LIZIZ = new ViewOnAttachStateChangeListenerC1615690s2O(this);
            }
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(imageView.getResources());
            genericDraweeHierarchyBuilder.setPlaceholderImage(this.LJIIJ);
            genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(this.LJIIJJI);
            genericDraweeHierarchyBuilder.setFailureImage((Drawable) null);
            genericDraweeHierarchyBuilder.setFailureImageScaleType(this.LJIILIIL);
            genericDraweeHierarchyBuilder.setProgressBarImage((Drawable) null);
            genericDraweeHierarchyBuilder.setProgressBarImageScaleType(this.LJIILJJIL);
            genericDraweeHierarchyBuilder.setRetryImage((Drawable) null);
            genericDraweeHierarchyBuilder.setRetryImageScaleType(this.LJIIL);
            genericDraweeHierarchyBuilder.setFadeDuration(this.LJIIIZ);
            genericDraweeHierarchyBuilder.setActualImageFocusPoint(null);
            genericDraweeHierarchyBuilder.setActualImageColorFilter(null);
            genericDraweeHierarchyBuilder.setActualImageScaleType(this.LJIILL);
            genericDraweeHierarchyBuilder.setBackground(null);
            genericDraweeHierarchyBuilder.setOverlays(null);
            genericDraweeHierarchyBuilder.setPressedStateOverlay(null);
            genericDraweeHierarchyBuilder.setRoundingParams(this.LJIILLIIL);
            this.LIZJ.setHierarchy(genericDraweeHierarchyBuilder.build());
            ImageRequest[] imageRequestArrLJ = LJ(this.LJFF, this.LJI, this.LJII, this.LIZLLL, this.LJIIIIZZ);
            if (imageRequestArrLJ != null && imageRequestArrLJ.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(this.LJIIZILJ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.LJ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LIZJ.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLJ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setRetainImageOnFailure(false);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setTapToRetryEnabled(false);
                if (!TextUtils.isEmpty(this.LJIIIIZZ)) {
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) this.LJIIIIZZ);
                } else {
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) "ttlive_fresco_loader");
                }
                this.LIZJ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                if (imageView instanceof InterfaceC1615700s2P) {
                    ((InterfaceC1615700s2P) imageView).LIZ();
                }
                if (imageView.isAttachedToWindow()) {
                    this.LIZIZ.onViewAttachedToWindow(imageView);
                }
                imageView.addOnAttachStateChangeListener(this.LIZIZ);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, this.LIZIZ);
                TagCompat.LIZIZ(imageView, "DraweeHolder", this.LIZJ);
            } else {
                return;
            }
        } else {
            draweeHolder.onDetach();
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder2 = new GenericDraweeHierarchyBuilder(imageView.getResources());
            genericDraweeHierarchyBuilder2.setPlaceholderImage(this.LJIIJ);
            genericDraweeHierarchyBuilder2.setPlaceholderImageScaleType(this.LJIIJJI);
            genericDraweeHierarchyBuilder2.setFailureImage((Drawable) null);
            genericDraweeHierarchyBuilder2.setFailureImageScaleType(this.LJIILIIL);
            genericDraweeHierarchyBuilder2.setProgressBarImage((Drawable) null);
            genericDraweeHierarchyBuilder2.setProgressBarImageScaleType(this.LJIILJJIL);
            genericDraweeHierarchyBuilder2.setRetryImage((Drawable) null);
            genericDraweeHierarchyBuilder2.setRetryImageScaleType(this.LJIIL);
            genericDraweeHierarchyBuilder2.setFadeDuration(this.LJIIIZ);
            genericDraweeHierarchyBuilder2.setActualImageFocusPoint(null);
            genericDraweeHierarchyBuilder2.setActualImageColorFilter(null);
            genericDraweeHierarchyBuilder2.setActualImageScaleType(this.LJIILL);
            genericDraweeHierarchyBuilder2.setBackground(null);
            genericDraweeHierarchyBuilder2.setOverlays(null);
            genericDraweeHierarchyBuilder2.setPressedStateOverlay(null);
            genericDraweeHierarchyBuilder2.setRoundingParams(this.LJIILLIIL);
            this.LIZJ.setHierarchy(genericDraweeHierarchyBuilder2.build());
            ImageRequest[] imageRequestArrLJ2 = LJ(this.LJFF, this.LJI, this.LJII, this.LIZLLL, this.LJIIIIZZ);
            if (imageRequestArrLJ2 == null || imageRequestArrLJ2.length == 0) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(this.LJIIZILJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(this.LJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests(imageRequestArrLJ2);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setOldController(this.LIZJ.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setRetainImageOnFailure(false);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setTapToRetryEnabled(false);
            if (!TextUtils.isEmpty(this.LJIIIIZZ)) {
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setCallerContext((Object) this.LJIIIIZZ);
            } else {
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setCallerContext((Object) "ttlive_fresco_loader");
            }
            this.LIZJ.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
            this.LIZJ.onAttach();
        }
        imageView.setImageDrawable(this.LIZJ.getTopLevelDrawable());
    }

    public final void LJIIIZ(int i, int i2) {
        this.LJII = new ResizeOptions(i, i2);
    }

    public static ScalingUtils.ScaleType LIZIZ(ImageView.ScaleType scaleType, ScalingUtils.ScaleType scaleType2) {
        switch (C846100X0z.LIZ[scaleType.ordinal()]) {
            case 1:
                return ScalingUtils.ScaleType.CENTER;
            case 2:
                return ScalingUtils.ScaleType.CENTER_CROP;
            case 3:
                return ScalingUtils.ScaleType.CENTER_INSIDE;
            case 4:
                return ScalingUtils.ScaleType.FIT_CENTER;
            case 5:
                return ScalingUtils.ScaleType.FIT_START;
            case 6:
                return ScalingUtils.ScaleType.FIT_END;
            case 7:
                return ScalingUtils.ScaleType.FIT_XY;
            case 8:
                return ScalingUtils.ScaleType.FOCUS_CROP;
            default:
                return scaleType2;
        }
    }

    public final void LIZJ(float f, float f2, float f3, float f4) {
        if (this.LJIILLIIL == null) {
            this.LJIILLIIL = new RoundingParams();
        }
        this.LJIILLIIL.setCornersRadii(f, f2, f3, f4);
    }

    public static ImageRequest[] LJ(Uri uri, IImageModel iImageModel, ResizeOptions resizeOptions, Postprocessor postprocessor, String str) {
        if (uri == null && (iImageModel == null || Lists.isEmpty(iImageModel.getUrls()))) {
            return new ImageRequest[0];
        }
        ArrayList arrayList = new ArrayList();
        if (uri != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            if (!TextUtils.isEmpty(str) && InteractCustomDiskConfig.LIZJ.getValue().booleanValue()) {
                imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                imageRequestBuilderNewBuilderWithSource.setCustomCacheName(str);
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            if (imageRequestBuild != null) {
                arrayList.add(imageRequestBuild);
            }
        }
        if (iImageModel != null && !Lists.isEmpty(iImageModel.getUrls())) {
            C1885700z3t c1885700z3t = new C1885700z3t();
            for (String str2 : iImageModel.getUrls()) {
                if (!StringUtils.isEmpty(str2)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource2 = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str2));
                    if (postprocessor != null) {
                        imageRequestBuilderNewBuilderWithSource2.setPostprocessor(postprocessor);
                    }
                    if (resizeOptions != null) {
                        imageRequestBuilderNewBuilderWithSource2.setResizeOptions(resizeOptions);
                    }
                    if (!TextUtils.isEmpty(str) && InteractCustomDiskConfig.LIZJ.getValue().booleanValue()) {
                        imageRequestBuilderNewBuilderWithSource2.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                        imageRequestBuilderNewBuilderWithSource2.setCustomCacheName(str);
                    }
                    c1885700z3t.LIZJ(imageRequestBuilderNewBuilderWithSource2);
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
