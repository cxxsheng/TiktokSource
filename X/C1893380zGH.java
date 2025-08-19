package X;

import Y.ARunnableS373S0100000_37;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.image.ImageErrorCodeUtils;
import com.lynx.tasm.ui.image.fresco.LoopCountModifyingBackend;
import com.lynx.tasm.ui.image.fresco.LynxNetworkImageRequest;
import com.lynx.tasm.ui.image.helper.ByteDanceFrescoUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ttreader.tttext.lite.TTTextUtils;
import java.lang.ref.WeakReference;

/* renamed from: X.0zGH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893380zGH {
    public static final ResizeOptions LJIIJ = new ResizeOptions(1000, 1000);
    public int LIZ;
    public int LIZIZ;
    public LynxContext LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public Drawable LJFF;
    public DraweeHolder<GenericDraweeHierarchy> LJI;
    public C1893390zGI LJII;
    public PipelineDraweeControllerBuilder LJIIIIZZ;
    public ScalingUtils.ScaleType LJIIIZ;

    public C1893380zGH(final C1893600zGd c1893600zGd, final ScalingUtils.ScaleType scaleType, final LynxContext lynxContext, final String str, final boolean z) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: X.0zGG
            /* JADX WARN: Type inference failed for: r0v9, types: [X.0zGI] */
            @Override // java.lang.Runnable
            public final void run() {
                final C1893380zGH c1893380zGH = this.a;
                String str2 = str;
                LynxContext lynxContext2 = lynxContext;
                final C1893600zGd c1893600zGd2 = c1893600zGd;
                boolean z2 = z;
                ScalingUtils.ScaleType scaleType2 = scaleType;
                c1893380zGH.LJ = str2;
                c1893380zGH.LIZJ = lynxContext2;
                if (str2 != null) {
                    String strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(lynxContext2, str2);
                    c1893380zGH.LJ = strRedirectUrl;
                    Uri uri = Uri.parse(strRedirectUrl);
                    if (uri.getScheme() == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Image src should not be relative url : ");
                        sb.append(c1893380zGH.LJ);
                        LLog.e("Lynx", StringBuilderCache.release(sb));
                        return;
                    }
                    if (uri == Uri.EMPTY) {
                        return;
                    }
                    if (c1893600zGd2 != null) {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
                        if (z2) {
                            imageRequestBuilderNewBuilderWithSource.setResizeOptions(C1893380zGH.LJIIJ);
                        }
                        ByteDanceFrescoUtils.fixAnimationBug(imageRequestBuilderNewBuilderWithSource);
                        LynxNetworkImageRequest lynxNetworkImageRequestFromBuilderWithHeaders = LynxNetworkImageRequest.fromBuilderWithHeaders(imageRequestBuilderNewBuilderWithSource, null);
                        c1893380zGH.LJIIIIZZ = Fresco.newDraweeControllerBuilder();
                        c1893380zGH.LJIIIZ = scaleType2;
                        c1893380zGH.LJII = new BaseControllerListener() { // from class: X.0zGI
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFailure(String str3, Throwable th) {
                                String message;
                                super.onFailure(str3, th);
                                if (th == null) {
                                    message = "unknown";
                                } else {
                                    message = th.getMessage();
                                }
                                LynxError lynxError = new LynxError(ImageErrorCodeUtils.checkImageExceptionCategory(ImageErrorCodeUtils.checkImageException(th)), "Failed to load image: ", "", "error");
                                lynxError.setRootCause(message);
                                C1893380zGH c1893380zGH2 = c1893380zGH;
                                c1893380zGH2.LIZJ.reportResourceError(c1893380zGH2.LJ, "image", lynxError);
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                                MarkdownShadowNode markdownShadowNode;
                                MarkdownShadowNode markdownShadowNode2;
                                super.onFinalImageSet(str3, obj, animatable);
                                if (obj instanceof CloseableStaticBitmap) {
                                    CloseableReference<Bitmap> closeableReferenceCloneUnderlyingBitmapReference = ((CloseableStaticBitmap) obj).cloneUnderlyingBitmapReference();
                                    if (closeableReferenceCloneUnderlyingBitmapReference == null) {
                                        LynxError lynxError = new LynxError(30102, "Failed to load image，the reason is get null bitmap reference from response", "", "error");
                                        C1893380zGH c1893380zGH2 = c1893380zGH;
                                        c1893380zGH2.LIZJ.reportResourceError(c1893380zGH2.LJ, "image", lynxError);
                                        return;
                                    }
                                    if (closeableReferenceCloneUnderlyingBitmapReference.get() == null) {
                                        LynxError lynxError2 = new LynxError(30102, "Failed to load image，the reason is get null bitmap from response", "", "error");
                                        C1893380zGH c1893380zGH3 = c1893380zGH;
                                        c1893380zGH3.LIZJ.reportResourceError(c1893380zGH3.LJ, "image", lynxError2);
                                        return;
                                    }
                                    c1893380zGH.LIZ = (int) TTTextUtils.Dp2Px(r2.getWidth());
                                    c1893380zGH.LIZIZ = (int) TTTextUtils.Dp2Px(r2.getHeight());
                                    c1893380zGH.LIZLLL = true;
                                    WeakReference<MarkdownShadowNode> weakReference = c1893600zGd2.b;
                                    if (weakReference != null && (markdownShadowNode2 = weakReference.get()) != null) {
                                        markdownShadowNode2.LIZ(new ARunnableS373S0100000_37(markdownShadowNode2, 17));
                                        return;
                                    }
                                    return;
                                }
                                if (animatable instanceof AnimatedDrawable2) {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                    c1893380zGH.LIZ = (int) TTTextUtils.Dp2Px(animatedDrawable2.getIntrinsicWidth());
                                    c1893380zGH.LIZIZ = (int) TTTextUtils.Dp2Px(animatedDrawable2.getIntrinsicHeight());
                                    animatedDrawable2.setAnimationBackend(new LoopCountModifyingBackend(animatedDrawable2.getAnimationBackend(), 0));
                                    ByteDanceFrescoUtils.fixSlowBug(animatedDrawable2);
                                    c1893380zGH.LIZLLL = true;
                                    WeakReference<MarkdownShadowNode> weakReference2 = c1893600zGd2.b;
                                    if (weakReference2 != null && (markdownShadowNode = weakReference2.get()) != null) {
                                        markdownShadowNode.LIZ(new ARunnableS373S0100000_37(markdownShadowNode, 17));
                                    }
                                }
                            }
                        };
                        c1893380zGH.LJI = new DraweeHolder<>(GenericDraweeHierarchyBuilder.newInstance(c1893380zGH.LIZJ.getResources()).build());
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = c1893380zGH.LJIIIIZZ;
                        pipelineDraweeControllerBuilder.reset();
                        pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
                        pipelineDraweeControllerBuilder.setOldController(c1893380zGH.LJI.getController());
                        pipelineDraweeControllerBuilder.setCallerContext(lynxContext2.getFrescoCallerContext());
                        pipelineDraweeControllerBuilder.setImageRequest(lynxNetworkImageRequestFromBuilderWithHeaders);
                        pipelineDraweeControllerBuilder.setControllerListener(c1893380zGH.LJII);
                        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                        c1893380zGH.getClass();
                        c1893380zGH.LJI.setController(abstractDraweeControllerBuild);
                        c1893380zGH.LJIIIIZZ.reset();
                        c1893380zGH.LJFF = c1893380zGH.LJI.getTopLevelDrawable();
                    }
                    Drawable drawable = c1893380zGH.LJFF;
                    if (drawable == null) {
                        return;
                    }
                    drawable.setCallback(c1893600zGd2);
                    ((GenericDraweeHierarchy) c1893380zGH.LJI.getHierarchy()).setActualImageScaleType(c1893380zGH.LJIIIZ);
                    c1893380zGH.LJFF.draw(new Canvas());
                }
            }
        });
    }
}
