package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0amh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952480amh extends FrameLayout implements InterfaceC2341201Gdv {
    public InterfaceC2341091Gdk a;
    public final SmartImageView b;
    public final SmartImageView c;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d2d45;
    }

    public View getView() {
        return this;
    }

    public InterfaceC2341091Gdk getController() {
        return this.a;
    }

    public final SmartImageView getEcnivAnimated() {
        return this.b;
    }

    public final SmartImageView getIvStatic() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2341201Gdv
    public final void playAnimation() {
        AbstractC541900L6z abstractC541900L6zLIZ;
        Animatable animatable;
        InterfaceC2341091Gdk controller = getController();
        if (controller != null && (abstractC541900L6zLIZ = controller.LIZ()) != null) {
            int iLIZJ = C2321321Fmx.LIZJ(66);
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            if (layoutParams.width != iLIZJ) {
                layoutParams.width = iLIZJ;
                layoutParams.height = iLIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
            }
            final Function0 function0 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (C5820028p.LIZ()) {
                if (this.b.getController() == null) {
                    SmartImageView smartImageView = this.b;
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests((Object[]) abstractC541900L6zLIZ.LIZ());
                    final ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 489);
                    final AFLambdaS320S0000000_22 onEnd = AFLambdaS320S0000000_22.get$arr$(635);
                    Intrinsics.checkNotNullParameter(onEnd, "onEnd");
                    final Object[] objArr4 = objArr3 == true ? 1 : 0;
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0yla
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFailure(String str, Throwable th) {
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }

                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, final Animatable animatable2) {
                            if (animatable2 instanceof AnimatedDrawable2) {
                                C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
                                if (c2343681GhvLJFF != null && c2343681GhvLJFF.LJ() != 1) {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable2;
                                    animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                }
                                final Function0<Unit> function02 = aLambdaS853S0100000_22;
                                final Function0<Unit> function03 = onEnd;
                                final Function1<Integer, Unit> function1 = objArr4;
                                ((AnimatedDrawable2) animatable2).setAnimationListener(new BaseAnimationListener() { // from class: X.0Zsg
                                    public int a = -1;

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                        function02.invoke();
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                        function03.invoke();
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                                        if (!C5820028p.LIZ()) {
                                            if (i < this.a) {
                                                animatable2.stop();
                                            }
                                            this.a = i;
                                        }
                                        Function1<Integer, Unit> function12 = function1;
                                        if (function12 != null) {
                                            function12.invoke(Integer.valueOf(i));
                                        }
                                    }
                                });
                            }
                            if (animatable2 != null) {
                                animatable2.start();
                            }
                        }
                    });
                    smartImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    return;
                }
                DraweeController controller2 = this.b.getController();
                if (controller2 == null || (animatable = controller2.getAnimatable()) == null) {
                    return;
                }
                animatable.start();
                return;
            }
            SmartImageView smartImageView2 = this.b;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests((Object[]) abstractC541900L6zLIZ.LIZ());
            final ALambdaS853S0100000_22 aLambdaS853S0100000_222 = new ALambdaS853S0100000_22(this, 490);
            final ALambdaS853S0100000_22 aLambdaS853S0100000_223 = new ALambdaS853S0100000_22(this, 491);
            final Object[] objArr5 = objArr2 == true ? 1 : 0;
            final Object[] objArr6 = objArr == true ? 1 : 0;
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0yla
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    Function0<Unit> function02 = objArr5;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, final Animatable animatable2) {
                    if (animatable2 instanceof AnimatedDrawable2) {
                        C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
                        if (c2343681GhvLJFF != null && c2343681GhvLJFF.LJ() != 1) {
                            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable2;
                            animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                        }
                        final Function0<Unit> function02 = aLambdaS853S0100000_222;
                        final Function0<Unit> function03 = aLambdaS853S0100000_223;
                        final Function1<? super Integer, Unit> function1 = objArr6;
                        ((AnimatedDrawable2) animatable2).setAnimationListener(new BaseAnimationListener() { // from class: X.0Zsg
                            public int a = -1;

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                function02.invoke();
                            }

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                function03.invoke();
                            }

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                                if (!C5820028p.LIZ()) {
                                    if (i < this.a) {
                                        animatable2.stop();
                                    }
                                    this.a = i;
                                }
                                Function1<Integer, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(Integer.valueOf(i));
                                }
                            }
                        });
                    }
                    if (animatable2 != null) {
                        animatable2.start();
                    }
                }
            });
            smartImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
    }

    @Override // X.InterfaceC2341201Gdv
    public void setController(InterfaceC2341091Gdk interfaceC2341091Gdk) {
        this.a = interfaceC2341091Gdk;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.an.LiveLocalLifeAnchorAnimatedWebpWidget", "com_bytedance_locallife_live_anchor_LiveLocalLifeAnchorAnimatedWebpWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C952480amh(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.ecniv_animated)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kd5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.iv_static)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        smartImageView.getHierarchy().setFadeDuration(0);
        setClipChildren(false);
    }
}
