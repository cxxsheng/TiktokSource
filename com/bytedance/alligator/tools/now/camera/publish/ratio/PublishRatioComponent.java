package com.bytedance.alligator.tools.now.camera.publish.ratio;

import X.C394900FTp;
import X.C505960Jm3;
import X.InterfaceC1772680w7b;
import Y.ACListenerS72S0100000_35;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.publish.ratio.PublishRatioComponent;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class PublishRatioComponent implements InterfaceC1772680w7b {
    public final Context LIZ;
    public final NowPublishViewModel LIZIZ;
    public final DuxImageView LIZJ;
    public final View LIZLLL;
    public final PinchImageView LJ;
    public final Function1<NowCameraRatio, Unit> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC1772680w7b
    public final void LIZ() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void onAttachedToWindow() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void onDetachedFromWindow() {
    }

    @Override // X.InterfaceC1772680w7b
    public final void hide() {
        DuxImageView duxImageView = this.LIZJ;
        if (duxImageView != null) {
            ViewExtensionsKt.makeGone(duxImageView);
        }
    }

    @Override // X.InterfaceC1772680w7b
    public final void LIZIZ(NowSourceType nowSourceType) {
        DuxImageView duxImageView = this.LIZJ;
        if (duxImageView != null) {
            ViewExtensionsKt.LJIIIIZZ(duxImageView);
        }
    }

    @Override // X.InterfaceC1772680w7b
    public final boolean LIZJ(NowSourceType nowSourceType) {
        return CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsJVMKt.listOf(NowSourceType.UploadPicture), nowSourceType);
    }

    public final void LJ(NowCameraRatio nowCameraRatio) {
        AccessibilityManager accessibilityManager;
        int i;
        int i2;
        DuxImageView duxImageView = this.LIZJ;
        if (duxImageView != null) {
            Context context = this.LIZ;
            if (nowCameraRatio == NowCameraRatio.One2One) {
                i2 = R.string.__res_0x7f112354;
            } else {
                i2 = R.string.__res_0x7f112356;
            }
            duxImageView.setContentDescription(context.getString(i2));
        }
        DuxImageView duxImageView2 = this.LIZJ;
        if (duxImageView2 != null) {
            duxImageView2.setImportantForAccessibility(1);
        }
        Object systemService = this.LIZ.getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled()) {
            DuxImageView duxImageView3 = this.LIZJ;
            if (duxImageView3 != null) {
                Context context2 = this.LIZ;
                if (nowCameraRatio == NowCameraRatio.One2One) {
                    i = R.string.__res_0x7f11237f;
                } else {
                    i = R.string.__res_0x7f11237c;
                }
                String string = context2.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                C394900FTp.LIZ(duxImageView3, string);
            }
            ThreadExtensionKt.LIZLLL(100L, new ALambdaS866S0100000_35(this, 45));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublishRatioComponent(Context context, NowPublishViewModel nowPublishViewModel, DuxImageView duxImageView, RoundedFrameLayout previewContainer, PinchImageView pinchView, Function1 switchRatio) {
        LifecycleOwner lifecycleOwner;
        LiveData liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewContainer, "previewContainer");
        Intrinsics.checkNotNullParameter(pinchView, "pinchView");
        Intrinsics.checkNotNullParameter(switchRatio, "switchRatio");
        this.LIZ = context;
        this.LIZIZ = nowPublishViewModel;
        this.LIZJ = duxImageView;
        this.LIZLLL = previewContainer;
        this.LJ = pinchView;
        this.LJFF = switchRatio;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 46));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 44));
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && nowPublishViewModel != null && (liveData = (LiveData) nowPublishViewModel.f5244m.getValue()) != null) {
            liveData.observe(lifecycleOwner, new C505960Jm3(new ALambdaS919S0100000_35(this, 43)));
        }
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS72S0100000_35(this, 6));
        }
    }

    public final Animator LIZLLL(final int i, final int i2, final int i3, final int i4, final int i5, final int i6, final int i7, final int i8) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 1.0f;
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = 1.0f;
        final Rect rect = new Rect(0, 0, 0, 0);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0w8C
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator an) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(an, "an");
                Object animatedValue = an.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                float f = i + ((i2 - r1) * fFloatValue);
                float f2 = i3 + ((i4 - r1) * fFloatValue);
                float f3 = i5 + ((i6 - r1) * fFloatValue);
                float f4 = i7 + ((i8 - r1) * fFloatValue);
                float f5 = floatRef.element;
                float f6 = f5 + ((floatRef2.element - f5) * fFloatValue);
                Rect rect2 = rect;
                int i9 = (int) f2;
                rect2.bottom = i9;
                int i10 = (int) f4;
                rect2.right = i10;
                this.LJ.LJIIL(rect2, f6);
                ViewGroup.LayoutParams layoutParams = this.LIZLLL.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    PublishRatioComponent publishRatioComponent = this;
                    marginLayoutParams.height = i9;
                    marginLayoutParams.width = i10;
                    marginLayoutParams.topMargin = (int) f;
                    marginLayoutParams.leftMargin = (int) f3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(publishRatioComponent.LIZLLL, marginLayoutParams);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0w8D
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                NowPublishViewModel nowPublishViewModel = this.a.LIZIZ;
                if (nowPublishViewModel != null) {
                    nowPublishViewModel.Yk1(false);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                NowCameraRatio nowCameraRatioZk1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                NowPublishViewModel nowPublishViewModel = this.a.LIZIZ;
                if (nowPublishViewModel == null || (nowCameraRatioZk1 = nowPublishViewModel.Zk1()) == null) {
                    nowCameraRatioZk1 = NowCameraRatio.One2One;
                }
                this.a.LJFF.invoke(nowCameraRatioZk1);
                NowPublishViewModel nowPublishViewModel2 = this.a.LIZIZ;
                if (nowPublishViewModel2 != null) {
                    nowPublishViewModel2.Yk1(false);
                }
                this.a.LJ(nowCameraRatioZk1);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                NowPublishViewModel nowPublishViewModel = this.a.LIZIZ;
                if (nowPublishViewModel != null) {
                    nowPublishViewModel.Yk1(true);
                }
                floatRef.element = this.a.LJ.getCurrentScale();
                floatRef2.element = this.a.LJ.LIZJ(new Rect(0, 0, i8, i4));
            }
        });
        return valueAnimatorOfFloat;
    }
}
