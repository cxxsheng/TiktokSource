package X;

import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0Vql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814640Vql extends AbstractC814770Vqy {
    @Override // X.AbstractC814770Vqy
    public final void LJIIIZ(View root) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(root, "root");
        Float fValueOf = Float.valueOf(44.0f);
        UiSizeChangeExtKt.LIZJ(root, R.id.tg4, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rqu, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rqq, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.xz__res_0x7f0a9c9c, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rqw, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rt5, Float.valueOf(9.0f), fValueOf);
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.sbh, root);
        if (viewLJIIZILJ != null) {
            ViewParent parent = viewLJIIZILJ.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.setClipChildren(false);
            }
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIJ(View root) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(root, "root");
        Float fValueOf = Float.valueOf(44.0f);
        UiSizeChangeExtKt.LIZJ(root, R.id.tg4, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rqu, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rqq, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.xz__res_0x7f0a9c9c, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rqw, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.rt5, Float.valueOf(9.0f), fValueOf);
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.sbh, root);
        if (viewLJIIZILJ != null) {
            ViewParent parent = viewLJIIZILJ.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.setClipChildren(false);
            }
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LIZLLL(PadUISizeChangeFrom from, final View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        final View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, root);
        if (viewLJIIZILJ != null && from == PadUISizeChangeFrom.VIEW_CREATED) {
            viewLJIIZILJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Vqk
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    float scaleX;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.rt5, root);
                    if (viewLJIIZILJ2 == null) {
                        return;
                    }
                    int i9 = LargeScreenRightSizeHelper.LIZ;
                    float fLIZJ = LargeScreenRightSizeHelper.LIZJ(C814870Vr8.LIZIZ(root.getHeight()).getContent().LIZIZ, 6);
                    int i10 = 0;
                    if (viewLJIIZILJ.getScaleX() == 0.0f) {
                        scaleX = 1.0f;
                    } else {
                        scaleX = viewLJIIZILJ.getScaleX();
                    }
                    float width = (view.getWidth() / 2) * scaleX;
                    Intrinsics.checkNotNull(view);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i10 = marginLayoutParams.rightMargin;
                    }
                    int iRoundToInt = (int) (((width + i10) - ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * scaleX) / 2)) / scaleX);
                    if (viewLJIIZILJ2.getWidth() != iRoundToInt) {
                        IndicatorExternalsKt.LIZ(viewLJIIZILJ2, iRoundToInt);
                    }
                }
            });
            viewLJIIZILJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Vqm
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    float scaleX;
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.rqt, root);
                    if (viewLJIIZILJ2 == null) {
                        return;
                    }
                    int i9 = 0;
                    viewLJIIZILJ2.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIIZILJ2, new ACListenerS40S0100000_2(root, 2106));
                    int i10 = LargeScreenRightSizeHelper.LIZ;
                    float fLIZJ = LargeScreenRightSizeHelper.LIZJ(C814870Vr8.LIZIZ(root.getHeight()).getContent().LIZIZ, 6);
                    if (viewLJIIZILJ.getScaleX() == 0.0f) {
                        scaleX = 1.0f;
                    } else {
                        scaleX = viewLJIIZILJ.getScaleX();
                    }
                    float width = (view.getWidth() / 2) * scaleX;
                    Intrinsics.checkNotNull(view);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i9 = marginLayoutParams.rightMargin;
                    }
                    int iRoundToInt = ((int) (((width + i9) - ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * scaleX) / 2)) / scaleX)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (viewLJIIZILJ2.getWidth() != iRoundToInt) {
                        IndicatorExternalsKt.LIZ(viewLJIIZILJ2, iRoundToInt);
                    }
                    if (viewLJIIZILJ2.getHeight() != MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        C1044620dBJ.LJJJLL(viewLJIIZILJ2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            });
        }
    }

    public static final void LJIILJJIL(final View view, final VerticalScale verticalScale) {
        final float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 6);
        if (view.isAttachedToWindow() && !Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Vqn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    float f = fLIZJ;
                    int i = LargeScreenRightSizeHelper.LIZ;
                    C1044620dBJ.LJJJLL(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f + (LargeScreenRightSizeHelper.LIZJ(verticalScale, 5) / 2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            });
        } else {
            C1044620dBJ.LJJJLL(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fLIZJ + (LargeScreenRightSizeHelper.LIZJ(verticalScale, 5) / 2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIILIIL(View root, final View view, final VerticalScale verticalScale) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
        float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 6);
        if (view != null) {
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ld_res_0x7f0ac674);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    LJIILJJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, verticalScale);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.pad1.man15.gen6.mus67", "semucovblhe", "java/lang/Exception", ProfileManager.VERSION);
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Vqo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View view2 = view;
                        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4ld_res_0x7f0ac674)) != null) {
                            C814640Vql.LJIILJJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, verticalScale);
                        }
                    }
                });
            }
        }
        UiSizeChangeExtKt.LIZJ(root, R.id.tg4, Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
        UiSizeChangeExtKt.LIZJ(root, R.id.rqu, Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
        UiSizeChangeExtKt.LIZJ(root, R.id.rqq, Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
        UiSizeChangeExtKt.LIZJ(root, R.id.xz__res_0x7f0a9c9c, Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
        UiSizeChangeExtKt.LIZJ(root, R.id.rqw, Float.valueOf(fLIZJ), Float.valueOf(fLIZJ));
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.sbh, root);
        if (viewLJIIZILJ != null) {
            ViewParent parent = viewLJIIZILJ.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.setClipChildren(false);
            }
        }
    }
}
