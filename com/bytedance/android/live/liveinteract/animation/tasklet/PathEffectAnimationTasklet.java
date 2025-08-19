package com.bytedance.android.live.liveinteract.animation.tasklet;

import X.AbstractC1895050zIy;
import X.AbstractC1895190zJC;
import X.C0Q6W;
import X.C0QHI;
import X.C1889550zA6;
import X.C1891940zDx;
import X.C1891980zE1;
import X.C2059107vG;
import X.C671870QGw;
import X.C671890QGy;
import X.InterfaceC1883490z0K;
import X.InterfaceC1885200z35;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import X.RunnableC1883470z0I;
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
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.animation.tasklet.PathEffectAnimationTasklet;
import com.bytedance.android.live.liveinteract.utils.EPointF;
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
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS61S0100100_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PathEffectAnimationTasklet extends AbstractC1895190zJC {
    public final AbstractC1895050zIy LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final InterfaceC1883490z0K LJ;
    public final Map<String, Integer> LJFF;
    public final int LJI;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJII;
    public final List<String> LJIIIIZZ;
    public final List<HSImageView> LJIIIZ;
    public EPointF LJIIJ;
    public final List<EPointF> LJIIJJI;
    public final List<IImageModel> LJIIL;
    public FrameLayout LJIILIIL;
    public final Set<Animatable> LJIILJJIL;
    public final Set<Animatable> LJIILL;
    public boolean LJIILLIIL;
    public ImageRequest LJIIZILJ;

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            ((DraweeView) it.next()).setController(null);
        }
        FrameLayout frameLayout = this.LJIILIIL;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new RunnableC1883470z0I(this));
        }
    }

    @Override // X.InterfaceC1895210zJE
    public final void start() {
        int iIntValue;
        FrameLayout frameLayoutI4;
        PointF pointF;
        float f;
        final FrameLayout frameLayout;
        long jIntValue;
        Integer num;
        ((ArrayList) this.LJIIIIZZ).clear();
        ((ArrayList) this.LJIIIIZZ).addAll(this.LIZ.LIZLLL.LIZIZ);
        DraweeController draweeController = null;
        int i = 0;
        char c = 1;
        if (((ArrayList) this.LJIIIIZZ).isEmpty()) {
            ALogger.e("InteractAnimation.PathEffectAnimationTasklet", "parseAnimationResourceData#toUserIds is empty");
        } else {
            C671870QGw c671870QGw = this.LIZ.LIZJ;
            if (c671870QGw != null && (num = c671870QGw.LJFF) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 5;
            }
            int level = this.LIZIZ.getLevel();
            C0QHI c0qhi = this.LIZ.LIZ;
            if (c0qhi != null) {
                frameLayoutI4 = c0qhi.LIZ();
            } else {
                frameLayoutI4 = null;
            }
            if (level < iIntValue || frameLayoutI4 == null) {
                frameLayoutI4 = this.LIZLLL.I4();
            }
            this.LJIILIIL = frameLayoutI4;
            if (frameLayoutI4 != null) {
                C671870QGw c671870QGw2 = this.LIZ.LIZJ;
                if (c671870QGw2 != null) {
                    pointF = c671870QGw2.LIZ;
                } else {
                    pointF = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayoutI4, new int[2]);
                C671870QGw c671870QGw3 = this.LIZ.LIZJ;
                if (c671870QGw3 != null) {
                    int i2 = c671870QGw3.LIZIZ;
                    int i3 = c671870QGw3.LIZJ;
                    float f2 = c671870QGw3.LIZLLL;
                    float f3 = c671870QGw3.LJ;
                    float y = (this.LIZIZ.getY() * 1.0f) / i3;
                    float x = (((this.LIZIZ.getX() * 1.0f) / i2) * f2) - r12[0];
                    float f4 = 0.0f;
                    if (pointF != null) {
                        f = pointF.x;
                    } else {
                        f = 0.0f;
                    }
                    float f5 = x + f;
                    float f6 = (y * f3) - r12[1];
                    if (pointF != null) {
                        f4 = pointF.y;
                    }
                    EPointF ePointF = new EPointF(f5, f6 + f4);
                    PointF pointF2 = this.LIZ.LIZLLL.LIZ;
                    if (pointF2 != null) {
                        ePointF = C1891940zDx.LIZIZ(pointF2);
                    }
                    int offsetStart = this.LIZIZ.getOffsetStart();
                    double d = 0.5f;
                    double d2 = 2;
                    float fRandom = ((float) ((Math.random() - d) * d2)) * UtilityKotlinExtentionsKt.LJIIJ(offsetStart);
                    float fRandom2 = ((float) ((Math.random() - d) * d2)) * UtilityKotlinExtentionsKt.LJIIJ(offsetStart);
                    ((PointF) ePointF).x += fRandom;
                    ((PointF) ePointF).y += fRandom2;
                    this.LJIIJ = ePointF;
                    int i4 = -1;
                    if (this.LJIILIIL != null) {
                        ((ArrayList) this.LJIIIZ).clear();
                        int level2 = this.LIZIZ.getLevel();
                        int size = ((ArrayList) this.LJIIIIZZ).size();
                        for (int i5 = 0; i5 < size; i5++) {
                            HSImageView hSImageViewLIZ = this.LJ.LIZ();
                            FrameLayout frameLayout2 = this.LJIILIIL;
                            Intrinsics.checkNotNull(frameLayout2);
                            int childCount = frameLayout2.getChildCount();
                            int i6 = 0;
                            while (true) {
                                if (i6 < childCount) {
                                    FrameLayout frameLayout3 = this.LJIILIIL;
                                    Intrinsics.checkNotNull(frameLayout3);
                                    Object tag = frameLayout3.getChildAt(i6).getTag();
                                    if (!(tag instanceof C2059107vG) || ((C2059107vG) tag).LIZ <= level2) {
                                        i6++;
                                    }
                                } else {
                                    i6 = -1;
                                    break;
                                }
                            }
                            FrameLayout frameLayout4 = this.LJIILIIL;
                            Intrinsics.checkNotNull(frameLayout4);
                            frameLayout4.addView(hSImageViewLIZ, i6);
                            ((ArrayList) this.LJIIIZ).add(hSImageViewLIZ);
                        }
                    }
                    new ALambdaS61S0100100_37(SystemClock.uptimeMillis(), this, 2);
                    if (this.LJIIJ != null && (frameLayout = this.LJIILIIL) != null && !((ArrayList) this.LJIIIZ).isEmpty() && ((ArrayList) this.LJIIIZ).size() == ((ArrayList) this.LJIIIIZZ).size()) {
                        int[] iArr = new int[2];
                        FrameLayout frameLayout5 = this.LJIILIIL;
                        if (frameLayout5 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(frameLayout5, iArr);
                        }
                        int size2 = ((ArrayList) this.LJIIIIZZ).size();
                        int i7 = 0;
                        while (i7 < size2) {
                            String str = (String) ((ArrayList) this.LJIIIIZZ).get(i7);
                            final EPointF ePointFUd = this.LIZLLL.Ud(str);
                            if (ePointFUd != null) {
                                ((PointF) ePointFUd).x -= iArr[i];
                                ((PointF) ePointFUd).y -= iArr[c];
                                ((ArrayList) this.LJIIJJI).add(ePointFUd);
                                EPointF ePointF2 = this.LJIIJ;
                                Intrinsics.checkNotNull(ePointF2);
                                float f7 = ((PointF) ePointF2).x - ((PointF) ePointFUd).x;
                                float f8 = ((PointF) ePointF2).y - ((PointF) ePointFUd).y;
                                float fSqrt = (float) Math.sqrt((f7 * f7) + (f8 * f8));
                                float fP7 = this.LIZLLL.p7(this.LJI);
                                List<IImageModel> resources = this.LIZIZ.getResources();
                                IImageModel iImageModel = resources.get(i);
                                float f9 = Float.MAX_VALUE;
                                for (IImageModel iImageModel2 : resources) {
                                    float height = ((fSqrt / iImageModel2.getHeight()) * iImageModel2.getWidth()) - fP7;
                                    if (Math.abs(height) < Math.abs(f9)) {
                                        f9 = height;
                                        iImageModel = iImageModel2;
                                    }
                                }
                                if (iImageModel != null) {
                                    ((ArrayList) this.LJIIL).add(iImageModel);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("loadAnimationResources#select:");
                                    sb.append(iImageModel);
                                    sb.append(".width:");
                                    sb.append(iImageModel.getWidth());
                                    sb.append(",height:");
                                    sb.append(iImageModel.getHeight());
                                    ALogger.i("InteractAnimation.PathEffectAnimationTasklet", StringBuilderCache.release(sb));
                                    final HSImageView hSImageView = (HSImageView) ((ArrayList) this.LJIIIZ).get(i7);
                                    hSImageView.setController(draweeController);
                                    UtilityKotlinExtentionsKt.LJIL(hSImageView);
                                    ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(i4, iImageModel);
                                    if (imageRequestArrLIZIZ != null) {
                                        for (ImageRequest imageRequest : imageRequestArrLIZIZ) {
                                            CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache = C1889550zA6.LIZ;
                                            Fresco.getImagePipeline().prefetchToDiskCache(imageRequest, draweeController);
                                        }
                                    }
                                    Integer num2 = this.LJFF.get(str);
                                    if (num2 != null) {
                                        jIntValue = num2.intValue();
                                    } else {
                                        jIntValue = 0;
                                    }
                                    final IImageModel iImageModel3 = iImageModel;
                                    TimonTransmit.android_view_View_postDelayed(hSImageView, new Runnable() { // from class: X.0z41
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final PathEffectAnimationTasklet pathEffectAnimationTasklet = this.a;
                                            final IImageModel iImageModel4 = iImageModel3;
                                            final HSImageView hSImageView2 = hSImageView;
                                            final FrameLayout frameLayout6 = frameLayout;
                                            final EPointF ePointF3 = pathEffectAnimationTasklet.LJIIJ;
                                            final EPointF ePointF4 = ePointFUd;
                                            ImageRequest[] imageRequestArrLIZIZ2 = LiveImageUtils.LIZIZ(1, iImageModel4);
                                            if (imageRequestArrLIZIZ2 != null && imageRequestArrLIZIZ2.length != 0) {
                                                if (pathEffectAnimationTasklet.LJIIZILJ == null) {
                                                    pathEffectAnimationTasklet.LJIIZILJ = imageRequestArrLIZIZ2[0];
                                                }
                                                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ2);
                                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                                                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zDv
                                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                    public final void onFailure(String str2, Throwable th) {
                                                        super.onFailure(str2, th);
                                                        PathEffectAnimationTasklet pathEffectAnimationTasklet2 = pathEffectAnimationTasklet;
                                                        FrameLayout frameLayout7 = frameLayout6;
                                                        HSImageView hSImageView3 = hSImageView2;
                                                        pathEffectAnimationTasklet2.getClass();
                                                        TimonTransmit.android_view_View_post(frameLayout7, new RunnableC1883480z0J(hSImageView3, frameLayout7, pathEffectAnimationTasklet2));
                                                    }

                                                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                                                        if (animatable instanceof AnimatedDrawable2) {
                                                            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                                            FrescoHackExtKt.LIZIZ(animatedDrawable2);
                                                            final PathEffectAnimationTasklet pathEffectAnimationTasklet2 = pathEffectAnimationTasklet;
                                                            final HSImageView hSImageView3 = hSImageView2;
                                                            IImageModel iImageModel5 = iImageModel4;
                                                            EPointF ePointF5 = ePointF3;
                                                            EPointF ePointF6 = ePointF4;
                                                            pathEffectAnimationTasklet2.getClass();
                                                            if (ePointF5 != null && !C1891940zDx.LIZ(ePointF5) && ePointF6 != null && !C1891940zDx.LIZ(ePointF6)) {
                                                                UtilityKotlinExtentionsKt.LJIL(hSImageView3);
                                                                float fLIZ = C1892000zE3.LIZ(ePointF5, ePointF6);
                                                                float f10 = ((PointF) ePointF5).x;
                                                                float f11 = ((PointF) ePointF6).x;
                                                                float f12 = f10 - f11;
                                                                float f13 = ((PointF) ePointF5).y;
                                                                float f14 = ((PointF) ePointF6).y;
                                                                float f15 = f13 - f14;
                                                                float f16 = f10 + f11;
                                                                float f17 = 2;
                                                                float f18 = (f13 + f14) / f17;
                                                                int iSqrt = (int) Math.sqrt((f12 * f12) + (f15 * f15));
                                                                hSImageView3.setX((f16 / f17) - (r1 / 2));
                                                                hSImageView3.setY(f18 - (iSqrt / 2));
                                                                hSImageView3.setRotation(fLIZ);
                                                                ViewGroup.LayoutParams layoutParams = hSImageView3.getLayoutParams();
                                                                layoutParams.width = (int) ((iSqrt / iImageModel5.getHeight()) * iImageModel5.getWidth());
                                                                layoutParams.height = iSqrt;
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
                                                                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0z0L
                                                                    public int a = -1;

                                                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                                                        if (animatedDrawable22 != null) {
                                                                            final PathEffectAnimationTasklet pathEffectAnimationTasklet3 = pathEffectAnimationTasklet2;
                                                                            HSImageView hSImageView4 = hSImageView3;
                                                                            if (pathEffectAnimationTasklet3.LJIILJJIL.size() == 0 && pathEffectAnimationTasklet3.LJIILL.size() == 0) {
                                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                                sb2.append("onAnimationStart#");
                                                                                sb2.append(pathEffectAnimationTasklet3.hashCode());
                                                                                ALogger.d("InteractAnimation.PathEffectAnimationTasklet", StringBuilderCache.release(sb2));
                                                                                Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = pathEffectAnimationTasklet3.LJII;
                                                                                if (function2 != null) {
                                                                                    function2.invoke(pathEffectAnimationTasklet3, Boolean.TRUE);
                                                                                }
                                                                                pathEffectAnimationTasklet3.LIZJ.LJIIIIZZ();
                                                                                TimonTransmit.android_view_View_postDelayed(hSImageView4, new Runnable() { // from class: X.0z0M
                                                                                    public CallbackRunnable _d_p;

                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        PathEffectAnimationTasklet pathEffectAnimationTasklet4 = pathEffectAnimationTasklet3;
                                                                                        if (!pathEffectAnimationTasklet4.LJIILLIIL) {
                                                                                            pathEffectAnimationTasklet4.LIZIZ(pathEffectAnimationTasklet4.LJIIZILJ);
                                                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                                                            sb3.append("onAnimationStop#");
                                                                                            sb3.append(pathEffectAnimationTasklet3.hashCode());
                                                                                            sb3.append(" cause timeout.");
                                                                                            ALogger.d("InteractAnimation.PathEffectAnimationTasklet", StringBuilderCache.release(sb3));
                                                                                        }
                                                                                    }
                                                                                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                                                            }
                                                                            pathEffectAnimationTasklet3.LJIILL.add(animatedDrawable22);
                                                                        }
                                                                    }

                                                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                                                        PathEffectAnimationTasklet pathEffectAnimationTasklet3 = pathEffectAnimationTasklet2;
                                                                        FrameLayout frameLayout7 = pathEffectAnimationTasklet3.LJIILIIL;
                                                                        if (frameLayout7 != null) {
                                                                            TimonTransmit.android_view_View_post(frameLayout7, new RunnableC1883480z0J(hSImageView3, frameLayout7, pathEffectAnimationTasklet3));
                                                                        }
                                                                        if (animatedDrawable22 != null) {
                                                                            PathEffectAnimationTasklet pathEffectAnimationTasklet4 = pathEffectAnimationTasklet2;
                                                                            pathEffectAnimationTasklet4.LJIILL.remove(animatedDrawable22);
                                                                            pathEffectAnimationTasklet4.LJIILJJIL.add(animatedDrawable22);
                                                                            if (pathEffectAnimationTasklet4.LJIILL.size() == 0 && pathEffectAnimationTasklet4.LJIILJJIL.size() == ((ArrayList) pathEffectAnimationTasklet4.LJIIIIZZ).size()) {
                                                                                pathEffectAnimationTasklet4.LIZIZ(pathEffectAnimationTasklet4.LJIIZILJ);
                                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                                sb2.append("onAnimationStop#");
                                                                                sb2.append(pathEffectAnimationTasklet4.hashCode());
                                                                                ALogger.d("InteractAnimation.PathEffectAnimationTasklet", StringBuilderCache.release(sb2));
                                                                            }
                                                                        }
                                                                    }

                                                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                                                    public final void onAnimationFrame(AnimatedDrawable2 drawable, int i8) {
                                                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                                                        if (i8 < this.a) {
                                                                            drawable.stop();
                                                                        } else {
                                                                            this.a = i8;
                                                                        }
                                                                    }
                                                                });
                                                                animatedDrawable2.start();
                                                            }
                                                        }
                                                    }
                                                });
                                                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                                                if (C0Q6W.LJJIJLIJ() && (abstractDraweeControllerBuild instanceof PipelineDraweeController)) {
                                                    Context context = hSImageView2.getContext();
                                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                                    String string = imageRequestArrLIZIZ2[0].getSourceUri().toString();
                                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                                    FrescoHackExtKt.LIZ((PipelineDraweeController) abstractDraweeControllerBuild, context, string);
                                                }
                                                hSImageView2.setController(abstractDraweeControllerBuild);
                                            }
                                        }
                                    }, jIntValue);
                                }
                            }
                            i7++;
                            draweeController = null;
                            i = 0;
                            c = 1;
                            i4 = -1;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        ALogger.e("InteractAnimation.PathEffectAnimationTasklet", "start#resource parse failed.");
    }

    public final void LIZIZ(final ImageRequest imageRequest) {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache;
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = this.LJII;
        if (function2 != null) {
            function2.invoke(this, Boolean.FALSE);
        }
        this.LIZJ.LJII();
        stop();
        if (C0Q6W.LJJIJLIJ() && (countingMemoryCache = C1889550zA6.LIZ) != null) {
            countingMemoryCache.removeAll(new InterfaceC1885200z35() { // from class: X.0yzy
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    Uri sourceUri;
                    String string;
                    String string2;
                    CacheKey cacheKey = (CacheKey) obj;
                    ImageRequest imageRequest2 = imageRequest;
                    if (imageRequest2 != null && (sourceUri = imageRequest2.getSourceUri()) != null && (string = sourceUri.toString()) != null && (string2 = Integer.valueOf(string.hashCode()).toString()) != null && !TextUtils.isEmpty(string2) && StringsKt__StringsKt.indexOf$default((CharSequence) cacheKey.toString(), string2, 0, false, 6, (Object) null) != -1) {
                        return true;
                    }
                    return false;
                }
            });
        }
        this.LJIILLIIL = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathEffectAnimationTasklet(C671890QGy revenueData, AbstractC1895050zIy mTask, InterfaceC1891990zE2 mSeatInfoProvider, IInteractEmojiAnim animationData, C1891980zE1 mViewProvider, Map mDelayMap, Function2 function2) {
        super(revenueData, animationData);
        Intrinsics.checkNotNullParameter(revenueData, "revenueData");
        Intrinsics.checkNotNullParameter(mTask, "mTask");
        Intrinsics.checkNotNullParameter(mSeatInfoProvider, "mSeatInfoProvider");
        Intrinsics.checkNotNullParameter(animationData, "animationData");
        Intrinsics.checkNotNullParameter(mViewProvider, "mViewProvider");
        Intrinsics.checkNotNullParameter(mDelayMap, "mDelayMap");
        this.LIZJ = mTask;
        this.LIZLLL = mSeatInfoProvider;
        this.LJ = mViewProvider;
        this.LJFF = mDelayMap;
        this.LJI = 1;
        this.LJII = function2;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILJJIL = new LinkedHashSet();
        this.LJIILL = new LinkedHashSet();
    }
}
