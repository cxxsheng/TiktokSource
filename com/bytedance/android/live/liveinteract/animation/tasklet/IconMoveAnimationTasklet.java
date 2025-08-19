package com.bytedance.android.live.liveinteract.animation.tasklet;

import X.AbstractC1895050zIy;
import X.AbstractC1895190zJC;
import X.C0Q6W;
import X.C1889550zA6;
import X.C1891980zE1;
import X.C671890QGy;
import X.InterfaceC1883490z0K;
import X.InterfaceC1885200z35;
import X.InterfaceC1891990zE2;
import X.InterfaceC1895210zJE;
import X.RunnableC1883410z0C;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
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
import com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS61S0100100_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class IconMoveAnimationTasklet extends AbstractC1895190zJC {
    public final AbstractC1895050zIy LIZJ;
    public final InterfaceC1891990zE2 LIZLLL;
    public final InterfaceC1883490z0K LJ;
    public final Map<String, Integer> LJFF;
    public final int LJI;
    public final Function2<InterfaceC1895210zJE, Boolean, Unit> LJII;
    public final List<String> LJIIIIZZ;
    public final List<HSImageView> LJIIIZ;
    public final AnimatorSet LJIIJ;
    public final Set<Animatable> LJIIJJI;
    public final Set<Animatable> LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public ImageRequest LJIILLIIL;

    public final void LIZIZ() {
        CountingMemoryCache<CacheKey, CloseableImage> countingMemoryCache;
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = this.LJII;
        if (function2 != null) {
            function2.invoke(this, Boolean.FALSE);
        }
        this.LIZJ.LJII();
        stop();
        if (C0Q6W.LJJIJLIJ() && (countingMemoryCache = C1889550zA6.LIZ) != null) {
            countingMemoryCache.removeAll(new InterfaceC1885200z35() { // from class: X.0yzz
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    Uri sourceUri;
                    String string;
                    String string2;
                    CacheKey cacheKey = (CacheKey) obj;
                    ImageRequest imageRequest = this.LIZ.LJIILLIIL;
                    if (imageRequest != null && (sourceUri = imageRequest.getSourceUri()) != null && (string = sourceUri.toString()) != null && (string2 = Integer.valueOf(string.hashCode()).toString()) != null && !TextUtils.isEmpty(string2) && StringsKt__StringsKt.indexOf$default((CharSequence) cacheKey.toString(), string2, 0, false, 6, (Object) null) != -1) {
                        return true;
                    }
                    return false;
                }
            });
        }
        this.LJIILL = true;
    }

    @Override // X.InterfaceC1895210zJE
    public final void stop() {
        Animatable animatable;
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            DraweeController controller = ((DraweeView) it.next()).getController();
            if (controller != null && (animatable = controller.getAnimatable()) != null) {
                animatable.stop();
            }
        }
        this.LJIIJ.end();
        this.LJIIJ.removeAllListeners();
        ArrayList<Animator> childAnimations = this.LJIIJ.getChildAnimations();
        Intrinsics.checkNotNullExpressionValue(childAnimations, "getChildAnimations(...)");
        Iterator<Animator> it2 = childAnimations.iterator();
        while (it2.hasNext()) {
            Animator next = it2.next();
            if (next instanceof ValueAnimator) {
                ValueAnimator valueAnimator = (ValueAnimator) next;
                valueAnimator.removeAllListeners();
                valueAnimator.removeAllUpdateListeners();
            }
        }
        Iterator it3 = ((ArrayList) this.LJIIIZ).iterator();
        while (it3.hasNext()) {
            ((DraweeView) it3.next()).setController(null);
        }
        FrameLayout frameLayoutI4 = this.LIZLLL.I4();
        TimonTransmit.android_view_View_post(frameLayoutI4, new RunnableC1883410z0C(this, frameLayoutI4));
        this.LJIILIIL = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.tasklet.IconMoveAnimationTasklet.LIZLLL():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // X.InterfaceC1895210zJE
    public final void start() {
        ImageRequest imageRequest;
        ImageRequest imageRequest2;
        ((ArrayList) this.LJIIIIZZ).clear();
        ((ArrayList) this.LJIIIIZZ).addAll(this.LIZ.LIZLLL.LIZIZ);
        int i = 1;
        if (!(!((ArrayList) this.LJIIIIZZ).isEmpty())) {
            ALogger.e("InteractAnimation.IconMoveAnimationTasklet", "start#resource parse failed.");
            return;
        }
        this.LJIILIIL = true;
        ((ArrayList) this.LJIIIZ).clear();
        FrameLayout frameLayoutI4 = this.LIZLLL.I4();
        int size = ((ArrayList) this.LJIIIIZZ).size();
        ?? r1 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            HSImageView hSImageViewLIZ = this.LJ.LIZ();
            frameLayoutI4.addView(hSImageViewLIZ);
            LIZJ(hSImageViewLIZ, this.LJI);
            ((ArrayList) this.LJIIIZ).add(hSImageViewLIZ);
        }
        final ALambdaS61S0100100_37 aLambdaS61S0100100_37 = new ALambdaS61S0100100_37(SystemClock.uptimeMillis(), this, 1);
        if (!((ArrayList) this.LJIIIZ).isEmpty() && ((ArrayList) this.LJIIIZ).size() == ((ArrayList) this.LJIIIIZZ).size()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            int size2 = ((ArrayList) this.LJIIIIZZ).size();
            int i3 = 0;
            while (i3 < size2) {
                final HSImageView hSImageView = (HSImageView) ((ArrayList) this.LJIIIZ).get(i3);
                List<IImageModel> resources = this.LIZIZ.getResources();
                if (resources != null && resources.size() != 0) {
                    final FrameLayout frameLayoutI42 = this.LIZLLL.I4();
                    UtilityKotlinExtentionsKt.LJIL(hSImageView);
                    ImageRequest[] imageRequestArrLIZIZ = LiveImageUtils.LIZIZ(i, resources.get(r1));
                    Uri sourceUri = null;
                    if (this.LJIILLIIL == null) {
                        if (imageRequestArrLIZIZ != null) {
                            imageRequest2 = imageRequestArrLIZIZ[r1];
                        } else {
                            imageRequest2 = null;
                        }
                        this.LJIILLIIL = imageRequest2;
                    }
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(r1);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0z0E
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            Function1<Boolean, Unit> function1;
                            super.onFailure(str, th);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.LIZ);
                            sb.append(" load failed");
                            ALogger.d("InteractAnimation.IconMoveAnimationTasklet", StringBuilderCache.release(sb));
                            IconMoveAnimationTasklet iconMoveAnimationTasklet = this.LIZ;
                            FrameLayout frameLayout = frameLayoutI42;
                            HSImageView hSImageView2 = hSImageView;
                            iconMoveAnimationTasklet.getClass();
                            TimonTransmit.android_view_View_post(frameLayout, new RunnableC1883420z0D(hSImageView2, frameLayout, iconMoveAnimationTasklet));
                            Ref.IntRef intRef3 = intRef2;
                            boolean z = true;
                            int i4 = intRef3.element + 1;
                            intRef3.element = i4;
                            if (intRef.element + i4 >= ((ArrayList) this.LIZ.LJIIIIZZ).size() && (function1 = aLambdaS61S0100100_37) != null) {
                                if (intRef.element <= 0) {
                                    z = false;
                                }
                                function1.invoke(Boolean.valueOf(z));
                            }
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                            Function1<Boolean, Unit> function1;
                            super.onFinalImageSet(str, obj, animatable);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(this.LIZ);
                            sb.append(" load success");
                            ALogger.d("InteractAnimation.IconMoveAnimationTasklet", StringBuilderCache.release(sb));
                            if (animatable instanceof AnimatedDrawable2) {
                                final IconMoveAnimationTasklet iconMoveAnimationTasklet = this.LIZ;
                                final AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                final FrameLayout frameLayout = frameLayoutI42;
                                final HSImageView hSImageView2 = hSImageView;
                                iconMoveAnimationTasklet.getClass();
                                animatedDrawable2.setLoopCount(1);
                                FrescoHackExtKt.LIZIZ(animatedDrawable2);
                                animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0z0F
                                    public int a = -1;

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                        if (animatedDrawable22 != null) {
                                            final IconMoveAnimationTasklet iconMoveAnimationTasklet2 = iconMoveAnimationTasklet;
                                            HSImageView hSImageView3 = hSImageView2;
                                            if (iconMoveAnimationTasklet2.LJIIJJI.size() == 0 && iconMoveAnimationTasklet2.LJIIL.size() == 0) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("onAnimationStart#");
                                                sb2.append(iconMoveAnimationTasklet2.hashCode());
                                                ALogger.d("InteractAnimation.IconMoveAnimationTasklet", StringBuilderCache.release(sb2));
                                                Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = iconMoveAnimationTasklet2.LJII;
                                                if (function2 != null) {
                                                    function2.invoke(iconMoveAnimationTasklet2, Boolean.TRUE);
                                                }
                                                iconMoveAnimationTasklet2.LIZJ.LJIIIIZZ();
                                                TimonTransmit.android_view_View_postDelayed(hSImageView3, new Runnable() { // from class: X.0z0G
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        IconMoveAnimationTasklet iconMoveAnimationTasklet3 = iconMoveAnimationTasklet2;
                                                        if (!iconMoveAnimationTasklet3.LJIILL) {
                                                            iconMoveAnimationTasklet3.LIZIZ();
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("onAnimationStop#");
                                                            sb3.append(iconMoveAnimationTasklet2.hashCode());
                                                            sb3.append(" cause timeout.");
                                                            ALogger.d("InteractAnimation.IconMoveAnimationTasklet", StringBuilderCache.release(sb3));
                                                        }
                                                    }
                                                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                            }
                                            iconMoveAnimationTasklet2.LJIIL.add(animatedDrawable22);
                                        }
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                        IconMoveAnimationTasklet iconMoveAnimationTasklet2 = iconMoveAnimationTasklet;
                                        FrameLayout frameLayout2 = frameLayout;
                                        HSImageView hSImageView3 = hSImageView2;
                                        iconMoveAnimationTasklet2.getClass();
                                        TimonTransmit.android_view_View_post(frameLayout2, new RunnableC1883420z0D(hSImageView3, frameLayout2, iconMoveAnimationTasklet2));
                                        if (animatedDrawable22 != null) {
                                            IconMoveAnimationTasklet iconMoveAnimationTasklet3 = iconMoveAnimationTasklet;
                                            iconMoveAnimationTasklet3.LJIIL.remove(animatedDrawable22);
                                            iconMoveAnimationTasklet3.LJIIJJI.add(animatedDrawable22);
                                            if (iconMoveAnimationTasklet3.LJIIL.size() == 0 && iconMoveAnimationTasklet3.LJIIJJI.size() == ((ArrayList) iconMoveAnimationTasklet3.LJIIIIZZ).size()) {
                                                iconMoveAnimationTasklet3.LIZIZ();
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("onAnimationStop#");
                                                sb2.append(iconMoveAnimationTasklet3.hashCode());
                                                ALogger.d("InteractAnimation.IconMoveAnimationTasklet", StringBuilderCache.release(sb2));
                                            }
                                        }
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 drawable, int i4) {
                                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                                        if (i4 < this.a) {
                                            animatedDrawable2.stop();
                                        } else {
                                            this.a = i4;
                                        }
                                    }
                                });
                                Ref.IntRef intRef3 = intRef;
                                int i4 = intRef3.element + 1;
                                intRef3.element = i4;
                                if (i4 + intRef2.element >= ((ArrayList) this.LIZ.LJIIIIZZ).size() && (function1 = aLambdaS61S0100100_37) != null) {
                                    function1.invoke(Boolean.TRUE);
                                }
                            }
                        }
                    });
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    if (C0Q6W.LJJIJLIJ() && (abstractDraweeControllerBuild instanceof PipelineDraweeController)) {
                        PipelineDraweeController pipelineDraweeController = (PipelineDraweeController) abstractDraweeControllerBuild;
                        Context context = hSImageView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        if (imageRequestArrLIZIZ != null && (imageRequest = imageRequestArrLIZIZ[0]) != null) {
                            sourceUri = imageRequest.getSourceUri();
                        }
                        FrescoHackExtKt.LIZ(pipelineDraweeController, context, String.valueOf(sourceUri));
                    }
                    hSImageView.setController(abstractDraweeControllerBuild);
                }
                i3++;
                r1 = 0;
                i = 1;
            }
        }
        TimonTransmit.android_view_View_postDelayed(this.LIZLLL.I4(), new Runnable() { // from class: X.0z0O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IconMoveAnimationTasklet iconMoveAnimationTasklet = this.a;
                if (!iconMoveAnimationTasklet.LJIILJJIL) {
                    iconMoveAnimationTasklet.LIZLLL();
                    this.a.LJIILJJIL = true;
                }
            }
        }, 200L);
    }

    public final void LIZJ(HSImageView hSImageView, int i) {
        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
        layoutParams.width = (int) (this.LIZLLL.p7(i) * 0.83f);
        layoutParams.height = (int) (this.LIZLLL.p7(i) * 0.83f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconMoveAnimationTasklet(C671890QGy revenueData, AbstractC1895050zIy mTask, InterfaceC1891990zE2 mSeatInfoProvider, IInteractEmojiAnim animationData, C1891980zE1 mViewProvider, Map mDelayMap, Function2 function2) {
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
        this.LJIIJ = new AnimatorSet();
        this.LJIIJJI = new LinkedHashSet();
        this.LJIIL = new LinkedHashSet();
    }
}
