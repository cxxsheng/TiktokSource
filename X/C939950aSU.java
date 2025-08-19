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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939950aSU extends FrameLayout implements InterfaceC21553919Gs {
    public Map<Integer, View> a;
    public AbstractDraweeController b;
    public boolean c;
    public InterfaceC21553119Gk d;

    public View getView() {
        return this;
    }

    public InterfaceC21553119Gk getController() {
        return this.d;
    }

    @Override // X.InterfaceC21553919Gs
    public final void playAnimation() {
        AbstractC535440KsV abstractC535440KsVLIZ;
        InterfaceC21553119Gk controller = getController();
        if (controller != null && (abstractC535440KsVLIZ = controller.LIZ()) != null) {
            C21426618mT.LIZ("直播间小风车", "小风车播放旋转动画");
            if (!this.c) {
                this.c = true;
                int iLIZ = C672070QHq.LIZ(66);
                ViewGroup.LayoutParams layoutParams = LIZ(R.id.e09).getLayoutParams();
                if (layoutParams.width != iLIZ) {
                    layoutParams.width = iLIZ;
                    layoutParams.height = iLIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.e09), layoutParams);
                }
                if (this.b == null) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests((Object[]) abstractC535440KsVLIZ.LIZ());
                    final ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 765);
                    final ALambdaS853S0100000_22 aLambdaS853S0100000_222 = new ALambdaS853S0100000_22(this, 766);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0ZlM
                        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                        public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                            if (animatable instanceof AnimatedDrawable2) {
                                final Function0<Unit> function0 = aLambdaS853S0100000_22;
                                final Function0<Unit> function02 = aLambdaS853S0100000_222;
                                ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0ZlL
                                    public int a = -1;

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                                        function0.invoke();
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                                        function02.invoke();
                                    }

                                    @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                    public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                                        if (i < this.a) {
                                            ((AnimatedDrawable2) animatable).stop();
                                        }
                                        this.a = i;
                                    }
                                });
                            }
                            if (animatable != null) {
                                animatable.start();
                            }
                        }
                    });
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                    this.b = abstractDraweeControllerBuild;
                }
                DraweeView draweeView = (DraweeView) LIZ(R.id.e09);
                AbstractDraweeController abstractDraweeController = this.b;
                if (abstractDraweeController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ecnivAnimatedController");
                    abstractDraweeController = null;
                }
                draweeView.setController(abstractDraweeController);
            }
        }
    }

    @Override // X.InterfaceC21553919Gs
    public void setController(InterfaceC21553119Gk interfaceC21553119Gk) {
        this.d = interfaceC21553119Gk;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.tra75.CommercializeAnimatedWebpWidget", "com_ss_android_ugc_aweme_live_ad_transform_widget_CommercializeAnimatedWebpWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C939950aSU(Context context) {
        int i;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (C902860ZNh.LIZ()) {
            i = R.layout.__res_0x7f0d21ec;
        } else {
            i = R.layout.__res_0x7f0d21eb;
        }
        layoutInflaterFrom.inflate(i, this);
        ((GenericDraweeHierarchy) ((DraweeView) LIZ(R.id.e09)).getHierarchy()).setFadeDuration(0);
        setClipChildren(false);
        setContentDescription(context.getResources().getString(R.string.__res_0x7f1153df));
    }
}
