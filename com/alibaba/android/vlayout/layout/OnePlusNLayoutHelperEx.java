package com.alibaba.android.vlayout.layout;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutManagerHelper;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import java.util.Arrays;

/* loaded from: classes46.dex */
public class OnePlusNLayoutHelperEx extends AbstractFullFillLayoutHelper {
    public Rect mAreaRect;
    public View[] mChildrenViews;
    public float[] mColWeights;
    public float mRowWeight;

    public OnePlusNLayoutHelperEx() {
        this.mAreaRect = new Rect();
        this.mColWeights = new float[0];
        this.mRowWeight = Float.NaN;
        setItemCount(0);
    }

    public void setRowWeight(float f) {
        this.mRowWeight = f;
    }

    public OnePlusNLayoutHelperEx(int i) {
        this(i, 0, 0, 0, 0);
    }

    private float getViewMainWeight(int i) {
        float[] fArr = this.mColWeights;
        if (fArr.length > i) {
            return fArr[i];
        }
        return Float.NaN;
    }

    public void setColWeights(float[] fArr) {
        if (fArr != null) {
            this.mColWeights = Arrays.copyOf(fArr, fArr.length);
        } else {
            this.mColWeights = new float[0];
        }
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onRangeChange(int i, int i2) {
        int i3 = i2 - i;
        if (i3 >= 4) {
            if (i3 <= 6) {
                return;
            } else {
                throw new IllegalArgumentException("OnePlusNLayoutHelper only supports maximum 7 children now");
            }
        }
        throw new IllegalArgumentException("pls use OnePlusNLayoutHelper instead of OnePlusNLayoutHelperEx which childcount <= 5");
    }

    @Override // com.alibaba.android.vlayout.layout.AbstractFullFillLayoutHelper, com.alibaba.android.vlayout.layout.MarginLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public int computeAlignOffset(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper) {
        if (getItemCount() == 3) {
            if (i == 1 && z) {
                return 0;
            }
        } else if (getItemCount() == 4 && i == 1 && z) {
            return 0;
        }
        if (layoutManagerHelper.getOrientation() == 1) {
            if (z) {
                return this.mMarginBottom + this.mPaddingBottom;
            }
            return (-this.mMarginTop) - this.mPaddingTop;
        }
        if (z) {
            return this.mMarginRight + this.mPaddingRight;
        }
        return (-this.mMarginLeft) - this.mPaddingLeft;
    }

    public OnePlusNLayoutHelperEx(int i, int i2, int i3, int i4, int i5) {
        this.mAreaRect = new Rect();
        this.mColWeights = new float[0];
        this.mRowWeight = Float.NaN;
        setItemCount(i);
    }

    @Override // com.alibaba.android.vlayout.layout.AbstractFullFillLayoutHelper, com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void layoutViews(RecyclerView.Recycler recycler, RecyclerView.State state, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper) {
        boolean z;
        if (isOutOfRange(layoutStateWrapper.getCurrentPosition())) {
            return;
        }
        View[] viewArr = this.mChildrenViews;
        if (viewArr == null || viewArr.length != getItemCount()) {
            this.mChildrenViews = new View[getItemCount()];
        }
        int allChildren = getAllChildren(this.mChildrenViews, recycler, layoutStateWrapper, layoutChunkResult, layoutManagerHelper);
        getItemCount();
        int iHandSeven = 0;
        if (layoutManagerHelper.getOrientation() == 1) {
            z = true;
        } else {
            z = false;
        }
        int contentWidth = layoutManagerHelper.getContentWidth();
        int contentHeight = layoutManagerHelper.getContentHeight();
        int paddingLeft = layoutManagerHelper.getPaddingLeft() + layoutManagerHelper.getPaddingRight() + getHorizontalMargin() + getHorizontalPadding();
        int paddingTop = layoutManagerHelper.getPaddingTop() + layoutManagerHelper.getPaddingBottom() + getVerticalMargin() + getVerticalPadding();
        if (allChildren == 5) {
            iHandSeven = handleFive(layoutStateWrapper, layoutChunkResult, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft, paddingTop);
        } else if (allChildren == 6) {
            iHandSeven = handSix(layoutStateWrapper, layoutChunkResult, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft, paddingTop);
        } else if (allChildren == 7) {
            iHandSeven = handSeven(layoutStateWrapper, layoutChunkResult, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft, paddingTop);
        }
        layoutChunkResult.mConsumed = iHandSeven;
        Arrays.fill(this.mChildrenViews, (Object) null);
    }

    private int handSeven(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        int iMax;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f2;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        View view7 = this.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view7.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view = this.mChildrenViews[6];
        } else {
            view = this.mChildrenViews[1];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view2 = this.mChildrenViews[5];
        } else {
            view2 = this.mChildrenViews[2];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view3 = this.mChildrenViews[4];
        } else {
            view3 = this.mChildrenViews[3];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
        boolean reverseLayout = layoutManagerHelper.getReverseLayout();
        View[] viewArr = this.mChildrenViews;
        if (reverseLayout) {
            view4 = viewArr[3];
        } else {
            view4 = viewArr[4];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
        boolean reverseLayout2 = layoutManagerHelper.getReverseLayout();
        View[] viewArr2 = this.mChildrenViews;
        if (reverseLayout2) {
            view5 = viewArr2[2];
        } else {
            view5 = viewArr2[5];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) view5.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view6 = this.mChildrenViews[1];
        } else {
            view6 = this.mChildrenViews[6];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) view6.getLayoutParams();
        float viewMainWeight = getViewMainWeight(0);
        float viewMainWeight2 = getViewMainWeight(1);
        float viewMainWeight3 = getViewMainWeight(2);
        float viewMainWeight4 = getViewMainWeight(3);
        float viewMainWeight5 = getViewMainWeight(4);
        float viewMainWeight6 = getViewMainWeight(5);
        float viewMainWeight7 = getViewMainWeight(6);
        if (z) {
            if (!Float.isNaN(this.mAspectRatio)) {
                marginLayoutParams.height = (int) ((i - i3) / this.mAspectRatio);
            }
            int i11 = ((((((i - i3) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin) - marginLayoutParams3.leftMargin) - marginLayoutParams3.rightMargin;
            if (Float.isNaN(viewMainWeight)) {
                f = i11 / 3.0f;
            } else {
                f = (i11 * viewMainWeight) / 100.0f;
            }
            int i12 = (int) (f + 0.5f);
            if (Float.isNaN(viewMainWeight2)) {
                i5 = (i11 - i12) / 2;
            } else {
                i5 = (int) (((i11 * viewMainWeight2) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight3)) {
                i6 = i5;
            } else {
                i6 = (int) (((i11 * viewMainWeight3) / 100.0f) + 0.5d);
            }
            if (Float.isNaN(viewMainWeight4)) {
                i7 = i5;
            } else {
                i7 = (int) (((i11 * viewMainWeight4) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight5)) {
                i8 = i5;
            } else {
                i8 = (int) (((i11 * viewMainWeight5) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight6)) {
                i9 = i5;
            } else {
                i9 = (int) (((i11 * viewMainWeight6) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight6)) {
                i10 = i5;
            } else {
                i10 = (int) (((i11 * viewMainWeight7) / 100.0f) + 0.5f);
            }
            layoutManagerHelper.measureChildWithMargins(view7, View.MeasureSpec.makeMeasureSpec(i12 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams.height, true));
            int measuredHeight = view7.getMeasuredHeight();
            if (Float.isNaN(this.mRowWeight)) {
                f2 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) / 3.0f;
            } else {
                f2 = (((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) * this.mRowWeight) / 100.0f;
            }
            int i13 = (int) (f2 + 0.5f);
            layoutManagerHelper.measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(i5 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams2.topMargin + i13 + marginLayoutParams2.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(i6 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams3.topMargin + i13 + marginLayoutParams3.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view3, View.MeasureSpec.makeMeasureSpec(i7 + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams4.topMargin + i13 + marginLayoutParams4.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view4, View.MeasureSpec.makeMeasureSpec(i8 + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams5.topMargin + i13 + marginLayoutParams5.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view5, View.MeasureSpec.makeMeasureSpec(i9 + marginLayoutParams6.leftMargin + marginLayoutParams6.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams6.topMargin + i13 + marginLayoutParams6.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view6, View.MeasureSpec.makeMeasureSpec(i10 + marginLayoutParams7.leftMargin + marginLayoutParams7.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams7.topMargin + i13 + marginLayoutParams7.bottomMargin, 1073741824));
            iMax = Math.max(measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, Math.max(marginLayoutParams2.topMargin + i13 + marginLayoutParams2.bottomMargin, marginLayoutParams3.topMargin + i13 + marginLayoutParams3.bottomMargin) + Math.max(marginLayoutParams4.topMargin + i13 + marginLayoutParams4.bottomMargin, marginLayoutParams5.topMargin + i13 + marginLayoutParams5.bottomMargin) + Math.max(marginLayoutParams6.topMargin + i13 + marginLayoutParams6.bottomMargin, i13 + marginLayoutParams7.topMargin + marginLayoutParams7.bottomMargin)) + getVerticalMargin() + getVerticalPadding();
            calculateRect((iMax - getVerticalMargin()) - getVerticalPadding(), this.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther = this.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view7);
            Rect rect = this.mAreaRect;
            layoutChildWithMargin(view7, rect.left, rect.top, decoratedMeasurementInOther, rect.bottom, layoutManagerHelper);
            int decoratedMeasurementInOther2 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            int i14 = this.mAreaRect.top;
            layoutChildWithMargin(view, decoratedMeasurementInOther, i14, decoratedMeasurementInOther2, i14 + mainOrientationHelper.getDecoratedMeasurement(view), layoutManagerHelper);
            int decoratedMeasurementInOther3 = decoratedMeasurementInOther2 + mainOrientationHelper.getDecoratedMeasurementInOther(view2);
            int i15 = this.mAreaRect.top;
            layoutChildWithMargin(view2, decoratedMeasurementInOther2, i15, decoratedMeasurementInOther3, i15 + mainOrientationHelper.getDecoratedMeasurement(view2), layoutManagerHelper);
            int decoratedMeasurementInOther4 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view3);
            layoutChildWithMargin(view3, decoratedMeasurementInOther, this.mAreaRect.top + mainOrientationHelper.getDecoratedMeasurement(view), decoratedMeasurementInOther4, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view5), layoutManagerHelper);
            layoutChildWithMargin(view4, decoratedMeasurementInOther4, this.mAreaRect.top + mainOrientationHelper.getDecoratedMeasurement(view), decoratedMeasurementInOther4 + mainOrientationHelper.getDecoratedMeasurementInOther(view4), this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view6), layoutManagerHelper);
            int decoratedMeasurementInOther5 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view5);
            layoutChildWithMargin(view5, decoratedMeasurementInOther, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view5), decoratedMeasurementInOther5, this.mAreaRect.bottom, layoutManagerHelper);
            layoutChildWithMargin(view6, decoratedMeasurementInOther5, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view6), decoratedMeasurementInOther5 + mainOrientationHelper.getDecoratedMeasurementInOther(view6), this.mAreaRect.bottom, layoutManagerHelper);
        } else {
            iMax = 0;
        }
        handleStateOnResult(layoutChunkResult, this.mChildrenViews);
        return iMax;
    }

    private int handSix(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        int iMax;
        float f;
        int i5;
        int i6;
        float f2;
        int i7;
        int i8;
        float f3;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        View view6 = this.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view6.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view = this.mChildrenViews[5];
        } else {
            view = this.mChildrenViews[1];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view2 = this.mChildrenViews[4];
        } else {
            view2 = this.mChildrenViews[2];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view3 = this.mChildrenViews[3];
        } else {
            view3 = this.mChildrenViews[3];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
        boolean reverseLayout = layoutManagerHelper.getReverseLayout();
        View[] viewArr = this.mChildrenViews;
        if (reverseLayout) {
            view4 = viewArr[2];
        } else {
            view4 = viewArr[4];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
        boolean reverseLayout2 = layoutManagerHelper.getReverseLayout();
        View[] viewArr2 = this.mChildrenViews;
        if (reverseLayout2) {
            view5 = viewArr2[1];
        } else {
            view5 = viewArr2[5];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) view5.getLayoutParams();
        float viewMainWeight = getViewMainWeight(0);
        float viewMainWeight2 = getViewMainWeight(1);
        float viewMainWeight3 = getViewMainWeight(2);
        float viewMainWeight4 = getViewMainWeight(3);
        float viewMainWeight5 = getViewMainWeight(4);
        float viewMainWeight6 = getViewMainWeight(5);
        if (z) {
            marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
            int i9 = marginLayoutParams.bottomMargin;
            marginLayoutParams4.bottomMargin = i9;
            marginLayoutParams3.bottomMargin = i9;
            marginLayoutParams3.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams4.rightMargin = marginLayoutParams2.rightMargin;
            marginLayoutParams5.rightMargin = marginLayoutParams2.rightMargin;
            if (!Float.isNaN(this.mAspectRatio)) {
                marginLayoutParams.height = (int) ((i - i3) / this.mAspectRatio);
            }
            int i10 = i - i3;
            int i11 = (((i10 - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin;
            if (Float.isNaN(viewMainWeight)) {
                f = i11 / 2.0f;
            } else {
                f = (i11 * viewMainWeight) / 100.0f;
            }
            int i12 = (int) (f + 0.5f);
            if (Float.isNaN(viewMainWeight2)) {
                i5 = i11 - i12;
            } else {
                i5 = (int) (((i11 * viewMainWeight2) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight3)) {
                i6 = i5;
            } else {
                i6 = (int) (((i11 * viewMainWeight3) / 100.0f) + 0.5d);
            }
            int i13 = (((((i10 - marginLayoutParams4.leftMargin) - marginLayoutParams4.rightMargin) - marginLayoutParams5.leftMargin) - marginLayoutParams5.rightMargin) - marginLayoutParams6.leftMargin) - marginLayoutParams6.rightMargin;
            if (Float.isNaN(viewMainWeight4)) {
                f2 = i13 / 3.0f;
            } else {
                f2 = (i11 * viewMainWeight4) / 100.0f;
            }
            int i14 = (int) (f2 + 0.5f);
            if (Float.isNaN(viewMainWeight5)) {
                i7 = i14;
            } else {
                i7 = (int) (((i11 * viewMainWeight5) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight6)) {
                i8 = i14;
            } else {
                i8 = (int) (((i11 * viewMainWeight6) / 100.0f) + 0.5f);
            }
            layoutManagerHelper.measureChildWithMargins(view6, View.MeasureSpec.makeMeasureSpec(i12 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams.height, true));
            int measuredHeight = view6.getMeasuredHeight();
            if (Float.isNaN(this.mRowWeight)) {
                f3 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) / 2.0f;
            } else {
                f3 = (((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) * this.mRowWeight) / 100.0f;
            }
            int i15 = (int) (f3 + 0.5f);
            int i16 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) - i15;
            layoutManagerHelper.measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(i5 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams2.topMargin + i15 + marginLayoutParams2.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(i6 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams3.topMargin + i16 + marginLayoutParams3.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view3, View.MeasureSpec.makeMeasureSpec(i14 + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams4.topMargin + i16 + marginLayoutParams4.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view4, View.MeasureSpec.makeMeasureSpec(i7 + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams5.topMargin + i16 + marginLayoutParams5.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view5, View.MeasureSpec.makeMeasureSpec(i8 + marginLayoutParams6.leftMargin + marginLayoutParams6.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams6.topMargin + i16 + marginLayoutParams6.bottomMargin, 1073741824));
            iMax = Math.max(measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, (i15 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin) * 2) + Math.max(marginLayoutParams4.topMargin + i16 + marginLayoutParams4.bottomMargin, Math.max(marginLayoutParams5.topMargin + i16 + marginLayoutParams5.bottomMargin, i16 + marginLayoutParams6.topMargin + marginLayoutParams6.bottomMargin)) + getVerticalMargin() + getVerticalPadding();
            calculateRect((iMax - getVerticalMargin()) - getVerticalPadding(), this.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther = this.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view6);
            Rect rect = this.mAreaRect;
            layoutChildWithMargin(view6, rect.left, rect.top, decoratedMeasurementInOther, rect.bottom - mainOrientationHelper.getDecoratedMeasurement(view3), layoutManagerHelper);
            int decoratedMeasurementInOther2 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            int i17 = this.mAreaRect.top;
            layoutChildWithMargin(view, decoratedMeasurementInOther, i17, decoratedMeasurementInOther2, i17 + mainOrientationHelper.getDecoratedMeasurement(view), layoutManagerHelper);
            layoutChildWithMargin(view2, decoratedMeasurementInOther, this.mAreaRect.top + mainOrientationHelper.getDecoratedMeasurement(view2), decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view2), this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view3), layoutManagerHelper);
            int decoratedMeasurementInOther3 = this.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view3);
            Rect rect2 = this.mAreaRect;
            layoutChildWithMargin(view3, rect2.left, rect2.bottom - mainOrientationHelper.getDecoratedMeasurement(view3), decoratedMeasurementInOther3, this.mAreaRect.bottom, layoutManagerHelper);
            int decoratedMeasurementInOther4 = decoratedMeasurementInOther3 + mainOrientationHelper.getDecoratedMeasurementInOther(view4);
            layoutChildWithMargin(view4, decoratedMeasurementInOther3, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view4), decoratedMeasurementInOther4, this.mAreaRect.bottom, layoutManagerHelper);
            layoutChildWithMargin(view5, decoratedMeasurementInOther4, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view5), decoratedMeasurementInOther4 + mainOrientationHelper.getDecoratedMeasurementInOther(view5), this.mAreaRect.bottom, layoutManagerHelper);
        } else {
            iMax = 0;
        }
        handleStateOnResult(layoutChunkResult, this.mChildrenViews);
        return iMax;
    }

    private int handleFive(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2;
        View view3;
        View view4;
        int iMax;
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        float f2;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        View view5 = this.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view5.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view = this.mChildrenViews[4];
        } else {
            view = this.mChildrenViews[1];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view2 = this.mChildrenViews[3];
        } else {
            view2 = this.mChildrenViews[2];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view3 = this.mChildrenViews[2];
        } else {
            view3 = this.mChildrenViews[3];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
        boolean reverseLayout = layoutManagerHelper.getReverseLayout();
        View[] viewArr = this.mChildrenViews;
        if (reverseLayout) {
            view4 = viewArr[1];
        } else {
            view4 = viewArr[4];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
        float viewMainWeight = getViewMainWeight(0);
        float viewMainWeight2 = getViewMainWeight(1);
        float viewMainWeight3 = getViewMainWeight(2);
        float viewMainWeight4 = getViewMainWeight(3);
        float viewMainWeight5 = getViewMainWeight(4);
        if (z) {
            marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
            int i9 = marginLayoutParams.bottomMargin;
            marginLayoutParams4.bottomMargin = i9;
            marginLayoutParams3.bottomMargin = i9;
            marginLayoutParams3.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams4.rightMargin = marginLayoutParams2.rightMargin;
            marginLayoutParams5.rightMargin = marginLayoutParams3.rightMargin;
            if (!Float.isNaN(this.mAspectRatio)) {
                marginLayoutParams.height = (int) ((i - i3) / this.mAspectRatio);
            }
            int i10 = ((((((i - i3) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin) - marginLayoutParams3.leftMargin) - marginLayoutParams3.rightMargin;
            if (Float.isNaN(viewMainWeight)) {
                f = i10 / 3.0f;
            } else {
                f = (i10 * viewMainWeight) / 100.0f;
            }
            int i11 = (int) (f + 0.5f);
            if (Float.isNaN(viewMainWeight2)) {
                i5 = (i10 - i11) / 2;
            } else {
                i5 = (int) (((i10 * viewMainWeight2) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight3)) {
                i6 = i5;
            } else {
                i6 = (int) (((i10 * viewMainWeight3) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight4)) {
                i7 = i5;
            } else {
                i7 = (int) (((i10 * viewMainWeight4) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight5)) {
                i8 = i5;
            } else {
                i8 = (int) (((i10 * viewMainWeight5) / 100.0f) + 0.5f);
            }
            layoutManagerHelper.measureChildWithMargins(view5, View.MeasureSpec.makeMeasureSpec(i11 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams.height, true));
            int measuredHeight = view5.getMeasuredHeight();
            if (Float.isNaN(this.mRowWeight)) {
                f2 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) / 2.0f;
            } else {
                f2 = (((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) * this.mRowWeight) / 100.0f;
            }
            int i12 = (int) (f2 + 0.5f);
            int i13 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) - i12;
            layoutManagerHelper.measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(i5 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams2.topMargin + i12 + marginLayoutParams2.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(i6 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams3.topMargin + i13 + marginLayoutParams3.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view3, View.MeasureSpec.makeMeasureSpec(i7 + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams4.topMargin + i13 + marginLayoutParams4.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view4, View.MeasureSpec.makeMeasureSpec(i8 + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams5.topMargin + i13 + marginLayoutParams5.bottomMargin, 1073741824));
            iMax = Math.max(measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, i12 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin + Math.max(marginLayoutParams3.topMargin + i13 + marginLayoutParams3.bottomMargin, i13 + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin)) + getVerticalMargin() + getVerticalPadding();
            calculateRect((iMax - getVerticalMargin()) - getVerticalPadding(), this.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther = this.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view5);
            Rect rect = this.mAreaRect;
            layoutChildWithMargin(view5, rect.left, rect.top, decoratedMeasurementInOther, rect.bottom, layoutManagerHelper);
            int decoratedMeasurementInOther2 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            int i14 = this.mAreaRect.top;
            layoutChildWithMargin(view, decoratedMeasurementInOther, i14, decoratedMeasurementInOther2, i14 + mainOrientationHelper.getDecoratedMeasurement(view), layoutManagerHelper);
            int decoratedMeasurementInOther3 = decoratedMeasurementInOther2 + mainOrientationHelper.getDecoratedMeasurementInOther(view2);
            int i15 = this.mAreaRect.top;
            layoutChildWithMargin(view2, decoratedMeasurementInOther2, i15, decoratedMeasurementInOther3, i15 + mainOrientationHelper.getDecoratedMeasurement(view2), layoutManagerHelper);
            int decoratedMeasurementInOther4 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view3);
            layoutChildWithMargin(view3, decoratedMeasurementInOther, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view3), decoratedMeasurementInOther4, this.mAreaRect.bottom, layoutManagerHelper);
            layoutChildWithMargin(view4, decoratedMeasurementInOther4, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view4), decoratedMeasurementInOther4 + mainOrientationHelper.getDecoratedMeasurementInOther(view4), this.mAreaRect.bottom, layoutManagerHelper);
        } else {
            iMax = 0;
        }
        handleStateOnResult(layoutChunkResult, this.mChildrenViews);
        return iMax;
    }
}
