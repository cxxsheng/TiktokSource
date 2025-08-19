package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS66S0100000_29;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EffectPreloadConfigModel;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.smartscan.stickerdock.CircleProcessView;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1F9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2306361F9j extends BaseSlideScene {
    public View C1;
    public View H0;
    public ImageView H1;
    public ImageView L0;
    public boolean L1;
    public TextView P0;
    public final TransmitHandler P1;
    public final IActionConfig S;
    public final C2301191Eva T;
    public RunnableC1359980lNx T1;
    public final C0RVP U;
    public View V;
    public TextView V0;
    public boolean V1;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public View f4865X;

    /* renamed from: Y, reason: collision with root package name */
    public ImageView f4866Y;
    public TextView Z;
    public FrameLayout b1;
    public int b2;
    public View g1;
    public ViewGroup p1;
    public C0ROC u1;
    public View v1;
    public View x1;
    public View y1;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.d = null;
        RunnableC1359980lNx runnableC1359980lNx = this.T1;
        if (runnableC1359980lNx != null) {
            QmiHandler.removeCallbacks2(this.P1, runnableC1359980lNx);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final int LLJLLIL() {
        int iLJIIIZ = C706770RhA.LJIIIZ(LLL().getContext());
        View view = this.H0;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreView");
            view = null;
        }
        return iLJIIIZ - view.getWidth();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final int LLLIIL() {
        View view = this.f4865X;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteView");
            view = null;
        }
        return 0 + view.getWidth();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void returnStickerBarViewToStickerView() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        FrameLayout frameLayout = this.b1;
        ViewParent parent = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarCanRemove");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        View view = this.g1;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        View view2 = this.g1;
        if (view2 != null && (viewGroup = this.p1) != null) {
            viewGroup.addView(view2, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void addStickerBarViewToSlide() {
        ViewParent parent;
        ViewGroup viewGroup;
        View viewZo;
        if (this.g1 == null) {
            C0ROC c0roc = this.u1;
            if (c0roc != null && (viewZo = c0roc.zo()) != null) {
                this.g1 = viewZo;
            } else {
                return;
            }
        }
        FrameLayout frameLayout = this.b1;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarCanRemove");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        View view = this.g1;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        FrameLayout frameLayout3 = this.b1;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarCanRemove");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.addView(this.g1, new FrameLayout.LayoutParams(-2, -2));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void initListener() {
        if (!ensureViewInitialized()) {
            return;
        }
        View view = this.f4865X;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS66S0100000_29(this, 48));
        View view3 = this.H0;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreView");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS41S0100000_3(this, 423));
        View view4 = this.y1;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 424));
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLIILIL() {
        boolean z;
        int i;
        boolean z2;
        GradientDrawable gradientDrawable;
        Function0<Boolean> function0;
        Function0<Integer> function02;
        View view;
        Function0<Boolean> function03;
        Function0<Boolean> function04;
        if (!ensureViewInitialized()) {
            return;
        }
        super.LLLIILIL();
        TextView textView = this.V0;
        Drawable drawable = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerNameView");
            textView = null;
        }
        C2301181EvZ c2301181EvZ = this.T.LIZJ;
        if (c2301181EvZ != null && (function04 = c2301181EvZ.LIZ) != null && function04.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        C2301181EvZ c2301181EvZ2 = this.T.LIZJ;
        if (c2301181EvZ2 != null && (function03 = c2301181EvZ2.LIZIZ) != null && function03.invoke().booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            TextView textView2 = this.Z;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteTextView");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.P0;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreTextView");
                textView3 = null;
            }
            textView3.setVisibility(0);
        } else {
            TextView textView4 = this.Z;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteTextView");
                textView4 = null;
            }
            textView4.setVisibility(8);
            TextView textView5 = this.P0;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreTextView");
                textView5 = null;
            }
            textView5.setVisibility(8);
        }
        C2301181EvZ c2301181EvZ3 = this.T.LIZJ;
        if (c2301181EvZ3 != null && (function02 = c2301181EvZ3.LJIIIIZZ) != null && function02.invoke() != null && this.T.LIZJ.LJIIIIZZ.invoke().intValue() > 0 && (view = this.v1) != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) C04AB.LIZ(requireSceneContext(), this.T.LIZJ.LJIIIIZZ.invoke().intValue()));
            layoutParams.addRule(12, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
        ImageView imageView = this.H1;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRecordCancel");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f080715);
        if (this.T.LIZIZ.LIZIZ.invoke().booleanValue()) {
            View view2 = this.f4865X;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteView");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.H0;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreView");
                view3 = null;
            }
            view3.setVisibility(8);
        } else {
            View view4 = this.f4865X;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteView");
                view4 = null;
            }
            view4.setVisibility(0);
            View view5 = this.H0;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreView");
                view5 = null;
            }
            view5.setVisibility(0);
            ImageView imageView2 = this.L0;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreImageView");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f08071c);
            TextView textView6 = this.P0;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreTextView");
                textView6 = null;
            }
            textView6.setText(R.string.__res_0x7f11845a);
        }
        View view6 = this.x1;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llFakeShadow");
            view6 = null;
        }
        view6.setVisibility(0);
        C2301181EvZ c2301181EvZ4 = this.T.LIZJ;
        if (c2301181EvZ4 == null || (function0 = c2301181EvZ4.LIZJ) == null || !function0.invoke().booleanValue()) {
            View view7 = this.C1;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancelRoot");
                view7 = null;
            }
            view7.setVisibility(8);
        }
        View view8 = this.y1;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
            view8 = null;
        }
        Drawable background = view8.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061a74));
        }
        View view9 = this.h;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootSlideSlipContainerBg");
            view9 = null;
        }
        Activity activity = getActivity();
        if (activity != null) {
            drawable = activity.getDrawable(R.drawable.__res_0x7f080d9c);
        }
        view9.setBackgroundDrawable(drawable);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLLIILL(boolean z) {
        C2301181EvZ c2301181EvZ;
        Function0<Boolean> function0;
        Function0<Boolean> function02;
        View view = null;
        int i = 8;
        if (z) {
            View view2 = this.y1;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
            } else {
                view = view2;
            }
            C2301181EvZ c2301181EvZ2 = this.T.LIZJ;
            if ((c2301181EvZ2 == null || (function02 = c2301181EvZ2.LJFF) == null || !function02.invoke().booleanValue()) && ((c2301181EvZ = this.T.LIZJ) == null || (function0 = c2301181EvZ.LJII) == null || !function0.invoke().booleanValue())) {
                i = 0;
            }
            view.setVisibility(i);
            return;
        }
        View view3 = this.y1;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLILZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LLLILZ(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wi5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.V = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.whx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f4865X = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_v_res_0x7f0ab7b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.Z = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mza);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f4866Y = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wib);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.H0 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mf9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.L0 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xrv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.P0 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.V0 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ph7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.x1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yj0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.W = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.b1 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        this.v1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.y1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y5f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.C1 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nfa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.H1 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3aw_res_0x7f0abe7c), "findViewById(...)");
        Function1<? super List<View>, Unit> function1 = this.d;
        if (function1 != null) {
            View[] viewArr = new View[1];
            View view2 = this.y1;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerIconCancel");
                view2 = null;
            }
            viewArr[0] = view2;
            function1.invoke(CollectionsKt__CollectionsKt.mutableListOf(viewArr));
        }
        EffectPreloadConfigModel effectPreloadConfigModel = this.T.LIZ.LJIILLIIL;
        if (effectPreloadConfigModel != null && effectPreloadConfigModel.getEnable() && effectPreloadConfigModel.getPreloadDelay() > 0) {
            this.V1 = true;
            this.b2 = effectPreloadConfigModel.getPreloadDelay();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLLLL(int i, Effect effect) {
        String effectId;
        if (this.q) {
            return;
        }
        Pair<Effect, String> pairAssembleCurrentEffectData = assembleCurrentEffectData();
        if (pairAssembleCurrentEffectData != null) {
            String effectId2 = pairAssembleCurrentEffectData.getFirst().getEffectId();
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            if (Intrinsics.areEqual(effectId2, effectId) && pairAssembleCurrentEffectData.getFirst().getEffectId().length() > 0) {
                if (i == 100) {
                    showOrHideProgressView(false, false);
                    if (!this.V1) {
                        this.S.LLLLLZ();
                        return;
                    }
                    return;
                }
                showOrHideProgressView(true, false);
                CircleProcessView circleProcessView = this.f12820m;
                if (circleProcessView == null) {
                    return;
                }
                circleProcessView.setProcessValue(i);
                return;
            }
            return;
        }
        showOrHideProgressView(false, false);
    }

    public final void changeFavoriteIcon(boolean z, boolean z2) {
        int i;
        int i2;
        if (this.T.LIZIZ.LJIILIIL && this.L1 == z) {
            return;
        }
        this.L1 = z;
        if (!ensureViewInitialized()) {
            return;
        }
        int i3 = R.string.__res_0x7f1115d0;
        TextView textView = null;
        if (z2) {
            ImageView imageView = this.f4866Y;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("favoriteIcon");
                imageView = null;
            }
            Resources resources = getResources();
            if (z) {
                i2 = R.string.__res_0x7f1115d0;
            } else {
                i2 = R.string.__res_0x7f110fb7;
            }
            C1473905j4.LIZ(imageView, resources.getString(i2));
        }
        ImageView imageView2 = this.f4866Y;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteIcon");
            imageView2 = null;
        }
        if (z) {
            i = R.drawable.__res_0x7f0805fc;
        } else {
            i = R.drawable.__res_0x7f0805fb;
        }
        imageView2.setImageResource(i);
        TextView textView2 = this.Z;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("favoriteTextView");
        } else {
            textView = textView2;
        }
        if (!z) {
            i3 = R.string.__res_0x7f118616;
        }
        textView.setText(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    @Override // X.C0GLR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSlideToolView(com.ss.android.ugc.effectmanager.effect.model.Effect r6, boolean r7) {
        /*
            r5 = this;
            r4 = 0
            if (r7 == 0) goto L18
            if (r6 == 0) goto L3f
            kotlin.Pair r0 = r5.assembleCurrentEffectData()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r0.getFirst()
        Lf:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 != 0) goto L1a
            return
        L16:
            r0 = r4
            goto Lf
        L18:
            if (r6 == 0) goto L3f
        L1a:
            java.lang.String r0 = r6.getParent()
            if (r0 == 0) goto L3f
            java.lang.String r1 = r6.getParent()
            kotlin.Pair r0 = r5.assembleCurrentEffectData()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r0.getFirst()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r0
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.getEffectId()
        L36:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3f
            return
        L3d:
            r0 = r4
            goto L36
        L3f:
            r3 = 0
            java.lang.String r2 = "stickerNameView"
            if (r6 == 0) goto L5e
            java.lang.String r1 = r6.getName()
            android.widget.TextView r0 = r5.V0
            if (r0 != 0) goto L5c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L4f:
            r4.setText(r1)
            com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig r0 = r5.S
            boolean r0 = r0.h0(r6)
            r5.changeFavoriteIcon(r0, r3)
            return
        L5c:
            r4 = r0
            goto L4f
        L5e:
            android.widget.TextView r0 = r5.V0
            if (r0 != 0) goto L71
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L65:
            java.lang.String r0 = ""
            r4.setText(r0)
            r5.showOrHideProgressView(r3, r3)
            r5.changeFavoriteIcon(r3, r3)
            return
        L71:
            r4 = r0
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2306361F9j.updateSlideToolView(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306361F9j(IActionConfig actionConfig, C2301191Eva slideConfig, C705920Rfn stickerDownloadDelegate) {
        super(actionConfig, slideConfig, stickerDownloadDelegate);
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(stickerDownloadDelegate, "stickerDownloadDelegate");
        this.S = actionConfig;
        this.T = slideConfig;
        this.U = stickerDownloadDelegate;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RecordSlideScene_<init>_mainHandler");
        this.P1 = transmitHandler;
        this.b2 = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLJJJ(int i, SlipEffect data, boolean z) {
        List<String> children;
        View viewFindSnapView;
        Object tag;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z && (data instanceof C0QNC) && (children = ((C0QNC) data).getEffect().getChildren()) != null && !children.isEmpty() && (viewFindSnapView = LLLIIIIL().findSnapView(LLLFF().getLayoutManager())) != null && (tag = viewFindSnapView.getTag()) != null && (tag instanceof SlipEffect) && LLLII().LLLLL((SlipEffect) tag, false) == i) {
            dealChooseEffect(data, null, "", null, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void showStickerTool(boolean z, boolean z2, SlipBottomStatus status) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        Intrinsics.checkNotNullParameter(status, "status");
        if (z2) {
            if (z) {
                ValueAnimator valueAnimator3 = this.o;
                if (valueAnimator3 != null && valueAnimator3.isRunning() && (valueAnimator2 = this.o) != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.o = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 102));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lIG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view = this.a.V;
                        View view2 = null;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                            view = null;
                        }
                        view.setAlpha(0.0f);
                        View view3 = this.a.V;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                        } else {
                            view2 = view3;
                        }
                        view2.setVisibility(0);
                    }
                });
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.start();
                return;
            }
            ValueAnimator valueAnimator4 = this.o;
            if (valueAnimator4 != null && valueAnimator4.isRunning() && (valueAnimator = this.o) != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.o = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(this, 103));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lIH
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.showOrHideProgressView(false, false);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = this.a.V;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                        view = null;
                    }
                    view.setVisibility(8);
                }
            });
            valueAnimatorOfFloat2.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.start();
            return;
        }
        View view = null;
        if (z) {
            View view2 = this.V;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
                view2 = null;
            }
            view2.setAlpha(1.0f);
            View view3 = this.V;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
            } else {
                view = view3;
            }
            view.setVisibility(0);
            return;
        }
        View view4 = this.V;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootToolsContainer");
        } else {
            view = view4;
        }
        view.setVisibility(8);
        showOrHideProgressView(false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.0lNx, java.lang.Object, java.lang.Runnable] */
    @Override // X.C0GLR
    public final void dealChooseEffect(SlipEffect data, Effect effect, String chooseMethod, Function1<? super Boolean, Unit> function1, boolean z) {
        String str;
        int i;
        Effect first;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(chooseMethod, "chooseMethod");
        if (this.f12821t == SlipBottomStatus.HORIZONTAL && !(data instanceof C2301231Eve)) {
            if (Intrinsics.areEqual(this.p, data)) {
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                updateSlideToolView(C2306291F9c.LIZ(data), false);
                showOrHideProgressView(false, false);
                return;
            }
            this.S.LLLLZI(false, null, 0.0f, 0, 0);
            this.B = false;
            mobPropSkip(data, this.p);
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            IActionConfig iActionConfig = this.S;
            if (Intrinsics.areEqual(chooseMethod, "auto_open")) {
                str = "auto";
            } else {
                str = chooseMethod;
            }
            int iLLLLL = LLLII().LLLLL(data, true) + 1;
            long jCurrentTimeMillis = this.r;
            if (jCurrentTimeMillis > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.r;
            }
            if (Intrinsics.areEqual(chooseMethod, "slide")) {
                i = this.s + 1;
                this.s = i;
            } else {
                i = this.s;
            }
            boolean zLLZLL = iActionConfig.LLZLL(data, effect, this, new ApplyEffectConfig("slide_bar", str, iLLLLL, z, jCurrentTimeMillis, i, false, 192));
            if (Intrinsics.areEqual(chooseMethod, "slide")) {
                this.r = System.currentTimeMillis();
            }
            if (this.V1) {
                RunnableC1359980lNx runnableC1359980lNx = this.T1;
                if (runnableC1359980lNx != null) {
                    QmiHandler.removeCallbacks2(this.P1, runnableC1359980lNx);
                }
                ?? r8 = new Runnable() { // from class: X.0lNx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.S.LLLLLZ();
                    }
                };
                this.T1 = r8;
                TransmitHandler transmitHandler = this.P1;
                Intrinsics.checkNotNull(r8);
                transmitHandler.postDelayed(r8, this.b2);
            }
            if (!zLLZLL) {
                return;
            }
            this.y = chooseMethod;
            if (!(data instanceof SlipEffect.SlipUnusableEffect) && (data instanceof C0QNC) && getDownloadTaskStateCache().contains(C2306291F9c.LIZ(data).getEffectId())) {
                showOrHideProgressView(true, true);
            } else {
                showOrHideProgressView(false, false);
            }
            if ((data instanceof C0QNC) && !Intrinsics.areEqual(chooseMethod, "auto_open")) {
                getDownloadTaskStateCache().add(C2306291F9c.LIZ(data).getEffectId());
            }
            setCurrentChooseEffect(data);
            this.u = false;
            this.z = false;
            this.A = false;
            Pair<Effect, String> pairAssembleCurrentEffectData = assembleCurrentEffectData();
            if (pairAssembleCurrentEffectData != null) {
                first = pairAssembleCurrentEffectData.getFirst();
            } else {
                first = null;
            }
            updateSlideToolView(first, false);
            this.S.LLIZLLLIL(this.x, this.w);
            vibrate();
            return;
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
