package com.bytedance.android.livesdk.interactivity.api.highlight.indicator;

import X.AbstractC1251790iZS;
import X.AbstractC2281781ECv;
import X.C0XNL;
import X.C2281791ECw;
import X.InterfaceC2281811ECy;
import Y.ACListenerS4S0201000_6;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.highlight.indicator.LiveDuxCarouselIndicator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveDuxCarouselIndicator extends AbstractC2281781ECv {
    public LinearLayout j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final ArgbEvaluator f6577m;

    public final float getDotsWidthFactor() {
        return this.k;
    }

    public final int getSelectedDotColor() {
        return this.l;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1ECw] */
    @Override // X.AbstractC2281781ECv
    public final C2281791ECw LIZIZ() {
        return new AbstractC1251790iZS() { // from class: X.1ECw
            @Override // X.AbstractC1251790iZS
            public final int LIZ() {
                return this.LIZJ.a.size();
            }

            @Override // X.AbstractC1251790iZS
            public final void LIZLLL(int i) {
                View view = this.LIZJ.a.get(i);
                Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                C653730Pdo.LIZ(view, (int) this.LIZJ.getDotsSize());
                this.LIZJ.LIZJ(i);
            }

            @Override // X.AbstractC1251790iZS
            public final void LIZJ(float f, int i, int i2) {
                ArrayList<View> arrayList = this.LIZJ.a;
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                if (i >= 0 && i < arrayList.size()) {
                    View view = this.LIZJ.a.get(i);
                    Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                    View view2 = view;
                    float f2 = 1;
                    C653730Pdo.LIZ(view2, (int) (this.LIZJ.getDotsSize() + (this.LIZJ.getDotsSize() * (this.LIZJ.getDotsWidthFactor() - f2) * (f2 - f))));
                    ArrayList<View> arrayList2 = this.LIZJ.a;
                    Intrinsics.checkNotNullParameter(arrayList2, "<this>");
                    if (i2 >= 0 && i2 < arrayList2.size()) {
                        View view3 = this.LIZJ.a.get(i2);
                        Intrinsics.checkNotNullExpressionValue(view3, "get(...)");
                        View view4 = view3;
                        C653730Pdo.LIZ(view4, (int) (this.LIZJ.getDotsSize() + (this.LIZJ.getDotsSize() * (this.LIZJ.getDotsWidthFactor() - f2) * f)));
                        Drawable background = view2.getBackground();
                        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                        GradientDrawable gradientDrawable = (GradientDrawable) background;
                        Drawable background2 = view4.getBackground();
                        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                        GradientDrawable gradientDrawable2 = (GradientDrawable) background2;
                        if (this.LIZJ.getSelectedDotColor() != this.LIZJ.getDotsColor()) {
                            LiveDuxCarouselIndicator liveDuxCarouselIndicator = this.LIZJ;
                            Object objEvaluate = liveDuxCarouselIndicator.f6577m.evaluate(f, Integer.valueOf(liveDuxCarouselIndicator.getSelectedDotColor()), Integer.valueOf(this.LIZJ.getDotsColor()));
                            Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                            int iIntValue = ((Integer) objEvaluate).intValue();
                            LiveDuxCarouselIndicator liveDuxCarouselIndicator2 = this.LIZJ;
                            Object objEvaluate2 = liveDuxCarouselIndicator2.f6577m.evaluate(f, Integer.valueOf(liveDuxCarouselIndicator2.getDotsColor()), Integer.valueOf(this.LIZJ.getSelectedDotColor()));
                            Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                            gradientDrawable2.setColor(((Integer) objEvaluate2).intValue());
                            InterfaceC2281811ECy pager = this.LIZJ.getPager();
                            if (pager != null && i == pager.getCurrentItem()) {
                                gradientDrawable.setColor(this.LIZJ.getSelectedDotColor());
                            } else {
                                gradientDrawable.setColor(iIntValue);
                            }
                        }
                    }
                    this.LIZJ.invalidate();
                }
            }
        };
    }

    @Override // X.AbstractC2281781ECv
    public final void LJI() {
        LinearLayout linearLayout = this.j;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout = null;
        }
        LinearLayout linearLayout3 = this.j;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
        } else {
            linearLayout2 = linearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayout, linearLayout2.getChildCount() - 1);
        this.a.remove(r1.size() - 1);
    }

    public final void setSelectedDotColor(int i) {
        if (this.l != i) {
            this.l = i;
            LJ();
        }
    }

    public final void setDotsWidthFactor(float f) {
        if (this.k != f) {
            if (f < 1.0f) {
                f = 2.7f;
            }
            this.k = f;
        }
    }

    @Override // X.AbstractC2281781ECv, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.highlight.ind1.LiveDuxCarouselIndicator", "com_bytedance_android_livesdk_interactivity_api_highlight_indicator_LiveDuxCarouselIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC2281781ECv
    public final void LIZJ(int i) {
        GradientDrawable gradientDrawable;
        View view = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(view, "get(...)");
        View view2 = view;
        Drawable background = view2.getBackground();
        if (background instanceof GradientDrawable) {
            gradientDrawable = (GradientDrawable) background;
            if (gradientDrawable != null) {
                InterfaceC2281811ECy pager = getPager();
                if (pager != null && i == pager.getCurrentItem()) {
                    gradientDrawable.setColor(this.l);
                } else {
                    gradientDrawable.setColor(getDotsColor());
                }
                gradientDrawable.setCornerRadius(getDotsCornerRadius());
                gradientDrawable.setStroke((int) getDotsStrokeWidth(), getDotsStrokeColor());
            }
        } else {
            gradientDrawable = null;
        }
        view2.setBackground(gradientDrawable);
        view2.invalidate();
    }

    @Override // X.AbstractC2281781ECv
    public final void LIZ(int i) {
        int dotsColor;
        int dotsColor2;
        InterfaceC2281811ECy pager = getPager();
        if (pager == null) {
            return;
        }
        View imageView = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) getDotsSize(), (int) getDotsSize());
        layoutParams.setMargins((int) getDotsSpacing(), 0, (int) getDotsSpacing(), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getDotsCornerRadius());
        if (isInEditMode()) {
            if (i == 0) {
                dotsColor2 = this.l;
            } else {
                dotsColor2 = getDotsColor();
            }
            gradientDrawable.setColor(dotsColor2);
        } else {
            if (pager.getCurrentItem() == i) {
                dotsColor = this.l;
            } else {
                dotsColor = getDotsColor();
            }
            gradientDrawable.setColor(dotsColor);
        }
        gradientDrawable.setStroke((int) getDotsStrokeWidth(), getDotsStrokeColor());
        imageView.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS4S0201000_6(i, this, pager, 2));
        this.a.add(imageView);
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout = null;
        }
        linearLayout.addView(imageView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDuxCarouselIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        this.k = 2.7f;
        this.l = -1;
        this.f6577m = new ArgbEvaluator();
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.j = linearLayout;
        linearLayout.setOrientation(0);
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            linearLayout2 = null;
        }
        addView(linearLayout2, -2, -2);
        if (isInEditMode()) {
            do {
                LIZ(i);
                i++;
            } while (i < 5);
            LIZLLL();
        }
    }
}
