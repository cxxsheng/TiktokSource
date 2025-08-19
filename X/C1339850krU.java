package X;

import Y.AConsumerS115S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusServiceV2;
import com.ss.android.ugc.aweme.services.specialplus.PlusStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0krU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339850krU implements InterfaceC2248301CsT {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public RemoteImageView e;
    public int f;
    public int g;
    public View h;
    public ObjectAnimator i;
    public AnimatorSet j;
    public Animator k;
    public Animatable l;

    /* renamed from: m, reason: collision with root package name */
    public Animator f3229m;
    public Disposable n;
    public Animator o;
    public View p;
    public String q;

    @Override // X.InterfaceC2248301CsT
    public final boolean Td() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2248301CsT
    public final void onPause() {
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void onResume() {
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.resume();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean LJIIJ() {
        if (this.f == 2) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.i;
        if (objectAnimator2 != null) {
            objectAnimator2.end();
        }
        ObjectAnimator objectAnimator3 = this.i;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        this.i = null;
    }

    public final void LJII() {
        Animator animator = this.o;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.o;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.o = null;
        }
    }

    public final void LJIIIZ() {
        Animator animator = this.f3229m;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.f3229m;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.f3229m = null;
        }
    }

    public final void LJIIJJI() {
        Disposable disposable = this.n;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.n;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.n = null;
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final PlusStatus getSpecialPlusV2Status() {
        int i = this.f;
        if (i != 3) {
            if (i != 4) {
                return PlusStatus.NONE;
            }
            return PlusStatus.STATIC;
        }
        return PlusStatus.RANDOM;
    }

    public final void LIZLLL() {
        RemoteImageView remoteImageView = this.e;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(4);
        }
        RemoteImageView remoteImageView2 = this.e;
        if (remoteImageView2 != null) {
            remoteImageView2.setScaleX(1.0f);
        }
        RemoteImageView remoteImageView3 = this.e;
        if (remoteImageView3 != null) {
            remoteImageView3.setScaleY(1.0f);
        }
        RemoteImageView remoteImageView4 = this.e;
        if (remoteImageView4 != null) {
            remoteImageView4.setAlpha(1.0f);
        }
        View view = this.h;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.h;
        if (view2 != null) {
            view2.setScaleX(1.0f);
        }
        View view3 = this.h;
        if (view3 != null) {
            view3.setScaleY(1.0f);
        }
        View view4 = this.h;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJIIIIZZ() {
        boolean z;
        LJI();
        Animator animator = this.k;
        if (animator != null && animator.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Animator animator2 = this.k;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.k = null;
        }
        Animatable animatable = this.l;
        if (animatable != null && animatable.isRunning()) {
            Animatable animatable2 = this.l;
            if (animatable2 != null) {
                animatable2.stop();
            }
            this.l = null;
        }
        LJIIIZ();
        LJIIJJI();
        LJII();
        LIZLLL();
    }

    public final void LJFF() {
        RemoteImageView remoteImageView = this.e;
        View view = this.h;
        if (remoteImageView != null) {
            remoteImageView.setScaleX(0.0f);
            remoteImageView.setScaleY(0.0f);
        }
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        RemoteImageView remoteImageView2 = this.e;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(0);
        }
        LJ(this.e);
        LJ(this.h);
        AnimatorSet animatorSetLIZ = LIZ(this.e, this.h);
        this.j = animatorSetLIZ;
        if (animatorSetLIZ != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSetLIZ, new AnimatorListenerAdapter() { // from class: X.0krX
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ boolean b = false;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    final C1339850krU c1339850krU;
                    RemoteImageView remoteImageView3;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    C1339850krU c1339850krU2 = this.a;
                    RemoteImageView remoteImageView4 = c1339850krU2.e;
                    if (remoteImageView4 == null) {
                        c1339850krU2.getClass();
                    } else {
                        c1339850krU2.LJI();
                        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(remoteImageView4, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.1f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.1f, 1.0f));
                        c1339850krU2.i = objectAnimatorOfPropertyValuesHolder;
                        if (objectAnimatorOfPropertyValuesHolder != null) {
                            objectAnimatorOfPropertyValuesHolder.setInterpolator(new C1383480lzr());
                        }
                        ObjectAnimator objectAnimator = c1339850krU2.i;
                        if (objectAnimator != null) {
                            objectAnimator.setDuration(1500L);
                        }
                        ObjectAnimator objectAnimator2 = c1339850krU2.i;
                        if (objectAnimator2 != null) {
                            objectAnimator2.setRepeatCount(4);
                        }
                        ObjectAnimator objectAnimator3 = c1339850krU2.i;
                        if (objectAnimator3 != null) {
                            objectAnimator3.setRepeatMode(1);
                        }
                        ObjectAnimator objectAnimator4 = c1339850krU2.i;
                        if (objectAnimator4 != null) {
                            objectAnimator4.start();
                        }
                    }
                    if (this.b && (remoteImageView3 = (c1339850krU = this.a).e) != null) {
                        TimonTransmit.android_view_View_postDelayed(remoteImageView3, new Runnable() { // from class: X.0kra
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1339850krU.LJI();
                                c1339850krU.LJLLJ(true);
                                c1339850krU.f = 0;
                            }
                        }, 5000L);
                    }
                }
            });
        }
        AnimatorSet animatorSet = this.j;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void onDestroy() {
        AnimatorSet animatorSet = this.j;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.j;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.j = null;
        LJI();
        Animator animator = this.k;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.k;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.k = null;
        }
        Animatable animatable = this.l;
        if (animatable != null && animatable.isRunning()) {
            Animatable animatable2 = this.l;
            if (animatable2 != null) {
                animatable2.stop();
            }
            this.l = null;
        }
        LJIIIZ();
        LJIIJJI();
        LJII();
        LIZLLL();
    }

    public static void LJ(View view) {
        if (view != null) {
            view.setPivotX(view.getMeasuredWidth() / 2.0f);
            view.setPivotY(view.getMeasuredHeight() / 2.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0016 A[PHI: r1
      0x0016: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:7:0x0009, B:11:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2248301CsT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLL(boolean r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L6
            r4.f = r3
            return
        L6:
            int r2 = r4.g
            r1 = 1
            if (r2 == r1) goto L16
            r1 = 3
            if (r2 == r1) goto L14
            r0 = 4
            if (r2 == r0) goto L16
        L11:
            r4.f = r3
            return
        L14:
            r3 = 2
            goto L11
        L16:
            r3 = r1
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1339850krU.LJLLL(boolean):void");
    }

    public C1339850krU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()));
        String str = File.separator;
        sb.append(str);
        sb.append("superentrance");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str);
        sb2.append("plusicon.png");
        this.a = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(str);
        sb3.append("special_plus_icon.png");
        this.b = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append(str);
        sb4.append("special_plus_v2.gif");
        this.c = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        sb5.append(str);
        sb5.append("special_plus_v2_static.png");
        this.d = StringBuilderCache.release(sb5);
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJLLJ(boolean z) {
        if (this.f == 0) {
            return;
        }
        AnimatorSet animatorSet = this.j;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.j;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.j = null;
        LJI();
        View view = this.h;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0krb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = this.a.h;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
            });
        }
        if (z) {
            View view2 = this.h;
            RemoteImageView remoteImageView = this.e;
            if (view2 != null) {
                view2.setScaleX(0.0f);
                view2.setScaleY(0.0f);
            }
            if (remoteImageView != null) {
                remoteImageView.setScaleX(1.0f);
                remoteImageView.setScaleY(1.0f);
            }
            AnimatorSet animatorSetLIZ = LIZ(this.h, this.e);
            if (animatorSetLIZ != null) {
                animatorSetLIZ.start();
                return;
            }
            return;
        }
        View view3 = this.h;
        if (view3 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0krT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view4 = this.a.h;
                if (view4 != null) {
                    view4.setScaleX(1.0f);
                }
                View view5 = this.a.h;
                if (view5 != null) {
                    view5.setScaleY(1.0f);
                }
                RemoteImageView remoteImageView2 = this.a.e;
                if (remoteImageView2 != null) {
                    remoteImageView2.setVisibility(4);
                }
            }
        });
    }

    public static AnimatorSet LIZ(View view, View view2) {
        if (view != null && view2 != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new C1383480lzr());
            objectAnimatorOfPropertyValuesHolder.setDuration(300L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view2, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder2.setInterpolator(new C1383480lzr());
            objectAnimatorOfPropertyValuesHolder2.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfPropertyValuesHolder).with(objectAnimatorOfPropertyValuesHolder2);
            return animatorSet;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Object] */
    @Override // X.InterfaceC2248301CsT
    public final void LIZJ(int i, final String str, boolean z) {
        ISpecialPlusServiceV2 iSpecialPlusServiceV2SpecialPlusServiceV2;
        int i2 = this.f;
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
            this.g = i;
            if (i != 1) {
                if (i != 3) {
                    if (i == 4) {
                        View view = this.p;
                        if (view != null && view.getVisibility() == 0) {
                            this.f = 0;
                            this.g = 0;
                            return;
                        }
                        Uri uriFromFile = Uri.fromFile(new File(this.c));
                        Intrinsics.checkNotNull(uriFromFile);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = "";
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null && (iSpecialPlusServiceV2SpecialPlusServiceV2 = orNull.specialPlusServiceV2()) != null && iSpecialPlusServiceV2SpecialPlusServiceV2.forbidRandomSticker()) {
                            Pair<String, String> pairRecommendStickerImgPath = iSpecialPlusServiceV2SpecialPlusServiceV2.recommendStickerImgPath();
                            if (pairRecommendStickerImgPath.getFirst().length() > 0 && pairRecommendStickerImgPath.getSecond().length() > 0) {
                                iSpecialPlusServiceV2SpecialPlusServiceV2.setShowRecommendStickerId(pairRecommendStickerImgPath.getSecond());
                                this.q = pairRecommendStickerImgPath.getFirst();
                                objectRef.element = pairRecommendStickerImgPath.getSecond();
                            }
                        }
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(uriFromFile);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0krV
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                                if (animatable instanceof AnimatedDrawable2) {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                                    boolean z2 = true;
                                    animatedDrawable2.setAnimationBackend(new C1339930krc(animatedDrawable2.getAnimationBackend(), 1));
                                    final C1339850krU c1339850krU = this.LIZ;
                                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0krW
                                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                            ISpecialPlusServiceV2 iSpecialPlusServiceV2SpecialPlusServiceV22;
                                            String str3;
                                            final C1339850krU c1339850krU2 = c1339850krU;
                                            c1339850krU2.f = 4;
                                            c1339850krU2.LJIIIZ();
                                            String str4 = c1339850krU2.d;
                                            IExternalService orNull2 = IExternalService.Companion.getOrNull();
                                            if (orNull2 != null && (iSpecialPlusServiceV2SpecialPlusServiceV22 = orNull2.specialPlusServiceV2()) != null && iSpecialPlusServiceV2SpecialPlusServiceV22.forbidRandomSticker() && (str3 = c1339850krU2.q) != null && str3.length() != 0) {
                                                str4 = c1339850krU2.q;
                                                Intrinsics.checkNotNull(str4);
                                            }
                                            RemoteImageView remoteImageView = c1339850krU2.e;
                                            if (remoteImageView != null) {
                                                remoteImageView.setImageURI(Uri.fromFile(new File(str4)));
                                            }
                                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1339850krU2.e, "translationY", -100.0f, 0.0f);
                                            objectAnimatorOfFloat.setDuration(500L);
                                            objectAnimatorOfFloat.setInterpolator(new InterpolatorC958303i6(0.8f));
                                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0krY
                                                public DelegateAnimatorListener _d_p;

                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                public final void onAnimationEnd(Animator animation) {
                                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                                    C1339850krU c1339850krU3 = c1339850krU2;
                                                    c1339850krU3.f3229m = null;
                                                    c1339850krU3.LJIIJJI();
                                                    c1339850krU3.n = Observable.timer(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).specialPlusServiceV2().getStaticImageDuration(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(c1339850krU3, 599), 130), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(c1339850krU3, 600), 130));
                                                }
                                            });
                                            c1339850krU2.f3229m = objectAnimatorOfFloat;
                                            objectAnimatorOfFloat.start();
                                            c1339850krU.l = null;
                                        }
                                    });
                                    animatedDrawable2.start();
                                    ISpecialPlusServiceV2 iSpecialPlusServiceV2SpecialPlusServiceV22 = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).specialPlusServiceV2();
                                    iSpecialPlusServiceV2SpecialPlusServiceV22.setSpecialPlusShownV2(System.currentTimeMillis());
                                    this.LIZ.l = animatable;
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                                    String staticStickerId = objectRef.element;
                                    if (staticStickerId.length() == 0) {
                                        staticStickerId = iSpecialPlusServiceV2SpecialPlusServiceV22.getStaticStickerId();
                                    }
                                    eventMapBuilderNewBuilder.appendParam("prop_id", staticStickerId);
                                    if (objectRef.element.length() <= 0) {
                                        z2 = false;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("plus_from_server", Boolean.valueOf(z2));
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_animation_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.hometab.superentrance.SuperEntranceTab", "com.ss.android.ugc.aweme.tools.external.hometab.superentrance.SuperEntranceTab$startGifAnim$draweeController$1", "onFinalImageSet", "(Ljava/lang/String;Lcom/facebook/imagepipeline/image/ImageInfo;Landroid/graphics/drawable/Animatable;)V", "0");
                                }
                            }
                        });
                        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                        RemoteImageView remoteImageView = this.e;
                        if (remoteImageView != null) {
                            remoteImageView.setController(abstractDraweeControllerBuild);
                        }
                        RemoteImageView remoteImageView2 = this.e;
                        if (remoteImageView2 != null) {
                            remoteImageView2.setVisibility(0);
                        }
                        View view2 = this.h;
                        if (view2 == null) {
                            return;
                        }
                        this.k = C925203cl.LIZ(view2, false, 150L, 150L, null);
                        return;
                    }
                    return;
                }
                RemoteImageView remoteImageView3 = this.e;
                if (remoteImageView3 != null) {
                    remoteImageView3.setImageURI(Uri.fromFile(new File(this.b)));
                }
                LJFF();
                return;
            }
            RemoteImageView remoteImageView4 = this.e;
            if (remoteImageView4 != null) {
                remoteImageView4.setImageURI(Uri.fromFile(new File(this.a)));
            }
            LJFF();
        }
    }
}
