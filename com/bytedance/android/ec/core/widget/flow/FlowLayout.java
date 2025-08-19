package com.bytedance.android.ec.core.widget.flow;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.text.TextUtilsCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes12.dex */
public class FlowLayout extends ViewGroup {
    public List<View> lineViews;
    public List<List<View>> mAllViews;
    public int mGravity;
    public List<Integer> mLineHeight;
    public List<Integer> mLineWidth;
    public int mMaxLine;
    public int mSpaceH;
    public int mSpaceV;

    public boolean com_bytedance_android_ec_core_widget_flow_FlowLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_flow_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public int getVisibleViewCount() {
        Iterator<List<View>> it = this.mAllViews.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public void setMaxLine(int i) {
        this.mMaxLine = i;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setSpaces(int i, int i2) {
        this.mSpaceH = i;
        this.mSpaceV = i2;
    }

    public static boolean com_bytedance_android_ec_core_widget_flow_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FlowLayout flowLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(flowLayout.com_bytedance_android_ec_core_widget_flow_FlowLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, flowLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.flo.FlowLayout", "com_bytedance_android_ec_core_widget_flow_FlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i4 = 0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 0);
        int childCount = getChildCount();
        int i5 = 0;
        int i6 = 0;
        int iMax = 0;
        int i7 = 0;
        int i8 = 1;
        while (true) {
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 8) {
                if (i4 == childCount - 1) {
                    iMax = Math.max(i5, iMax);
                    i7 += i6;
                }
            } else {
                measureChild(childAt, iMakeMeasureSpec, i2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (i5 + measuredWidth > (size - getPaddingLeft()) - getPaddingRight()) {
                    iMax = Math.max(iMax, i5);
                    i3 = measuredWidth + this.mSpaceH;
                    i7 += i6;
                    i8++;
                    int i9 = this.mMaxLine;
                    if (i9 > 0 && i8 > i9) {
                        i6 = measuredHeight;
                        break;
                    }
                } else {
                    i3 = measuredWidth + this.mSpaceH + i5;
                    measuredHeight = Math.max(i6, measuredHeight);
                }
                i5 = i3;
                if (i4 == childCount - 1) {
                    iMax = Math.max(i3, iMax);
                    i7 += measuredHeight;
                }
                i6 = measuredHeight;
            }
            i4++;
        }
        if (i6 > 0) {
            i7 += ((i7 / i6) - 1) * this.mSpaceV;
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + iMax + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = i7 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mAllViews = new ArrayList();
        this.mLineHeight = new ArrayList();
        this.mLineWidth = new ArrayList();
        this.lineViews = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408f1, R.attr.__res_0x7f040d5f, R.attr.__res_0x7f040d63, R.attr.__res_0x7f040d66, R.attr.__res_0x7f040d69});
        this.mGravity = typedArrayObtainStyledAttributes.getInt(1, -1);
        this.mSpaceH = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.mSpaceV = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.mMaxLine = typedArrayObtainStyledAttributes.getInteger(2, 0);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            if (this.mGravity == -1) {
                this.mGravity = 1;
            } else {
                this.mGravity = -1;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mAllViews.clear();
        this.mLineHeight.clear();
        this.mLineWidth.clear();
        this.lineViews.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i5 = 1;
        int i6 = 1;
        int i7 = 0;
        int iMax = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (measuredWidth + i7 > (width - getPaddingLeft()) - getPaddingRight()) {
                    i6++;
                    int i9 = this.mMaxLine;
                    if (i9 > 0 && i6 > i9) {
                        break;
                    }
                    this.mLineHeight.add(Integer.valueOf(iMax));
                    this.mAllViews.add(this.lineViews);
                    this.mLineWidth.add(Integer.valueOf(i7));
                    this.lineViews = new ArrayList();
                    iMax = measuredHeight;
                    i7 = 0;
                }
                i7 += measuredWidth + this.mSpaceH;
                iMax = Math.max(iMax, measuredHeight);
                this.lineViews.add(childAt);
            }
        }
        this.mLineHeight.add(Integer.valueOf(iMax));
        this.mLineWidth.add(Integer.valueOf(i7));
        this.mAllViews.add(this.lineViews);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.mAllViews.size();
        int i10 = 0;
        while (i10 < size) {
            List<View> list = this.mAllViews.get(i10);
            this.lineViews = list;
            int size2 = list.size();
            int iIntValue = this.mLineHeight.get(i10).intValue() + this.mSpaceV;
            int iIntValue2 = this.mLineWidth.get(i10).intValue();
            int i11 = this.mGravity;
            if (i11 != -1) {
                if (i11 != 0) {
                    if (i11 == i5) {
                        paddingLeft = (width - (iIntValue2 + getPaddingLeft())) - getPaddingRight();
                        Collections.reverse(this.lineViews);
                    }
                } else {
                    paddingLeft = ((width - iIntValue2) / 2) + getPaddingLeft();
                }
            } else {
                paddingLeft = getPaddingLeft();
            }
            for (int i12 = 0; i12 < size2; i12++) {
                View view = this.lineViews.get(i12);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i13 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i14 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i13, i14, i13 + view.getMeasuredWidth(), view.getMeasuredHeight() + i14);
                    paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + this.mSpaceH;
                }
            }
            paddingTop += iIntValue;
            i10++;
            i5 = 1;
        }
    }
}
