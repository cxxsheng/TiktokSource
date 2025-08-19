package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class AutoResizePriceContainer extends RelativeLayout {
    public int maxWidth;
    public boolean measureChildFullWidth;
    public int totalChildWidth;

    public boolean com_bytedance_android_ec_core_widget_AutoResizePriceContainer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_AutoResizePriceContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void setIsMeasureChildFullWidth(boolean z) {
        this.measureChildFullWidth = z;
    }

    public final void setMaxWidth(int i) {
        this.maxWidth = i;
        requestLayout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoResizePriceContainer(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoResizePriceContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ec_core_widget_AutoResizePriceContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AutoResizePriceContainer autoResizePriceContainer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(autoResizePriceContainer.com_bytedance_android_ec_core_widget_AutoResizePriceContainer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, autoResizePriceContainer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.AutoResizePriceContainer", "com_bytedance_android_ec_core_widget_AutoResizePriceContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int childMeasureSpec;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AutoResizePriceContainer autoResizePriceContainer;
        IPriceView iPriceView;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (this.maxWidth > 0 && this.measureChildFullWidth) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE), i2);
            int size = View.MeasureSpec.getSize(i);
            if (getMeasuredWidth() > size) {
                setMeasuredDimension(size, getMeasuredHeight());
            }
        } else {
            super.onMeasure(i, i2);
        }
        if (getChildCount() < 1) {
            return;
        }
        int childCount = getChildCount();
        int measuredWidth = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    i3 = marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                } else {
                    i3 = 0;
                }
                measuredWidth += childAt.getMeasuredWidth() + i3;
            }
        }
        int measuredWidth2 = getMeasuredWidth();
        if (getMeasuredWidth() >= measuredWidth) {
            measuredWidth = measuredWidth2;
        }
        int i5 = this.maxWidth;
        if (i5 > 0) {
            if (1 <= measuredWidth && measuredWidth <= i5) {
                return;
            }
            int i6 = this.totalChildWidth;
            if (1 <= i6 && i6 <= i5) {
                return;
            }
            float f = (i5 * 1.0f) / measuredWidth;
            int childCount2 = getChildCount();
            this.totalChildWidth = 0;
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = getChildAt(i7);
                if (childAt2.getVisibility() == 0) {
                    ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                    if (layoutParams2.width != -1 || layoutParams2.height != -1) {
                        int mode = View.MeasureSpec.getMode(i);
                        int size2 = View.MeasureSpec.getSize(i);
                        if (mode != 1073741824) {
                            size2 = this.maxWidth;
                        }
                        setMeasuredDimension(size2, i2);
                        boolean z = childAt2 instanceof IPriceView;
                        if (z && (iPriceView = (IPriceView) childAt2) != null) {
                            iPriceView.setMaxWidth(childAt2.getMeasuredWidth() * f);
                        }
                        boolean z2 = childAt2 instanceof AutoResizePriceContainer;
                        if (z2 && (autoResizePriceContainer = (AutoResizePriceContainer) childAt2) != null) {
                            autoResizePriceContainer.setMaxWidth((int) (childAt2.getMeasuredWidth() * f));
                        }
                        ViewGroup.LayoutParams layoutParams3 = childAt2.getLayoutParams();
                        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            marginLayoutParams.leftMargin = (int) (marginLayoutParams.leftMargin * f);
                            marginLayoutParams.rightMargin = (int) (marginLayoutParams.rightMargin * f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt2, marginLayoutParams);
                        }
                        childAt2.setPadding((int) (childAt2.getPaddingLeft() * f), childAt2.getPaddingTop(), (int) (childAt2.getPaddingRight() * f), childAt2.getPaddingBottom());
                        int i8 = layoutParams2.height;
                        if (i8 == -1) {
                            childMeasureSpec = View.MeasureSpec.makeMeasureSpec(RangesKt___RangesKt.coerceAtLeast(0, getMeasuredHeight()), 1073741824);
                        } else {
                            childMeasureSpec = RelativeLayout.getChildMeasureSpec(i2, 0, i8);
                        }
                        if (layoutParams2.width == -1) {
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(RangesKt___RangesKt.coerceAtLeast(0, getMeasuredWidth()), 1073741824), childMeasureSpec);
                        } else {
                            if (!z2 && !z) {
                                childAt2.measure(RelativeLayout.getChildMeasureSpec(i, 0, (int) (childAt2.getMeasuredWidth() * f)), childMeasureSpec);
                            }
                            this.totalChildWidth += (int) (childAt2.getMeasuredWidth() * f);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoResizePriceContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
