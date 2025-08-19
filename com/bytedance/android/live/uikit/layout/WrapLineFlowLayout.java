package com.bytedance.android.live.uikit.layout;

import X.C0XNL;
import X.C10803044g;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class WrapLineFlowLayout extends ViewGroup {
    public final int a;
    public final int b;
    public final boolean c;
    public final ArrayList<C10803044g> d;

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C10803044g(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C10803044g;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C10803044g(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C10803044g(getContext(), attributeSet);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.uik.lay.WrapLineFlowLayout", "com_bytedance_android_live_uikit_layout_WrapLineFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public WrapLineFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040117, R.attr.__res_0x7f04062b, R.attr.__res_0x7f040ee5}, 0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.a = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        this.b = dimensionPixelOffset2;
        this.c = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        if (dimensionPixelOffset < 0) {
            this.a = 0;
        }
        if (dimensionPixelOffset2 < 0) {
            this.b = 0;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int i3 = 0;
        if (mode == 0) {
            size = 0;
        }
        int paddingLeft2 = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        this.d.clear();
        int i4 = paddingLeft2;
        int i5 = paddingLeft;
        int measuredHeight = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            C10803044g c10803044g = (C10803044g) childAt.getLayoutParams();
            if (paddingLeft2 <= 0) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                c10803044g.LIZ = i5;
                c10803044g.LIZIZ = paddingTop;
            } else {
                int i7 = ((ViewGroup.LayoutParams) c10803044g).width;
                if (i7 == -2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft2, Integer.MIN_VALUE);
                } else if (i7 == -1) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
                } else {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                }
                int i8 = ((ViewGroup.LayoutParams) c10803044g).height;
                if (i8 == -2) {
                    i3 = 0;
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                } else {
                    i3 = 0;
                    if (i8 == -1) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 1073741824);
                    } else {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                    }
                }
                childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                if (childAt.getMeasuredWidth() > i4) {
                    if (measuredHeight > 0) {
                        paddingTop += measuredHeight + this.b;
                    }
                    if (this.c && i4 > 1 && !this.d.isEmpty()) {
                        int i9 = i4 / 2;
                        Iterator<C10803044g> it = this.d.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ += i9;
                        }
                    }
                    this.d.clear();
                    measuredHeight = 0;
                    i5 = paddingLeft;
                    i4 = paddingLeft2;
                }
                c10803044g.LIZ = i5;
                c10803044g.LIZIZ = paddingTop;
                if (this.c) {
                    this.d.add(c10803044g);
                }
                int measuredWidth = childAt.getMeasuredWidth() + this.a;
                i5 += measuredWidth;
                i4 -= measuredWidth;
                if (childAt.getMeasuredHeight() > measuredHeight) {
                    measuredHeight = childAt.getMeasuredHeight();
                }
            }
        }
        if (this.c && i4 > 1 && !this.d.isEmpty()) {
            int i10 = i4 / 2;
            Iterator<C10803044g> it2 = this.d.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ += i10;
            }
        }
        if (measuredHeight > 0) {
            paddingTop += measuredHeight;
        }
        if (mode2 == 0) {
            size2 = paddingTop + getPaddingBottom();
        } else if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, paddingTop + getPaddingBottom());
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C10803044g c10803044g = (C10803044g) childAt.getLayoutParams();
            int i6 = c10803044g.LIZ;
            childAt.layout(i6, c10803044g.LIZIZ, childAt.getMeasuredWidth() + i6, c10803044g.LIZIZ + childAt.getMeasuredHeight());
        }
    }
}
