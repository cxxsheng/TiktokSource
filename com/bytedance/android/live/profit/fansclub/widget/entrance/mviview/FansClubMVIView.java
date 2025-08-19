package com.bytedance.android.live.profit.fansclub.widget.entrance.mviview;

import X.AbstractC21084817Wh;
import X.AbstractC21106817bz;
import X.C1486800ogV;
import X.C15OF;
import X.C1621630sBy;
import X.C17AI;
import X.C21068617Qb;
import X.C917580ZsP;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS130S0100000_43;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.FansClubMVIView;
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
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public abstract class FansClubMVIView<SUPER_STATE extends MVIState<SUPER_STATE>, STATE extends MVIState<STATE>> extends AbstractC21106817bz<SUPER_STATE, STATE, AbstractC21084817Wh> {
    public final ViewGroup LJII;
    public final CompositeDisposable LJIIIIZZ;
    public ObjectAnimator LJIIIZ;
    public AnimatorSet LJIIJ;
    public final View LJIIJJI;
    public final HSImageView LJIIL;
    public final RelativeLayout LJIILIIL;
    public final HSImageView LJIILJJIL;
    public final TextView LJIILL;

    public abstract String LJIILLIIL();

    public abstract boolean LJIIZILJ();

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        LJIILL();
        this.LJIIIIZZ.clear();
    }

    public final void LJIILL() {
        AnimatorSet animatorSet;
        ObjectAnimator objectAnimator;
        C917580ZsP.LIZ(this.LJIIL);
        ObjectAnimator objectAnimator2 = this.LJIIIZ;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.LJIIIZ) != null) {
            objectAnimator.cancel();
        }
        AnimatorSet animatorSet2 = this.LJIIJ;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.LJIIJ) != null) {
            animatorSet.cancel();
        }
        this.LJIILIIL.setAlpha(1.0f);
        this.LJIILJJIL.setScaleX(1.0f);
        this.LJIILJJIL.setScaleY(1.0f);
        this.LJIILJJIL.setVisibility(0);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIJJI, new ViewOnClickListenerC1274604s1(new ALambdaS927S0100000_43((FansClubMVIView) this, 115), 1000L));
        View view = this.LJIIJJI;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ != null && entranceDataSourceLIZ.LJIJ()) {
            if (LJIIZILJ()) {
                i = R.string.__res_0x7f11a129;
            } else {
                i = R.string.__res_0x7f1195b2;
            }
        } else if (LJIIZILJ()) {
            i = R.string.__res_0x7f11a120;
        } else {
            i = R.string.__res_0x7f1195b1;
        }
        LiveAccessibilityHelper.LIZIZ(view, C1621630sBy.LJJIII(i), true);
    }

    public final void LJIJI() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        AnimatorSet animatorSetLIZJ = C15OF.LIZJ(this.LJIILJJIL, 1.0f, 0.9f);
        animatorSetLIZJ.setDuration(150L);
        animatorSetLIZJ.setInterpolator(interpolatorCreate);
        AnimatorSet animatorSetLIZJ2 = C15OF.LIZJ(this.LJIILJJIL, 0.9f, 1.06f);
        animatorSetLIZJ2.setDuration(200L);
        animatorSetLIZJ2.setInterpolator(interpolatorCreate);
        AnimatorSet animatorSetLIZJ3 = C15OF.LIZJ(this.LJIILJJIL, 1.06f, 1.0f);
        animatorSetLIZJ3.setDuration(150L);
        animatorSetLIZJ3.setInterpolator(interpolatorCreate);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorSetLIZJ, animatorSetLIZJ2, animatorSetLIZJ3);
        animatorSet.start();
        this.LJIIJ = animatorSet;
        RxUtilKt.LIZIZ(Observable.timer(1300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43((FansClubMVIView) this, 116), 102)), this.LJIIIIZZ);
    }

    public final void LJIJ(String animPath) {
        Intrinsics.checkNotNullParameter(animPath, "animPath");
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(((C17AI) C1486800ogV.LIZ(C17AI.class)).hb(animPath));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        HSImageView hSImageView = this.LJIILJJIL;
        hSImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        hSImageView.setController(abstractDraweeControllerBuild);
    }

    public final void LJIJJ(boolean z) {
        final long jUptimeMillis = SystemClock.uptimeMillis();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(((C17AI) C1486800ogV.LIZ(C17AI.class)).hb(LJIILLIIL()));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.17Yq
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                String strLIZ;
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                Integer numValueOf = null;
                if (th != null) {
                    strLIZ = C284160AyB.LIZ(th);
                    numValueOf = Integer.valueOf(C21236917wy.LIZ(th));
                } else {
                    strLIZ = null;
                }
                JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(numValueOf, strLIZ, false);
                JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(Long.valueOf(jUptimeMillis2));
                JSONObject jSONObject = new JSONObject();
                C1640310sg6.LJIILL("ttilive_fans_show_anim_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObject);
                C1640310sg6.LJIILL("ttilive_fans_show_anim_status_error", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObject);
                this.LJIILJJIL(new C17YP());
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (animatable instanceof AnimatedDrawable2) {
                    C1640310sg6.LJIILL("ttilive_fans_show_anim_status_all", C1640310sg6.LJIIJ(null, null, true), C1640310sg6.LJIILIIL(Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis)), new JSONObject());
                    final FansClubMVIView<SUPER_STATE, STATE> fansClubMVIView = this;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.17Yw
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 drawable) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            fansClubMVIView.LJIILJJIL(new C17YP());
                        }
                    });
                }
            }
        });
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        HSImageView hSImageView = this.LJIIL;
        hSImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        hSImageView.setController(abstractDraweeControllerBuild);
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJIILIIL, "scaleX", 1.0f, 1.2f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJIILIIL, "scaleY", 1.0f, 1.3f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(300L);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setInterpolator(new Interpolator() { // from class: X.17Yp
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    return (f * f * (-2.0f)) + (2 * f);
                }
            });
            animatorSet.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJIILIIL, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(300L);
        objectAnimatorOfFloat3.start();
        this.LJIIIZ = objectAnimatorOfFloat3;
    }

    public FansClubMVIView(Context context, int i, ViewGroup containerView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJII = containerView;
        this.LJIIIIZZ = new CompositeDisposable();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, containerView, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h_r_res_0x7f0a397f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h_s_res_0x7f0a3980);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILIIL = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h_q_res_0x7f0a397e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIILJJIL = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h_w_res_0x7f0a3984);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIILL = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
