package X;

import X.C1373500ljl;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.seekbar.CustomEventConstraintLayout;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarAnimateState;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ljm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373510ljm extends UIScene<C1373500ljl, C1373150ljC> {
    public ViewGroup a;
    public ToolsCustomizedUISeekBar b;
    public RelativeLayout c;
    public RelativeLayout d;
    public TextView e;
    public TextView f;
    public View g;
    public FrameLayout h;
    public volatile boolean i;

    public final void LLJJIJIIJIL(boolean z) {
        View view = null;
        if (getUiStates().getState().LJIIIZ && !z) {
            View view2 = this.g;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pauseIcon");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        View view3 = this.g;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pauseIcon");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        CustomEventConstraintLayout customEventConstraintLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = this.a;
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ToolsCustomizedUISeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.u2p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.d8r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup viewGroup4 = this.a;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._03a_res_0x7f0ab016);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ViewGroup viewGroup5 = this.a;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._0i9_res_0x7f0aacd9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ViewGroup viewGroup6 = this.a;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.nba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewGroup viewGroup7 = this.a;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            viewGroup7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.rmz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.b;
        if (toolsCustomizedUISeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            toolsCustomizedUISeekBar2 = null;
        }
        toolsCustomizedUISeekBar2.setRestrictDyWhenDrag(false);
        toolsCustomizedUISeekBar2.setRestrictSlop(false);
        toolsCustomizedUISeekBar2.setDefaultAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(34), 128, 872415231, 0, C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(0), 0.0f, 0.0f, false, 123983));
        toolsCustomizedUISeekBar2.setPauseAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(36), 255, 872415231, 0, C1098904Bk.LIZIZ(6), C1098904Bk.LIZIZ(6), 0.0f, 0.0f, false, 123983));
        toolsCustomizedUISeekBar2.setDraggingAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(43), 204, ToolsSeekBarAnimateState.LJIJ, 0, C1098904Bk.LIZIZ(8), C1098904Bk.LIZIZ(15), 0.0f, C1098904Bk.LIZIZ(0), false, 74831));
        if (getActivity() != null) {
            float f = 20;
            toolsCustomizedUISeekBar2.setExpandBounding(new Rect(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            Activity activity = getActivity();
            if (activity != null && (customEventConstraintLayout = (CustomEventConstraintLayout) activity.findViewById(R.id.hgs)) != null) {
                Activity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.b;
                if (toolsCustomizedUISeekBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                } else {
                    toolsCustomizedUISeekBar = toolsCustomizedUISeekBar3;
                }
                customEventConstraintLayout.setTouchDelegate(new C1373440ljf(activity2, toolsCustomizedUISeekBar));
            }
        }
        toolsCustomizedUISeekBar2.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0ljD
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "tlogi UnifyEditorCropPreviewScene-onStartTrackingTouch: ");
                this.a.getUiActions().LIZ.invoke(Boolean.TRUE);
                this.a.i = true;
            }

            @Override // X.AbstractC677700QbN
            public final void LIZ(float f2) {
                this.a.getUiActions().LIZIZ.invoke(Integer.valueOf((int) (f2 * this.a.getUiStates().getState().LIZLLL)));
            }

            @Override // X.AbstractC677700QbN
            public final void LIZIZ(SeekBar seekBar, boolean z) {
                this.a.getUiActions().LIZ.invoke(Boolean.FALSE);
                this.a.i = false;
            }
        });
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373500ljl) obj).LIZLLL);
            }
        }, null, new ALambdaS913S0100000_29(this, 919), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373500ljl) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 920), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373500ljl) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 921), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373500ljl) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 922), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373500ljl) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 913), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373500ljl) obj).LIZIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 914), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373500ljl) obj).LJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 915), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373500ljl) obj).LJII);
            }
        }, null, new ALambdaS913S0100000_29(this, 916), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373500ljl) obj).LJIIIIZZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 917), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarScene$initObserver$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373500ljl) obj).LJIIIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 918), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e5b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootViewContainer");
            return null;
        }
        return viewGroup;
    }
}
