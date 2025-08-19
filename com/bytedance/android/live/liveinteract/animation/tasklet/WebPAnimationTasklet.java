package com.bytedance.android.live.liveinteract.animation.tasklet;

import X.AbstractC1895050zIy;
import X.AbstractC1895190zJC;
import X.C0Q6W;
import X.C0QHI;
import X.C1889550zA6;
import X.C1891980zE1;
import X.C2059107vG;
import X.C671870QGw;
import X.C671890QGy;
import X.InterfaceC1883490z0K;
import X.InterfaceC1885200z35;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import X.RunnableC1883400z0B;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.WebPAnimationTasklet;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.cache.common.CacheKey;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeController;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS61S0100100_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class WebPAnimationTasklet extends AbstractC1895190zJC {
    public final InterfaceC1891990zE2 LIZJ;
    public final InterfaceC1883490z0K LIZLLL;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJ;
    public HSImageView LJFF;
    public FrameLayout LJI;
    public C671870QGw LJII;
    public IImageModel LJIIIIZZ;
    public boolean LJIIIZ;
    public ImageRequest LJIIJ;

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        LIZJ();
        HSImageView hSImageView = this.LJFF;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            hSImageView = null;
        }
        TimonTransmit.android_view_View_post(hSImageView, new RunnableC1883400z0B(this));
    }

    public final void LIZIZ() {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache;
        if (this.LJIIIZ) {
            return;
        }
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = this.LJ;
        if (function2 != null) {
            function2.invoke(this, Boolean.FALSE);
        }
        stop();
        if (C0Q6W.LJJIJLIJ() && (countingMemoryCache = C1889550zA6.LIZ) != null) {
            countingMemoryCache.removeAll(new InterfaceC1885200z35() { // from class: X.0z00
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    Uri sourceUri;
                    String string;
                    String string2;
                    CacheKey cacheKey = (CacheKey) obj;
                    ImageRequest imageRequest = this.LIZ.LJIIJ;
                    if (imageRequest != null && (sourceUri = imageRequest.getSourceUri()) != null && (string = sourceUri.toString()) != null && (string2 = Integer.valueOf(string.hashCode()).toString()) != null && !TextUtils.isEmpty(string2) && StringsKt__StringsKt.indexOf$default((CharSequence) cacheKey.toString(), string2, 0, false, 6, (Object) null) != -1) {
                        return true;
                    }
                    return false;
                }
            });
        }
        this.LJIIIZ = true;
    }

    public final void LIZJ() {
        Animatable animatable;
        HSImageView hSImageView = this.LJFF;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            hSImageView = null;
        }
        DraweeController controller = hSImageView.getController();
        if (controller != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
        }
        HSImageView hSImageView2 = this.LJFF;
        if (hSImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
            hSImageView2 = null;
        }
        hSImageView2.setController(null);
    }

    @Override // X.InterfaceC1895210zJE
    public final void start() {
        IImageModel iImageModel;
        FrameLayout frameLayoutLIZ;
        int iIntValue;
        Uri sourceUri;
        ImageRequest imageRequest;
        ImageRequest imageRequest2;
        Integer num;
        C671870QGw c671870QGw = this.LIZ.LIZJ;
        if (c671870QGw != null) {
            this.LJII = c671870QGw;
            List<IImageModel> resources = this.LIZIZ.getResources();
            if (resources != null && !resources.isEmpty() && (iImageModel = resources.get(0)) != null && iImageModel.isValid()) {
                this.LJIIIIZZ = iImageModel;
                C0QHI c0qhi = this.LIZ.LIZ;
                if (c0qhi != null) {
                    frameLayoutLIZ = c0qhi.LIZ();
                } else {
                    frameLayoutLIZ = null;
                }
                FrameLayout frameLayoutI4 = this.LIZJ.I4();
                C671870QGw c671870QGw2 = this.LIZ.LIZJ;
                if (c671870QGw2 != null && (num = c671870QGw2.LJFF) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 5;
                }
                if (this.LIZIZ.getLevel() < iIntValue || frameLayoutLIZ == null) {
                    frameLayoutLIZ = frameLayoutI4;
                }
                this.LJI = frameLayoutLIZ;
                HSImageView hSImageViewLIZ = this.LIZLLL.LIZ();
                this.LJFF = hSImageViewLIZ;
                if (hSImageViewLIZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                    hSImageViewLIZ = null;
                }
                hSImageViewLIZ.setVisibility(8);
                int level = this.LIZIZ.getLevel();
                FrameLayout frameLayout = this.LJI;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAnimContainer");
                    frameLayout = null;
                }
                int childCount = frameLayout.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        FrameLayout frameLayout2 = this.LJI;
                        if (frameLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAnimContainer");
                            frameLayout2 = null;
                        }
                        Object tag = frameLayout2.getChildAt(i).getTag();
                        if ((tag instanceof C2059107vG) && ((C2059107vG) tag).LIZ > level) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                HSImageView hSImageView = this.LJFF;
                if (hSImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                    hSImageView = null;
                }
                hSImageView.setTag(new C2059107vG(level));
                FrameLayout frameLayout3 = this.LJI;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAnimContainer");
                    frameLayout3 = null;
                }
                HSImageView hSImageView2 = this.LJFF;
                if (hSImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                    hSImageView2 = null;
                }
                frameLayout3.addView(hSImageView2, i);
                HSImageView hSImageView3 = this.LJFF;
                if (hSImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                    hSImageView3 = null;
                }
                IInteractEmojiAnim iInteractEmojiAnim = this.LIZIZ;
                C671870QGw c671870QGw3 = this.LJII;
                if (c671870QGw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mMP4Info");
                    c671870QGw3 = null;
                }
                PointF pointF = c671870QGw3.LIZ;
                int i2 = c671870QGw3.LIZIZ;
                int i3 = c671870QGw3.LIZJ;
                double d = c671870QGw3.LIZLLL;
                double d2 = i2;
                double d3 = (d * 1.0d) / d2;
                double d4 = c671870QGw3.LJ;
                double d5 = i3;
                double d6 = (d4 * 1.0d) / d5;
                IImageModel iImageModel2 = this.LJIIIIZZ;
                if (iImageModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPImageModel");
                    iImageModel2 = null;
                }
                int width = iImageModel2.getWidth();
                IImageModel iImageModel3 = this.LJIIIIZZ;
                if (iImageModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPImageModel");
                    iImageModel3 = null;
                }
                double d7 = width * d3;
                double height = iImageModel3.getHeight() * d6;
                int x = iInteractEmojiAnim.getX();
                int y = iInteractEmojiAnim.getY();
                double d8 = ((x * 1.0d) / d2) * d;
                double d9 = ((y * 1.0d) / d5) * d4;
                int[] iArr = new int[2];
                FrameLayout frameLayout4 = this.LJI;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAnimContainer");
                    frameLayout4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayout4, iArr);
                float f = 2;
                hSImageView3.setX((((float) (d8 + pointF.x)) - (((float) d7) / f)) - iArr[0]);
                hSImageView3.setY((((float) (d9 + pointF.y)) - (((float) height) / f)) - iArr[1]);
                ViewGroup.LayoutParams layoutParams = hSImageView3.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2);
                }
                layoutParams.width = (int) d7;
                layoutParams.height = (int) height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
                final ALambdaS61S0100100_37 aLambdaS61S0100100_37 = new ALambdaS61S0100100_37(SystemClock.uptimeMillis(), this, 3);
                HSImageView hSImageView4 = this.LJFF;
                if (hSImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                    hSImageView4 = null;
                }
                hSImageView4.setVisibility(0);
                IImageModel iImageModel4 = this.LJIIIIZZ;
                if (iImageModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPImageModel");
                    iImageModel4 = null;
                }
                ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(1, iImageModel4);
                if (this.LJIIJ == null) {
                    if (imageRequestArrLIZIZ != null) {
                        imageRequest2 = imageRequestArrLIZIZ[0];
                    } else {
                        imageRequest2 = null;
                    }
                    this.LJIIJ = imageRequest2;
                }
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0z02
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                        super.onFailure(str, th);
                        Function1<Boolean, Unit> function1 = aLambdaS61S0100100_37;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                        WebPAnimationTasklet webPAnimationTasklet = this;
                        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = webPAnimationTasklet.LJ;
                        if (function2 != null) {
                            function2.invoke(webPAnimationTasklet, Boolean.FALSE);
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        super.onFinalImageSet(str, obj, animatable);
                        if (animatable instanceof AnimatedDrawable2) {
                            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                            FrescoHackExtKt.LIZIZ(animatedDrawable2);
                            final WebPAnimationTasklet webPAnimationTasklet = this;
                            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0z03
                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onAnimationStart#");
                                    sb.append(webPAnimationTasklet.hashCode());
                                    ALogger.d("InteractAnimation.WebPAnimationTasklet", StringBuilderCache.release(sb));
                                    WebPAnimationTasklet webPAnimationTasklet2 = webPAnimationTasklet;
                                    Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = webPAnimationTasklet2.LJ;
                                    if (function2 != null) {
                                        function2.invoke(webPAnimationTasklet2, Boolean.TRUE);
                                    }
                                    HSImageView hSImageView5 = webPAnimationTasklet.LJFF;
                                    if (hSImageView5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                                        hSImageView5 = null;
                                    }
                                    final WebPAnimationTasklet webPAnimationTasklet3 = webPAnimationTasklet;
                                    TimonTransmit.android_view_View_postDelayed(hSImageView5, new Runnable() { // from class: X.0z04
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            WebPAnimationTasklet webPAnimationTasklet4 = webPAnimationTasklet3;
                                            if (!webPAnimationTasklet4.LJIIIZ) {
                                                webPAnimationTasklet4.LIZIZ();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("onAnimationStop#");
                                                sb2.append(webPAnimationTasklet3.hashCode());
                                                sb2.append(" cause timeout.");
                                                ALogger.d("InteractAnimation.WebPAnimationTasklet", StringBuilderCache.release(sb2));
                                            }
                                        }
                                    }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                }

                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                    WebPAnimationTasklet webPAnimationTasklet2 = webPAnimationTasklet;
                                    Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = webPAnimationTasklet2.LJ;
                                    if (function2 != null) {
                                        function2.invoke(webPAnimationTasklet2, Boolean.FALSE);
                                    }
                                    webPAnimationTasklet.LIZIZ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onAnimationStop#");
                                    sb.append(webPAnimationTasklet.hashCode());
                                    ALogger.d("InteractAnimation.WebPAnimationTasklet", StringBuilderCache.release(sb));
                                }

                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                public final void onAnimationFrame(AnimatedDrawable2 drawable, int i4) {
                                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                                    if (i4 >= drawable.getFrameCount() - 1) {
                                        drawable.stop();
                                    }
                                }
                            });
                        }
                        Function1<Boolean, Unit> function1 = aLambdaS61S0100100_37;
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
                    }
                });
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                if (C0Q6W.LJJIJLIJ() && (abstractDraweeControllerBuild instanceof PipelineDraweeController)) {
                    PipelineDraweeController pipelineDraweeController = (PipelineDraweeController) abstractDraweeControllerBuild;
                    HSImageView hSImageView5 = this.LJFF;
                    if (hSImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                        hSImageView5 = null;
                    }
                    Context context = hSImageView5.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (imageRequestArrLIZIZ != null && (imageRequest = imageRequestArrLIZIZ[0]) != null) {
                        sourceUri = imageRequest.getSourceUri();
                    } else {
                        sourceUri = null;
                    }
                    FrescoHackExtKt.LIZ(pipelineDraweeController, context, String.valueOf(sourceUri));
                }
                HSImageView hSImageView6 = this.LJFF;
                if (hSImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mWebPView");
                    hSImageView6 = null;
                }
                hSImageView6.setController(abstractDraweeControllerBuild);
                return;
            }
        }
        ALogger.e("InteractAnimation.WebPAnimationTasklet", "start#resource parse failed.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebPAnimationTasklet(C671890QGy revenueData, AbstractC1895050zIy mTask, InterfaceC1891990zE2 mSeatInfoProvider, IInteractEmojiAnim animationData, C1891980zE1 mViewProvider, Function2 function2) {
        super(revenueData, animationData);
        Intrinsics.checkNotNullParameter(revenueData, "revenueData");
        Intrinsics.checkNotNullParameter(mTask, "mTask");
        Intrinsics.checkNotNullParameter(mSeatInfoProvider, "mSeatInfoProvider");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Intrinsics.checkNotNullParameter(mViewProvider, "mViewProvider");
        this.LIZJ = mSeatInfoProvider;
        this.LIZLLL = mViewProvider;
        this.LJ = function2;
    }
}
