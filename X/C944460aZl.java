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
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944460aZl extends FrameLayout implements InterfaceC2341211Gdw {
    public Map<Integer, View> a;
    public InterfaceC2341101Gdl b;

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d2976;
    }

    public View getView() {
        return this;
    }

    public InterfaceC2341101Gdl getController() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2341211Gdw
    public final void playAnimation() {
        AbstractC535460KsX abstractC535460KsXLIZ;
        Animatable animatable;
        InterfaceC2341101Gdl controller = getController();
        if (controller != null && (abstractC535460KsXLIZ = controller.LIZ()) != null) {
            int iLIZJ = C1FZO.LIZJ(66);
            ViewGroup.LayoutParams layoutParams = LIZ(R.id.e09).getLayoutParams();
            if (layoutParams.width != iLIZJ) {
                layoutParams.width = iLIZJ;
                layoutParams.height = iLIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.e09), layoutParams);
            }
            final Function0 function0 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (C302400zb.LIZ()) {
                if (((DraweeView) LIZ(R.id.e09)).getController() == null) {
                    DraweeView draweeView = (DraweeView) LIZ(R.id.e09);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests((Object[]) abstractC535460KsXLIZ.LIZ());
                    final ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 752);
                    final AFLambdaS320S0000000_22 onEnd = AFLambdaS320S0000000_22.get$arr$(903);
                    Intrinsics.checkNotNullParameter(onEnd, "onEnd");
                    final Object[] objArr4 = objArr3 == true ? 1 : 0;
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0ylZ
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
                                C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                                if (c2343671Ghu != null && c2343671Ghu.LJ() != 1) {
                                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable2;
                                    animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                                }
                                final Function0<Unit> function02 = aLambdaS853S0100000_22;
                                final Function0<Unit> function03 = onEnd;
                                final Function1<Integer, Unit> function1 = objArr4;
                                ((AnimatedDrawable2) animatable2).setAnimationListener(new BaseAnimationListener() { // from class: X.0ZlW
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
                                        if (!C302400zb.LIZ()) {
                                            if (i < this.a) {
                                                ((AnimatedDrawable2) animatable2).stop();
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
                    draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    return;
                }
                DraweeController controller2 = ((DraweeView) LIZ(R.id.e09)).getController();
                if (controller2 == null || (animatable = controller2.getAnimatable()) == null) {
                    return;
                }
                animatable.start();
                return;
            }
            DraweeView draweeView2 = (DraweeView) LIZ(R.id.e09);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setFirstAvailableImageRequests((Object[]) abstractC535460KsXLIZ.LIZ());
            final ALambdaS853S0100000_22 aLambdaS853S0100000_222 = new ALambdaS853S0100000_22(this, 753);
            final ALambdaS853S0100000_22 aLambdaS853S0100000_223 = new ALambdaS853S0100000_22(this, 754);
            final Object[] objArr5 = objArr2 == true ? 1 : 0;
            final Object[] objArr6 = objArr == true ? 1 : 0;
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0ylZ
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
                        C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                        if (c2343671Ghu != null && c2343671Ghu.LJ() != 1) {
                            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable2;
                            animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(animatedDrawable2.getAnimationBackend()));
                        }
                        final Function0<Unit> function02 = aLambdaS853S0100000_222;
                        final Function0<Unit> function03 = aLambdaS853S0100000_223;
                        final Function1<? super Integer, Unit> function1 = objArr6;
                        ((AnimatedDrawable2) animatable2).setAnimationListener(new BaseAnimationListener() { // from class: X.0ZlW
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
                                if (!C302400zb.LIZ()) {
                                    if (i < this.a) {
                                        ((AnimatedDrawable2) animatable2).stop();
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
            draweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
    }

    @Override // X.InterfaceC2341211Gdw
    public void setController(InterfaceC2341101Gdl interfaceC2341101Gdl) {
        this.b = interfaceC2341101Gdl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C944460aZl(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        ((GenericDraweeHierarchy) ((DraweeView) LIZ(R.id.e09)).getHierarchy()).setFadeDuration(0);
        setClipChildren(false);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.an.LiveLocalLifeAnchorAnimatedWebpWidget", "com_ss_android_ugc_aweme_live_anchor_LiveLocalLifeAnchorAnimatedWebpWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
