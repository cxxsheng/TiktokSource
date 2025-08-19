package X;

import X.C762140ToH;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.tools.infini.cover.MaskFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0U0F, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U0F extends UIScene<C762140ToH, C762130ToG> {
    public MaskFrameLayout a;
    public View b;
    public AppCompatImageView c;
    public int d;
    public int e;
    public int f;
    public Boolean g;
    public C0U0G h;
    public boolean i;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        Activity activity;
        Window window;
        super.onDestroyView();
        C0U0G c0u0g = this.h;
        if (c0u0g != null) {
            MaskFrameLayout maskFrameLayout = this.a;
            if (maskFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
                maskFrameLayout = null;
            }
            Context context = maskFrameLayout.getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, c0u0g);
            }
            this.h = null;
        }
        this.i = false;
    }

    public final void LLJJIJIIJIL() {
        Pair pair;
        if (this.d <= 0) {
            return;
        }
        if (Intrinsics.areEqual(this.g, Boolean.TRUE)) {
            pair = TuplesKt.to(Integer.valueOf((this.e * 3) / 4), Integer.valueOf(this.e));
        } else {
            pair = TuplesKt.to(Integer.valueOf((this.f * 4) / 3), Integer.valueOf(this.f));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        View view = this.b;
        MaskFrameLayout maskFrameLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && iIntValue == layoutParams.width) {
            View view2 = this.b;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderView");
                view2 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 != null && iIntValue2 == layoutParams2.height) {
                return;
            }
        }
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view3 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.width = iIntValue;
            layoutParams3.height = iIntValue2;
        }
        View view4 = this.b;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view4 = null;
        }
        view4.requestLayout();
        MaskFrameLayout maskFrameLayout2 = this.a;
        if (maskFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
        } else {
            maskFrameLayout = maskFrameLayout2;
        }
        TimonTransmit.android_view_View_post(maskFrameLayout, new Runnable() { // from class: X.0U0H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Activity activity;
                Window window;
                MaskFrameLayout maskFrameLayout3 = this.a.a;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
                if (maskFrameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
                    maskFrameLayout3 = null;
                }
                Context context = maskFrameLayout3.getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.zkf)) != null) {
                    this.a.LLJJIJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }
        });
    }

    public final void LLJJJ(View view) {
        int height = view.getHeight();
        if (height != this.d && height > 0) {
            this.d = height;
            int iLIZ = C0SOF.LIZ(334);
            int iLIZ2 = C0SOF.LIZ(250);
            this.e = RangesKt___RangesKt.coerceAtMost((height * 334) / 528, iLIZ);
            this.f = RangesKt___RangesKt.coerceAtMost((height * 250) / 528, iLIZ2);
            LLJJIJIIJIL();
        }
    }

    public final void LLJJIJIL(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        Rect rect = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
        int[] iArr2 = new int[2];
        MaskFrameLayout maskFrameLayout = this.a;
        MaskFrameLayout maskFrameLayout2 = null;
        if (maskFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
            maskFrameLayout = null;
        }
        Object parent = maskFrameLayout.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((View) parent, iArr2);
        int i2 = rect.left - iArr2[0];
        int i3 = rect.top - iArr2[1];
        MaskFrameLayout maskFrameLayout3 = this.a;
        if (maskFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
            maskFrameLayout3 = null;
        }
        ViewGroup.LayoutParams layoutParams = maskFrameLayout3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.topMargin = i3;
            marginLayoutParams.width = view.getWidth();
            marginLayoutParams.height = view.getHeight();
            MaskFrameLayout maskFrameLayout4 = this.a;
            if (maskFrameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
            } else {
                maskFrameLayout2 = maskFrameLayout4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(maskFrameLayout2, layoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0U0G] */
    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        int statusBarHeight;
        ViewGroup viewGroup;
        final ViewGroup viewGroup2;
        Activity activity2;
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2def, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.cover.MaskFrameLayout");
        MaskFrameLayout maskFrameLayout = (MaskFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.a = maskFrameLayout;
        if (maskFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
            maskFrameLayout = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(maskFrameLayout, R.id.fb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(maskFrameLayout, R.id.fb7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = C0SOF.LIZ(250);
            layoutParams.height = C0SOF.LIZ(334);
            View view2 = this.b;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderView");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view3 = null;
        }
        view3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0U0D
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.getUiActions().LIZ.invoke(new Rect(i, i2, i3, i4), Boolean.valueOf(this.a.getUiStates().getState().LIZIZ));
                MaskFrameLayout maskFrameLayout2 = this.a.a;
                if (maskFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
                } else {
                    maskFrameLayout2.setHollowRect(new RectF(i, i2, i3, i4));
                }
            }
        });
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.FusionRenderBorderScene$initView$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C762140ToH) obj).LIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 507), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.FusionRenderBorderScene$initView$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C762140ToH) obj).LIZJ);
            }
        }, null, AFLambdaS375S0000000_18.get$arr$(205), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.FusionRenderBorderScene$initView$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C762140ToH) obj).LJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 508), 2, null);
        MaskFrameLayout maskFrameLayout2 = this.a;
        if (maskFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
            maskFrameLayout2 = null;
        }
        Context context = maskFrameLayout2.getContext();
        if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (window = activity2.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            this.h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0U0G
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    if (!this.a.i && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.zkf)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getWidth() > 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight() > 0) {
                        final C0U0F c0u0f = this.a;
                        c0u0f.i = true;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0U0I
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                c0u0f.LLJJIJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                c0u0f.LLJJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            }
                        });
                        MaskFrameLayout maskFrameLayout3 = c0u0f.a;
                        if (maskFrameLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
                            maskFrameLayout3 = null;
                        }
                        maskFrameLayout3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0U0J
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                c0u0f.LLJJIJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            }
                        });
                        this.a.LLJJIJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        this.a.LLJJJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewGroup2.getViewTreeObserver(), this.a.h);
                        this.a.h = null;
                    }
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewGroup2.getViewTreeObserver(), this.h);
        }
        View view4 = this.b;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderView");
            view4 = null;
        }
        Context context2 = view4.getContext();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (statusBarHeight = ScreenUtils.getStatusBarHeight()) > 0 && (viewGroup = (ViewGroup) activity.findViewById(R.id.lrw)) != null) {
            View view5 = new View(activity);
            view5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060260));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, statusBarHeight);
            layoutParams2.gravity = 48;
            viewGroup.addView(view5, layoutParams2);
        }
        MaskFrameLayout maskFrameLayout3 = this.a;
        if (maskFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderRootView");
            return null;
        }
        return maskFrameLayout3;
    }
}
