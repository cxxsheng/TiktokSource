package com.bytedance.android.live.ktv.common.view;

import X.C0XNL;
import X.C653730Pdo;
import Y.ATListenerS622S0100000_15;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PreviewProgressView extends ConstraintLayout {
    public final View a;
    public final View b;
    public final TextView c;
    public float d;
    public Float e;
    public Function1<? super Float, Unit> f;
    public float g;
    public boolean h;
    public Boolean i;
    public View j;
    public final int k;
    public ViewPager2 l;

    public final Function1<Float, Unit> getDragProgressListener() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewPager2 viewPager2;
        super.onAttachedToWindow();
        Object parent = getParent();
        ViewPager2 viewPager22 = null;
        if (parent instanceof View) {
            viewPager2 = (View) parent;
            while (viewPager2 != null && !(viewPager2 instanceof ViewPager2)) {
                Object parent2 = viewPager2.getParent();
                if (parent2 instanceof View) {
                    viewPager2 = (View) parent2;
                } else {
                    viewPager2 = null;
                    break;
                }
            }
        } else {
            viewPager2 = null;
            break;
        }
        if (viewPager2 instanceof ViewPager2) {
            viewPager22 = viewPager2;
        }
        this.l = viewPager22;
    }

    public final void D1() {
        GradientDrawable gradientDrawable;
        View view = this.a;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            view = null;
        }
        Drawable background = view.getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(12));
        }
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            view3 = null;
        }
        View view4 = this.a;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            view4 = null;
        }
        view3.setPivotY(view4.getHeight() / 2.0f);
        View view5 = this.a;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            view2 = view5;
        }
        view2.animate().scaleY(1.0f).setDuration(300L).start();
        View view6 = this.j;
        if (view6 != null) {
            view6.setVisibility(8);
        }
    }

    public final void setDragProgressListener(Function1<? super Float, Unit> function1) {
        this.f = function1;
    }

    public final void setProgressColor(int i) {
        View view = this.a;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            view = null;
        }
        view.setBackgroundColor(i);
    }

    public final void setProgressText(String progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTvProgress");
            textView = null;
        }
        textView.setText(progress);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.v.PreviewProgressView", "com_bytedance_android_live_ktv_common_view_PreviewProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgress(float f) {
        Boolean bool;
        float fFloatValue;
        if (this.e != null && (bool = this.i) != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE) && f < this.d) {
                return;
            }
            if (Intrinsics.areEqual(this.i, Boolean.FALSE)) {
                Float f2 = this.e;
                if (f2 != null) {
                    fFloatValue = f2.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                if (f > fFloatValue) {
                    return;
                }
            }
        }
        View view = null;
        this.e = null;
        this.i = null;
        if (this.h) {
            return;
        }
        if (f > 1.0f) {
            this.d = 1.0f;
        } else if (f < 0.0f) {
            this.d = 0.0f;
        } else {
            this.d = f;
        }
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            view2 = null;
        }
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressViewParent");
        } else {
            view = view3;
        }
        C653730Pdo.LIZ(view2, (int) (view.getWidth() * f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewProgressView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.k = UtilityKotlinExtentionsKt.LJIIJ(10);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d44b4, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uv6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3dl_res_0x7f0abee9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new ATListenerS622S0100000_15(this, 5));
    }
}
