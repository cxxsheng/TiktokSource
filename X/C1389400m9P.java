package X;

import X.C1389420m9R;
import Y.ACListenerS16S0200000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0m9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389400m9P extends UIScene<C1389420m9R, C1265504qY> implements InterfaceC680210QfQ {
    public static final int f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, CameraPositionSearchWaitTime.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 164, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final ObjectContainer a;
    public ViewGroup b;
    public View c;
    public SmartImageView d;
    public volatile boolean e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        if (!getUiStates().getState().LIZJ) {
            this.e = true;
            getUiActions().LIZJ.invoke();
            View view = this.c;
            SmartImageView smartImageView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promptsBg");
                view = null;
            }
            ViewExtensionsKt.makeGone(view);
            SmartImageView smartImageView2 = this.d;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
            } else {
                smartImageView = smartImageView2;
            }
            ViewExtensionsKt.makeGone(smartImageView);
        }
    }

    public C1389400m9P(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.e = true;
    }

    public final void LLJJIJIIJIL(final boolean z) {
        float f2;
        float y;
        float f3;
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = new AccelerateDecelerateInterpolator();
        float f4 = 1.0f;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 1.0f;
            f4 = 0.0f;
        }
        int iLIZ = C427150GiE.LIZ(10.0d);
        int[] iArr = new int[2];
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createButton");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
        int i = iArr[1];
        SmartImageView smartImageView = this.d;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
            smartImageView = null;
        }
        int height = smartImageView.getHeight();
        if (z) {
            y = (i - height) - C427150GiE.LIZ(14.0d);
            f3 = iLIZ + y;
            SmartImageView smartImageView2 = this.d;
            if (smartImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
                smartImageView2 = null;
            }
            smartImageView2.setAlpha(0.0f);
            SmartImageView smartImageView3 = this.d;
            if (smartImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
                smartImageView3 = null;
            }
            smartImageView3.setY(f3);
            SmartImageView smartImageView4 = this.d;
            if (smartImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
                smartImageView4 = null;
            }
            ViewExtensionsKt.LJIIIIZZ(smartImageView4);
        } else {
            SmartImageView smartImageView5 = this.d;
            if (smartImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
                smartImageView5 = null;
            }
            y = smartImageView5.getY() + iLIZ;
            f3 = y - iLIZ;
        }
        SmartImageView smartImageView6 = this.d;
        if (smartImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
            smartImageView6 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(smartImageView6, "alpha", f2, f4);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(accelerateDecelerateInterpolator);
        SmartImageView smartImageView7 = this.d;
        if (smartImageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
            smartImageView7 = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(smartImageView7, "y", f3, y);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setInterpolator(accelerateDecelerateInterpolator);
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBg");
            view = null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", f2, f4);
        objectAnimatorOfFloat3.setDuration(200L);
        objectAnimatorOfFloat3.setInterpolator(accelerateDecelerateInterpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0m9Q
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.e = true;
                } else {
                    View view2 = this.c;
                    SmartImageView smartImageView8 = null;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("promptsBg");
                        view2 = null;
                    }
                    ViewExtensionsKt.makeGone(view2);
                    SmartImageView smartImageView9 = this.d;
                    if (smartImageView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
                    } else {
                        smartImageView8 = smartImageView9;
                    }
                    ViewExtensionsKt.makeGone(smartImageView8);
                }
                this.getUiActions().LIZJ.invoke();
            }
        });
        animatorSet.start();
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.yx_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.b = (ViewGroup) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.yx__res_0x7f0aa29a);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ImageView imageView = (ImageView) viewRequireViewById2;
        if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
            imageView.setImageResource(R.drawable.__res_0x7f0803c7);
        }
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.yx__res_0x7f0aa29b), "requireViewById(...)");
        View viewRequireViewById3 = requireViewById(R.id.u4l);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.c = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id.u4m);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewRequireViewById4;
        ConcurrentHashMap<AICreationRemoteImageHelper.AICreationRemoteImageInfo, String> concurrentHashMap = AICreationRemoteImageHelper.LIZ;
        LightenImageRequestBuilder lightenImageRequestBuilderLIZ = AICreationRemoteImageHelper.LIZ(AICreationRemoteImageHelper.AICreationRemoteImageInfo.FUSION_TOOLS_INSPIRE_PAGE_PROMPT_BUBBLE);
        lightenImageRequestBuilderLIZ.into(smartImageView);
        lightenImageRequestBuilderLIZ.display();
        this.d = smartImageView;
        ViewGroup viewGroup = this.b;
        SmartImageView smartImageView2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createButton");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS16S0200000_2(viewGroup, this, 1205));
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBg");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 1206));
        SmartImageView smartImageView3 = this.d;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBubble");
        } else {
            smartImageView2 = smartImageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS16S0200000_2(smartImageView2, this, 1207));
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireBottomAICreationEntranceScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1389420m9R) obj).LIZJ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS913S0100000_29(this, 1194));
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.inspire.InspireBottomAICreationEntranceScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1389420m9R) obj).LIZ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS913S0100000_29(this, 1195));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e42, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
