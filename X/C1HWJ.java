package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1HWJ, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HWJ {
    public final TextView LIZ;
    public final View LIZIZ;
    public final TextView LIZJ;
    public final SimpleDraweeView LIZLLL;
    public final ImageView LJ;
    public final TextView LJFF;
    public final View LJI;
    public final Interpolator LJII;
    public final List<ObjectAnimator> LJIIIIZZ;
    public boolean LJIIIZ;
    public final ObjectAnimator LJIIJ;
    public final ObjectAnimator LJIIJJI;
    public final ObjectAnimator LJIIL;
    public final ObjectAnimator LJIILIIL;
    public final ObjectAnimator LJIILJJIL;
    public final ObjectAnimator LJIILL;
    public final ObjectAnimator LJIILLIIL;
    public final ObjectAnimator LJIIZILJ;
    public final ObjectAnimator LJIJ;
    public final ObjectAnimator LJIJI;
    public final ObjectAnimator LJIJJ;
    public final ObjectAnimator LJIJJLI;
    public final AnimatorSet LJIL;
    public final AnimatorSet LJJ;
    public final AnimatorSet LJJI;
    public final AnimatorSet LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;

    public abstract void LIZJ();

    public void LIZ() {
        TimonTransmit.android_animation_Animator_addListener(this.LJIL, new AnimatorListenerAdapter() { // from class: X.1HWN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.LJFF.setVisibility(0);
                this.a.LJI.setVisibility(0);
                this.a.LJ.setVisibility(0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                final C1HWJ c1hwj = this.a;
                TimonTransmit.android_view_View_postDelayed(c1hwj.LJ, new Runnable() { // from class: X.1HWR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1HWJ c1hwj2 = c1hwj;
                        if (c1hwj2.LJJII) {
                            c1hwj2.LJIIL.start();
                        }
                    }
                }, 300L);
                final C1HWJ c1hwj2 = this.a;
                TimonTransmit.android_view_View_postDelayed(c1hwj2.LJ, new Runnable() { // from class: X.1HWS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1HWJ c1hwj3 = c1hwj2;
                        if (c1hwj3.LJJII) {
                            c1hwj3.LJJ.start();
                        }
                    }
                }, 2000L);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(this.LJJ, new AnimatorListenerAdapter() { // from class: X.1HWO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                final C1HWJ c1hwj = this.a;
                c1hwj.LJJIII = true;
                TimonTransmit.android_view_View_postDelayed(c1hwj.LJ, new Runnable() { // from class: X.1HWQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1HWJ c1hwj2 = c1hwj;
                        if (c1hwj2.LJJII && c1hwj2.LJJIII) {
                            c1hwj2.LJJIFFI.start();
                        }
                    }
                }, 5000L);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.LIZ.setVisibility(0);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(this.LJJI, new AnimatorListenerAdapter() { // from class: X.1HWP
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                final C1HWJ c1hwj = this.a;
                TimonTransmit.android_view_View_postDelayed(c1hwj.LJ, new Runnable() { // from class: X.1HWT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1HWJ c1hwj2 = c1hwj;
                        if (c1hwj2.LJJII) {
                            c1hwj2.LJJIFFI.start();
                        }
                    }
                }, 1300L);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.LIZJ.setVisibility(0);
                this.a.LIZIZ.setVisibility(0);
            }
        });
    }

    public void LIZIZ() {
        this.LJ.setAlpha(1.0f);
        this.LIZ.setAlpha(1.0f);
        this.LJFF.setAlpha(1.0f);
        this.LIZIZ.setAlpha(0.0f);
        this.LIZJ.setAlpha(1.0f);
        this.LIZLLL.setAlpha(1.0f);
        this.LJI.setScaleX(1.0f);
        this.LJ.setVisibility(4);
        this.LIZ.setVisibility(4);
        this.LJI.setVisibility(4);
        this.LJFF.setVisibility(4);
        this.LIZIZ.setVisibility(4);
        this.LIZJ.setVisibility(4);
        this.LIZLLL.setVisibility(4);
        this.LJJII = false;
        this.LJJIII = false;
    }

    public final void LIZLLL() {
        this.LJJIII = false;
        this.LJIILIIL.cancel();
        this.LJIIL.cancel();
        this.LJFF.setAlpha(0.0f);
        this.LJ.setAlpha(1.0f);
        this.LJJI.start();
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0O3d
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, final Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                super.onFinalImageSet(id, obj, animatable);
                if (animatable instanceof AnimatedDrawable2) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    final int frameCount = animatedDrawable2.getFrameCount();
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0O3c
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                            Intrinsics.checkNotNullParameter(drawable, "drawable");
                            super.onAnimationFrame(drawable, i);
                            if (i == frameCount - 1) {
                                ((AnimatedDrawable2) animatable).stop();
                            }
                        }
                    });
                }
            }
        };
        this.LIZLLL.setVisibility(0);
        SimpleDraweeView simpleDraweeView = this.LIZLLL;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_fast_invite_tick.webp");
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public C1HWJ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l76);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZ = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xz__res_0x7f0a9c9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kh9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LIZJ = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0h__res_0x7f0aacb5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LIZLLL = simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJ = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sjj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJFF = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kcf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJII = interpolatorCreate;
        ArrayList arrayList = new ArrayList();
        this.LJIIIIZZ = arrayList;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setInterpolator(interpolatorCreate);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        this.LJIIJ = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView3, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(400L);
        objectAnimatorOfFloat2.setInterpolator(interpolatorCreate);
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        this.LJIIJJI = objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.5f, 1.0f);
        objectAnimatorOfFloat3.setDuration(1600L);
        objectAnimatorOfFloat3.setRepeatCount(4);
        objectAnimatorOfFloat3.setInterpolator(interpolatorCreate);
        Intrinsics.checkNotNull(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        this.LJIIL = objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(textView3, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat4);
        arrayList.add(objectAnimatorOfFloat4);
        this.LJIILIIL = objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat5.setDuration(400L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat5);
        arrayList.add(objectAnimatorOfFloat5);
        this.LJIILJJIL = objectAnimatorOfFloat5;
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(textView2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat6.setDuration(400L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat6);
        arrayList.add(objectAnimatorOfFloat6);
        this.LJIILL = objectAnimatorOfFloat6;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat7.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat7);
        arrayList.add(objectAnimatorOfFloat7);
        this.LJIILLIIL = objectAnimatorOfFloat7;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 0.0f, 0.5f);
        objectAnimatorOfFloat8.setDuration(400L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat8);
        arrayList.add(objectAnimatorOfFloat8);
        this.LJIIZILJ = objectAnimatorOfFloat8;
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(simpleDraweeView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat9.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat9);
        arrayList.add(objectAnimatorOfFloat9);
        this.LJIJ = objectAnimatorOfFloat9;
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat10.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat10);
        arrayList.add(objectAnimatorOfFloat10);
        this.LJIJI = objectAnimatorOfFloat10;
        ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat11.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat11);
        arrayList.add(objectAnimatorOfFloat11);
        this.LJIJJ = objectAnimatorOfFloat11;
        ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 0.5f, 0.0f);
        objectAnimatorOfFloat12.setDuration(300L);
        Intrinsics.checkNotNull(objectAnimatorOfFloat12);
        arrayList.add(objectAnimatorOfFloat12);
        this.LJIJJLI = objectAnimatorOfFloat12;
        this.LJIL = new AnimatorSet();
        this.LJJ = new AnimatorSet();
        this.LJJI = new AnimatorSet();
        this.LJJIFFI = new AnimatorSet();
    }
}
