package com.bytedance.android.live.profit.fansclub.widget.entrance.mviview;

import X.AbstractC21084817Wh;
import X.AbstractC21106817bz;
import X.C1486800ogV;
import X.C15OF;
import X.C1621630sBy;
import X.C17AI;
import X.C17YR;
import X.C17YS;
import X.C17YT;
import X.C17ZB;
import X.C17ZE;
import X.C21068617Qb;
import X.C21089517Yc;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C917580ZsP;
import X.InterfaceC1479650oUy;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS130S0100000_43;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.SingleVipMVIView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SingleVipMVIView extends AbstractC21106817bz<C17ZE, C17ZB, AbstractC21084817Wh> {
    public final ViewGroup LJII;
    public final CompositeDisposable LJIIIIZZ;
    public final Interpolator LJIIIZ;
    public final Interpolator LJIIJ;
    public final Interpolator LJIIJJI;
    public AnimatorSet LJIIL;
    public final ArrayList<Animator> LJIILIIL;
    public final View LJIILJJIL;
    public final RelativeLayout LJIILL;
    public final HSImageView LJIILLIIL;
    public final HSImageView LJIIZILJ;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        LJIILL();
        this.LJIIIIZZ.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        boolean zLJIJ;
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILJJIL, new ViewOnClickListenerC1274604s1(new ALambdaS927S0100000_43(this, BuildConfig.VERSION_CODE), 1000L));
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ != null) {
            zLJIJ = entranceDataSourceLIZ.LJIJ();
        } else {
            zLJIJ = false;
        }
        View view = this.LJIILJJIL;
        if (zLJIJ) {
            i = R.string.__res_0x7f11a4f7;
        } else {
            i = R.string.__res_0x7f11a4f8;
        }
        LiveAccessibilityHelper.LIZIZ(view, C1621630sBy.LJJIII(i), true);
    }

    public final void LJIILL() {
        C917580ZsP.LIZ(this.LJIIZILJ);
        Iterator<Animator> it = this.LJIILIIL.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            next.removeAllListeners();
            if (next.isRunning()) {
                next.cancel();
            }
        }
        this.LJIILIIL.clear();
        this.LJIILL.setAlpha(1.0f);
        this.LJIILL.getBackground().setAlpha(255);
        this.LJIILLIIL.setScaleX(1.0f);
        this.LJIILLIIL.setScaleY(1.0f);
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<C17ZE> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(11);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof C17YR) {
            AnimatorSet animatorSetLIZJ = C15OF.LIZJ(this.LJIILLIIL, 1.0f, 0.9f);
            animatorSetLIZJ.setDuration(150L);
            animatorSetLIZJ.setInterpolator(this.LJIIIZ);
            AnimatorSet animatorSetLIZJ2 = C15OF.LIZJ(this.LJIILLIIL, 0.9f, 1.06f);
            animatorSetLIZJ2.setDuration(200L);
            animatorSetLIZJ2.setInterpolator(this.LJIIIZ);
            AnimatorSet animatorSetLIZJ3 = C15OF.LIZJ(this.LJIILLIIL, 1.06f, 1.0f);
            animatorSetLIZJ3.setDuration(150L);
            animatorSetLIZJ3.setInterpolator(this.LJIIIZ);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(animatorSetLIZJ, animatorSetLIZJ2, animatorSetLIZJ3);
            animatorSet.start();
            this.LJIILIIL.add(animatorSet);
            this.LJIIL = animatorSet;
            RxUtilKt.LIZIZ(Observable.timer(1300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 124), 104)), this.LJIIIIZZ);
        } else if (e instanceof C17YT) {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.LJIILL.getBackground(), "alpha", 255, 77, 255, 77, 255, 77, 255);
            objectAnimatorOfInt.setDuration(9000L);
            objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
            objectAnimatorOfInt.start();
            this.LJIILIIL.add(objectAnimatorOfInt);
        } else {
            if (!(e instanceof C17YS)) {
                return false;
            }
            this.LJIILL.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08724f));
            ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this.LJIILL.getBackground(), "alpha", 25, 255);
            objectAnimatorOfInt2.setDuration(750L);
            objectAnimatorOfInt2.start();
            this.LJIILIIL.add(objectAnimatorOfInt2);
        }
        return true;
    }

    public SingleVipMVIView(Context context, ViewGroup containerView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJII = containerView;
        this.LJIIIIZZ = new CompositeDisposable();
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJIIIZ = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.26f, 0.44f, 0.48f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        this.LJIIJ = interpolatorCreate2;
        Interpolator interpolatorCreate3 = PathInterpolatorCompat.create(0.17f, 0.0f, 0.83f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate3, "create(...)");
        this.LJIIJJI = interpolatorCreate3;
        this.LJIILIIL = new ArrayList<>();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d41d2, containerView, true);
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ut_res_0x7f0ac7f0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIILL = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4ur_res_0x7f0ac7ee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILLIIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4us_res_0x7f0ac7ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIZILJ = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        int i;
        C17ZB state = (C17ZB) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<C17ZB, Boolean> show = state.getShow();
        Object objLIZ = c21111217ch.LIZJ.LIZ(show);
        int i2 = 8;
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(show);
            boolean zBooleanValue = ((Boolean) objLIZ).booleanValue();
            ViewGroup viewGroup = this.LJII;
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
        InterfaceC21118517ds<C17ZB, Integer> interfaceC21118517dsLIZJ = state.LIZJ();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(interfaceC21118517dsLIZJ);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21118517dsLIZJ);
            int iIntValue = ((Number) objLIZ2).intValue();
            HSImageView hSImageView = this.LJIILLIIL;
            hSImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
            if (iIntValue != 0) {
                ImageLoader.LIZIZ(hSImageView, iIntValue);
            }
        }
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) state.LIZJ.getValue(state, C17ZB.LJFF[2]);
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd);
            boolean zBooleanValue2 = ((Boolean) objLIZ3).booleanValue();
            HSImageView hSImageView2 = this.LJIILLIIL;
            if (zBooleanValue2) {
                i2 = 0;
            }
            hSImageView2.setVisibility(i2);
        }
        InterfaceC21118517ds<C17ZB, Integer> interfaceC21118517dsLIZIZ = state.LIZIZ();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(interfaceC21118517dsLIZIZ);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21118517dsLIZIZ);
            int iIntValue2 = ((Number) objLIZ4).intValue();
            if (iIntValue2 != 0) {
                this.LJIILL.setBackground(C1621630sBy.LJIIJJI(iIntValue2));
            }
        }
        InterfaceC21118517ds<C17ZB, EntranceAnimState> interfaceC21118517dsLIZ = state.LIZ();
        Object objLIZ5 = c21111217ch.LIZJ.LIZ(interfaceC21118517dsLIZ);
        if (objLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21118517dsLIZ);
            int i3 = C21089517Yc.LIZ[((EntranceAnimState) objLIZ5).ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        LJIILL();
                        return;
                    }
                    AnimatorSet animatorSetLIZJ = C15OF.LIZJ(this.LJIILLIIL, 0.4f, 1.04f);
                    animatorSetLIZJ.setDuration(250L);
                    animatorSetLIZJ.setInterpolator(this.LJIIJ);
                    AnimatorSet animatorSetLIZJ2 = C15OF.LIZJ(this.LJIILLIIL, 1.04f, 0.98f, 1.005f, 1.0f);
                    animatorSetLIZJ2.setDuration(450L);
                    animatorSetLIZJ2.setInterpolator(this.LJIIJJI);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJIILLIIL, "alpha", 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(100L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    C15OF.LIZIZ(animatorSet, new ALambdaS927S0100000_43(this, 123));
                    animatorSet.play(animatorSetLIZJ).with(objectAnimatorOfFloat).before(animatorSetLIZJ2);
                    animatorSet.start();
                    this.LJIILIIL.add(animatorSet);
                    return;
                }
                BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.17Yv
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                        this.LIZ.LJIIZILJ.setVisibility(8);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        if (animatable instanceof AnimatedDrawable2) {
                            final SingleVipMVIView singleVipMVIView = this.LIZ;
                            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.17Z1
                                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                    singleVipMVIView.LJIIZILJ.setVisibility(8);
                                }
                            });
                        }
                    }
                };
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(((C17AI) C1486800ogV.LIZ(C17AI.class)).hb("/revenue/entrance/ttlive_user_vip_activate_shining.webp"));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                HSImageView hSImageView3 = this.LJIIZILJ;
                hSImageView3.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                hSImageView3.setController(abstractDraweeControllerBuild);
                hSImageView3.setVisibility(0);
                AnimatorSet animatorSetLIZJ3 = C15OF.LIZJ(this.LJIILLIIL, 1.0f, 0.4f);
                animatorSetLIZJ3.setDuration(200L);
                animatorSetLIZJ3.setInterpolator(this.LJIIIZ);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJIILLIIL, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(50L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                C15OF.LIZIZ(animatorSet2, new ALambdaS927S0100000_43(this, 122));
                animatorSet2.playSequentially(animatorSetLIZJ3, objectAnimatorOfFloat2);
                animatorSet2.start();
                this.LJIILIIL.add(animatorSet2);
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(((C17AI) C1486800ogV.LIZ(C17AI.class)).hb("/revenue/entrance/ttlive_user_vip_follow_anim.webp"));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.17Yt
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    this.LIZ.LJIILJJIL(new C17YX());
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (animatable instanceof AnimatedDrawable2) {
                        final SingleVipMVIView singleVipMVIView = this.LIZ;
                        ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.17Yz
                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStop(AnimatedDrawable2 drawable) {
                                Intrinsics.checkNotNullParameter(drawable, "drawable");
                                singleVipMVIView.LJIILJJIL(new C17YX());
                            }
                        });
                    }
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild2, "build(...)");
            HSImageView hSImageView4 = this.LJIIZILJ;
            hSImageView4.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            hSImageView4.setController(abstractDraweeControllerBuild2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJIILL, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(300L);
            objectAnimatorOfFloat3.start();
            this.LJIILIIL.add(objectAnimatorOfFloat3);
        }
    }
}
