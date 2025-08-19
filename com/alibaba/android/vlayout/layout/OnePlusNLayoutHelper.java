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
public class OnePlusNLayoutHelper extends AbstractFullFillLayoutHelper {
    public Rect mAreaRect;
    public View[] mChildrenViews;
    public float[] mColWeights;
    public float mRowWeight;

    public OnePlusNLayoutHelper() {
        this.mAreaRect = new Rect();
        this.mColWeights = new float[0];
        this.mRowWeight = Float.NaN;
        setItemCount(0);
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void onClear(LayoutManagerHelper layoutManagerHelper) {
        super.onClear(layoutManagerHelper);
    }

    public void setRowWeight(float f) {
        this.mRowWeight = f;
    }

    public OnePlusNLayoutHelper(int i) {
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
        if (i2 - i <= 6) {
        } else {
            throw new IllegalArgumentException("OnePlusNLayoutHelper only supports maximum 7 children now");
        }
    }

    @Override // com.alibaba.android.vlayout.layout.AbstractFullFillLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void checkAnchorInfo(RecyclerView.State state, VirtualLayoutManager.AnchorInfoWrapper anchorInfoWrapper, LayoutManagerHelper layoutManagerHelper) {
        super.checkAnchorInfo(state, anchorInfoWrapper, layoutManagerHelper);
        this.mLayoutWithAnchor = true;
    }

    @Override // com.alibaba.android.vlayout.layout.AbstractFullFillLayoutHelper, com.alibaba.android.vlayout.layout.MarginLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public int computeAlignOffset(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper) {
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        if (layoutManagerHelper.getOrientation() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            return 0;
        }
        if (z) {
            if (i == getItemCount() - 1) {
                if (z3) {
                    i4 = this.mMarginBottom;
                    i5 = this.mPaddingBottom;
                } else {
                    i4 = this.mMarginRight;
                    i5 = this.mPaddingRight;
                }
                return i4 + i5;
            }
        } else if (i == 0) {
            if (z3) {
                i2 = -this.mMarginTop;
                i3 = this.mPaddingTop;
            } else {
                i2 = -this.mMarginLeft;
                i3 = this.mPaddingLeft;
            }
            return i2 - i3;
        }
        return 0;
    }

    public OnePlusNLayoutHelper(int i, int i2, int i3, int i4, int i5) {
        this.mAreaRect = new Rect();
        this.mColWeights = new float[0];
        this.mRowWeight = Float.NaN;
        setItemCount(i);
    }

    @Override // com.alibaba.android.vlayout.layout.AbstractFullFillLayoutHelper, com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void layoutViews(RecyclerView.Recycler recycler, RecyclerView.State state, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper) {
        boolean z;
        boolean z2;
        int iHandleFive;
        int offset;
        int decoratedMeasurementInOther;
        int paddingTop;
        int decoratedMeasurementInOther2;
        int i;
        int i2;
        int i3;
        int paddingLeft;
        int offset2;
        int paddingTop2;
        int decoratedMeasurementInOther3;
        int i4;
        if (isOutOfRange(layoutStateWrapper.getCurrentPosition())) {
            return;
        }
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        if (layoutManagerHelper.getOrientation() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (layoutStateWrapper.getLayoutDirection() == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int contentWidth = layoutManagerHelper.getContentWidth();
        int contentHeight = layoutManagerHelper.getContentHeight();
        int paddingLeft2 = layoutManagerHelper.getPaddingLeft() + layoutManagerHelper.getPaddingRight() + getHorizontalMargin() + getHorizontalPadding();
        int paddingTop3 = layoutManagerHelper.getPaddingTop() + layoutManagerHelper.getPaddingBottom() + getVerticalMargin() + getVerticalPadding();
        int currentPosition = layoutStateWrapper.getCurrentPosition();
        LayoutChunkResult layoutChunkResult2 = layoutChunkResult;
        if (this.hasHeader && currentPosition == ((Integer) getRange().getLower()).intValue()) {
            View viewNextView = nextView(recycler, layoutStateWrapper, layoutManagerHelper, layoutChunkResult2);
            int iHandleHeader = handleHeader(viewNextView, layoutStateWrapper, layoutChunkResult2, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft2, paddingTop3);
            if (viewNextView != null) {
                if (z) {
                    if (z2) {
                        decoratedMeasurementInOther3 = layoutStateWrapper.getOffset();
                        paddingTop2 = decoratedMeasurementInOther3 - iHandleHeader;
                    } else {
                        int offset3 = layoutStateWrapper.getOffset();
                        if (this.mLayoutWithAnchor) {
                            i4 = 0;
                        } else {
                            i4 = this.mMarginTop + this.mPaddingTop;
                        }
                        paddingTop2 = i4 + offset3;
                        decoratedMeasurementInOther3 = paddingTop2 + iHandleHeader;
                    }
                    paddingLeft = layoutManagerHelper.getPaddingLeft() + this.mMarginLeft + this.mPaddingLeft;
                    offset2 = mainOrientationHelper.getDecoratedMeasurementInOther(viewNextView) + paddingLeft;
                } else {
                    if (z2) {
                        offset2 = layoutStateWrapper.getOffset();
                        paddingLeft = offset2 - iHandleHeader;
                    } else {
                        int offset4 = layoutStateWrapper.getOffset();
                        if (this.mLayoutWithAnchor) {
                            i3 = 0;
                        } else {
                            i3 = this.mMarginLeft + this.mPaddingLeft;
                        }
                        paddingLeft = i3 + offset4;
                        offset2 = paddingLeft + iHandleHeader;
                    }
                    paddingTop2 = layoutManagerHelper.getPaddingTop() + this.mMarginTop + this.mPaddingTop;
                    decoratedMeasurementInOther3 = mainOrientationHelper.getDecoratedMeasurementInOther(viewNextView) + paddingTop2;
                }
                viewNextView = viewNextView;
                layoutChildWithMargin(viewNextView, paddingLeft, paddingTop2, offset2, decoratedMeasurementInOther3, layoutManagerHelper);
            }
            layoutChunkResult2.mConsumed = iHandleHeader;
            handleStateOnResult(layoutChunkResult2, viewNextView);
            return;
        }
        if (this.hasFooter && currentPosition == ((Integer) getRange().getUpper()).intValue()) {
            View viewNextView2 = nextView(recycler, layoutStateWrapper, layoutManagerHelper, layoutChunkResult2);
            int iHandleFooter = handleFooter(viewNextView2, layoutStateWrapper, layoutChunkResult2, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft2, paddingTop3);
            if (viewNextView2 != null) {
                if (z) {
                    if (z2) {
                        int offset5 = layoutStateWrapper.getOffset();
                        if (this.mLayoutWithAnchor) {
                            i2 = 0;
                        } else {
                            i2 = this.mMarginBottom + this.mPaddingBottom;
                        }
                        decoratedMeasurementInOther2 = offset5 - i2;
                        paddingTop = decoratedMeasurementInOther2 - iHandleFooter;
                    } else {
                        paddingTop = layoutStateWrapper.getOffset();
                        decoratedMeasurementInOther2 = paddingTop + iHandleFooter;
                    }
                    offset = layoutManagerHelper.getPaddingLeft() + this.mMarginLeft + this.mPaddingLeft;
                    decoratedMeasurementInOther = mainOrientationHelper.getDecoratedMeasurementInOther(viewNextView2) + offset;
                } else {
                    if (z2) {
                        int offset6 = layoutStateWrapper.getOffset();
                        if (this.mLayoutWithAnchor) {
                            i = 0;
                        } else {
                            i = this.mMarginRight + this.mPaddingRight;
                        }
                        decoratedMeasurementInOther = offset6 - i;
                        offset = decoratedMeasurementInOther - iHandleFooter;
                    } else {
                        offset = layoutStateWrapper.getOffset();
                        decoratedMeasurementInOther = offset + iHandleFooter;
                    }
                    paddingTop = layoutManagerHelper.getPaddingTop() + this.mMarginTop + this.mPaddingTop;
                    decoratedMeasurementInOther2 = mainOrientationHelper.getDecoratedMeasurementInOther(viewNextView2) + paddingTop;
                }
                layoutChildWithMargin(viewNextView2, offset, paddingTop, decoratedMeasurementInOther, decoratedMeasurementInOther2, layoutManagerHelper);
            }
            layoutChunkResult2.mConsumed = iHandleFooter;
            handleStateOnResult(layoutChunkResult2, viewNextView2);
            return;
        }
        int itemCount = (getItemCount() - (this.hasHeader ? 1 : 0)) - (this.hasFooter ? 1 : 0);
        View[] viewArr = this.mChildrenViews;
        if (viewArr == null || viewArr.length != itemCount) {
            this.mChildrenViews = new View[itemCount];
        }
        int allChildren = getAllChildren(this.mChildrenViews, recycler, layoutStateWrapper, layoutChunkResult2, layoutManagerHelper);
        if (allChildren == 0 || allChildren < itemCount) {
            return;
        }
        if (itemCount == 1) {
            layoutChunkResult2 = layoutChunkResult2;
            iHandleFive = handleOne(layoutStateWrapper, layoutChunkResult2, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft2, paddingTop3);
        } else if (itemCount == 2) {
            layoutChunkResult2 = layoutChunkResult2;
            iHandleFive = handleTwo(layoutStateWrapper, layoutChunkResult2, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft2, paddingTop3);
        } else if (itemCount == 3) {
            layoutChunkResult2 = layoutChunkResult2;
            iHandleFive = handleThree(layoutStateWrapper, layoutChunkResult2, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft2, paddingTop3);
        } else if (itemCount == 4) {
            layoutChunkResult2 = layoutChunkResult2;
            iHandleFive = handleFour(layoutStateWrapper, layoutChunkResult2, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft2, paddingTop3);
        } else if (itemCount == 5) {
            layoutChunkResult2 = layoutChunkResult2;
            iHandleFive = handleFive(layoutStateWrapper, layoutChunkResult2, layoutManagerHelper, z, contentWidth, contentHeight, paddingLeft2, paddingTop3);
        } else {
            iHandleFive = 0;
        }
        layoutChunkResult2.mConsumed = iHandleFive;
        Arrays.fill(this.mChildrenViews, (Object) null);
    }

    private int handleOne(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        int i9 = 0;
        View view = this.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (!Float.isNaN(this.mAspectRatio)) {
            if (z) {
                marginLayoutParams.height = (int) ((i - i3) / this.mAspectRatio);
            } else {
                marginLayoutParams.width = (int) ((i2 - i4) * this.mAspectRatio);
            }
        }
        float viewMainWeight = getViewMainWeight(0);
        if (Float.isNaN(viewMainWeight)) {
            i5 = i - i3;
        } else {
            i5 = (int) ((i - i3) * viewMainWeight);
        }
        if (z) {
            i6 = -1;
        } else {
            i6 = marginLayoutParams.width;
        }
        int childMeasureSpec = layoutManagerHelper.getChildMeasureSpec(i5, i6, !z);
        int i10 = i2 - i4;
        if (z) {
            i7 = marginLayoutParams.height;
        } else {
            i7 = 1073741824;
        }
        layoutManagerHelper.measureChildWithMargins(view, childMeasureSpec, layoutManagerHelper.getChildMeasureSpec(i10, i7, z));
        calculateRect(mainOrientationHelper.getDecoratedMeasurement(view), this.mAreaRect, layoutStateWrapper, layoutManagerHelper);
        Rect rect = this.mAreaRect;
        layoutChildWithMargin(view, rect.left, rect.top, rect.right, rect.bottom, layoutManagerHelper);
        handleStateOnResult(layoutChunkResult, view);
        Rect rect2 = this.mAreaRect;
        int i11 = rect2.bottom - rect2.top;
        if (this.hasHeader) {
            i8 = 0;
        } else {
            i8 = this.mMarginTop + this.mPaddingTop;
        }
        int i12 = i11 + i8;
        if (!this.hasFooter) {
            i9 = this.mMarginBottom + this.mPaddingBottom;
        }
        return i12 + i9;
    }

    private int handleThree(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        OnePlusNLayoutHelper onePlusNLayoutHelper = this;
        int i9 = 0;
        View view3 = onePlusNLayoutHelper.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view = onePlusNLayoutHelper.mChildrenViews[2];
        } else {
            view = onePlusNLayoutHelper.mChildrenViews[1];
        }
        if (layoutManagerHelper.getReverseLayout()) {
            view2 = onePlusNLayoutHelper.mChildrenViews[1];
        } else {
            view2 = onePlusNLayoutHelper.mChildrenViews[2];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        float viewMainWeight = onePlusNLayoutHelper.getViewMainWeight(0);
        float viewMainWeight2 = onePlusNLayoutHelper.getViewMainWeight(1);
        float viewMainWeight3 = onePlusNLayoutHelper.getViewMainWeight(2);
        if (z) {
            if (!Float.isNaN(onePlusNLayoutHelper.mAspectRatio)) {
                marginLayoutParams.height = (int) ((i - i3) / onePlusNLayoutHelper.mAspectRatio);
            }
            marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
            marginLayoutParams3.bottomMargin = marginLayoutParams.bottomMargin;
            marginLayoutParams3.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams3.rightMargin = marginLayoutParams2.rightMargin;
            int i10 = ((((i - i3) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin;
            if (Float.isNaN(viewMainWeight)) {
                i5 = (int) ((i10 / 2.0f) + 0.5f);
            } else {
                i5 = (int) (((i10 * viewMainWeight) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight2)) {
                i6 = i10 - i5;
            } else {
                i6 = (int) (((i10 * viewMainWeight2) / 100.0f) + 0.5d);
            }
            if (Float.isNaN(viewMainWeight3)) {
                i7 = i6;
            } else {
                i7 = (int) (((i10 * viewMainWeight3) / 100.0f) + 0.5d);
            }
            layoutManagerHelper.measureChildWithMargins(view3, View.MeasureSpec.makeMeasureSpec(i5 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams.height, true));
            int measuredHeight = view3.getMeasuredHeight();
            if (Float.isNaN(onePlusNLayoutHelper.mRowWeight)) {
                f = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) / 2.0f;
            } else {
                f = (((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) * onePlusNLayoutHelper.mRowWeight) / 100.0f;
            }
            int i11 = (int) (f + 0.5f);
            int i12 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) - i11;
            layoutManagerHelper.measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(i6 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams2.topMargin + i11 + marginLayoutParams2.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(i7 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams3.topMargin + i12 + marginLayoutParams3.bottomMargin, 1073741824));
            int i13 = 0;
            onePlusNLayoutHelper.calculateRect(Math.max(measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, i11 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin + i12 + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin), onePlusNLayoutHelper.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther = onePlusNLayoutHelper.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view3);
            Rect rect = onePlusNLayoutHelper.mAreaRect;
            onePlusNLayoutHelper.layoutChildWithMargin(view3, rect.left, rect.top, decoratedMeasurementInOther, rect.bottom, layoutManagerHelper);
            int decoratedMeasurementInOther2 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            int i14 = onePlusNLayoutHelper.mAreaRect.top;
            onePlusNLayoutHelper.layoutChildWithMargin(view, decoratedMeasurementInOther, i14, decoratedMeasurementInOther2, view.getMeasuredHeight() + i14 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin, layoutManagerHelper);
            int decoratedMeasurement = onePlusNLayoutHelper.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view2);
            int decoratedMeasurementInOther3 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view2);
            int i15 = onePlusNLayoutHelper.mAreaRect.bottom;
            onePlusNLayoutHelper = onePlusNLayoutHelper;
            onePlusNLayoutHelper.layoutChildWithMargin(view2, decoratedMeasurementInOther, decoratedMeasurement, decoratedMeasurementInOther3, i15, layoutManagerHelper);
            Rect rect2 = onePlusNLayoutHelper.mAreaRect;
            int i16 = rect2.bottom - rect2.top;
            if (onePlusNLayoutHelper.hasHeader) {
                i8 = 0;
            } else {
                i8 = onePlusNLayoutHelper.mMarginTop + onePlusNLayoutHelper.mPaddingTop;
            }
            int i17 = i16 + i8;
            if (!onePlusNLayoutHelper.hasFooter) {
                i13 = onePlusNLayoutHelper.mMarginBottom + onePlusNLayoutHelper.mPaddingBottom;
            }
            i9 = i13 + i17;
        }
        onePlusNLayoutHelper.handleStateOnResult(layoutChunkResult, onePlusNLayoutHelper.mChildrenViews);
        return i9;
    }

    private int handleTwo(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        View view = this.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        View view2 = this.mChildrenViews[1];
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        float viewMainWeight = getViewMainWeight(0);
        float viewMainWeight2 = getViewMainWeight(1);
        if (z) {
            if (!Float.isNaN(this.mAspectRatio)) {
                int i15 = (int) ((i - i3) / this.mAspectRatio);
                marginLayoutParams2.height = i15;
                marginLayoutParams.height = i15;
            }
            marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
            marginLayoutParams2.bottomMargin = marginLayoutParams.bottomMargin;
            int i16 = ((((i - i3) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin;
            if (Float.isNaN(viewMainWeight)) {
                i12 = (int) ((i16 / 2.0f) + 0.5f);
            } else {
                i12 = (int) (((i16 * viewMainWeight) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight2)) {
                i13 = i16 - i12;
            } else {
                i13 = (int) (((i16 * viewMainWeight2) / 100.0f) + 0.5f);
            }
            layoutManagerHelper.measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(i12 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams.height, true));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(i13 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams2.height, true));
            calculateRect(Math.max(mainOrientationHelper.getDecoratedMeasurement(view), mainOrientationHelper.getDecoratedMeasurement(view2)), this.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther = this.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            Rect rect = this.mAreaRect;
            layoutChildWithMargin(view, rect.left, rect.top, decoratedMeasurementInOther, rect.bottom, layoutManagerHelper);
            layoutChildWithMargin(view2, decoratedMeasurementInOther, this.mAreaRect.top, decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view2), this.mAreaRect.bottom, layoutManagerHelper);
            Rect rect2 = this.mAreaRect;
            int i17 = rect2.bottom - rect2.top;
            if (this.hasHeader) {
                i14 = 0;
            } else {
                i14 = this.mMarginTop + this.mPaddingTop;
            }
            i9 = i17 + i14;
            if (this.hasFooter) {
                i7 = 0;
            } else {
                i10 = this.mMarginBottom;
                i11 = this.mPaddingBottom;
                i7 = i10 + i11;
            }
        } else {
            if (!Float.isNaN(this.mAspectRatio)) {
                int i18 = (int) ((i2 - i4) * this.mAspectRatio);
                marginLayoutParams2.width = i18;
                marginLayoutParams.width = i18;
            }
            int i19 = ((((i2 - i4) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) - marginLayoutParams2.topMargin) - marginLayoutParams2.bottomMargin;
            if (Float.isNaN(viewMainWeight)) {
                i5 = (int) ((i19 / 2.0f) + 0.5f);
            } else {
                i5 = (int) (((i19 * viewMainWeight) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight2)) {
                i6 = i19 - i5;
            } else {
                i6 = (int) (((i19 * viewMainWeight2) / 100.0f) + 0.5f);
            }
            layoutManagerHelper.measureChildWithMargins(view, layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentWidth(), marginLayoutParams.width, true), View.MeasureSpec.makeMeasureSpec(i5 + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i6 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin, 1073741824));
            i7 = 0;
            calculateRect(Math.max(mainOrientationHelper.getDecoratedMeasurement(view), mainOrientationHelper.getDecoratedMeasurement(view2)), this.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther2 = this.mAreaRect.top + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            Rect rect3 = this.mAreaRect;
            layoutChildWithMargin(view, rect3.left, rect3.top, rect3.right, decoratedMeasurementInOther2, layoutManagerHelper);
            Rect rect4 = this.mAreaRect;
            layoutChildWithMargin(view2, rect4.left, decoratedMeasurementInOther2, rect4.right, decoratedMeasurementInOther2 + mainOrientationHelper.getDecoratedMeasurementInOther(view2), layoutManagerHelper);
            Rect rect5 = this.mAreaRect;
            int i20 = rect5.right - rect5.left;
            if (this.hasHeader) {
                i8 = 0;
            } else {
                i8 = this.mMarginLeft + this.mPaddingRight;
            }
            i9 = i20 + i8;
            if (!this.hasFooter) {
                i10 = this.mMarginRight;
                i11 = this.mPaddingRight;
                i7 = i10 + i11;
            }
        }
        int i21 = i9 + i7;
        handleStateOnResult(layoutChunkResult, this.mChildrenViews);
        return i21;
    }

    private int handleFive(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2;
        View view3;
        View view4;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        int i9;
        float f2;
        int i10;
        int i11;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        OnePlusNLayoutHelper onePlusNLayoutHelper = this;
        View view5 = onePlusNLayoutHelper.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view5.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view = onePlusNLayoutHelper.mChildrenViews[4];
        } else {
            view = onePlusNLayoutHelper.mChildrenViews[1];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view2 = onePlusNLayoutHelper.mChildrenViews[3];
        } else {
            view2 = onePlusNLayoutHelper.mChildrenViews[2];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view3 = onePlusNLayoutHelper.mChildrenViews[2];
        } else {
            view3 = onePlusNLayoutHelper.mChildrenViews[3];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
        boolean reverseLayout = layoutManagerHelper.getReverseLayout();
        View[] viewArr = onePlusNLayoutHelper.mChildrenViews;
        if (reverseLayout) {
            view4 = viewArr[1];
        } else {
            view4 = viewArr[4];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
        float viewMainWeight = onePlusNLayoutHelper.getViewMainWeight(0);
        float viewMainWeight2 = onePlusNLayoutHelper.getViewMainWeight(1);
        float viewMainWeight3 = onePlusNLayoutHelper.getViewMainWeight(2);
        float viewMainWeight4 = onePlusNLayoutHelper.getViewMainWeight(3);
        float viewMainWeight5 = onePlusNLayoutHelper.getViewMainWeight(4);
        if (z) {
            marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
            int i12 = marginLayoutParams.bottomMargin;
            marginLayoutParams4.bottomMargin = i12;
            marginLayoutParams3.bottomMargin = i12;
            marginLayoutParams3.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams4.rightMargin = marginLayoutParams2.rightMargin;
            marginLayoutParams5.rightMargin = marginLayoutParams2.rightMargin;
            if (!Float.isNaN(onePlusNLayoutHelper.mAspectRatio)) {
                marginLayoutParams.height = (int) ((i - i3) / onePlusNLayoutHelper.mAspectRatio);
            }
            int i13 = ((((i - i3) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin;
            if (Float.isNaN(viewMainWeight)) {
                f = i13 / 2.0f;
            } else {
                f = (i13 * viewMainWeight) / 100.0f;
            }
            int i14 = (int) (f + 0.5f);
            if (Float.isNaN(viewMainWeight2)) {
                i6 = i13 - i14;
            } else {
                i6 = (int) (((i13 * viewMainWeight2) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight3)) {
                i7 = (int) ((((i6 - marginLayoutParams3.rightMargin) - marginLayoutParams4.leftMargin) / 3.0f) + 0.5f);
            } else {
                i7 = (int) (((i13 * viewMainWeight3) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight4)) {
                i8 = (int) ((((i6 - marginLayoutParams3.rightMargin) - marginLayoutParams4.leftMargin) / 3.0f) + 0.5f);
            } else {
                i8 = (int) (((i13 * viewMainWeight4) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight5)) {
                i9 = (((i6 - marginLayoutParams3.rightMargin) - marginLayoutParams4.leftMargin) - i7) - i8;
            } else {
                i9 = (int) (((i13 * viewMainWeight5) / 100.0f) + 0.5f);
            }
            layoutManagerHelper.measureChildWithMargins(view5, View.MeasureSpec.makeMeasureSpec(i14 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams.height, true));
            int measuredHeight = view5.getMeasuredHeight();
            if (Float.isNaN(onePlusNLayoutHelper.mRowWeight)) {
                f2 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) / 2.0f;
            } else {
                f2 = (((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) * onePlusNLayoutHelper.mRowWeight) / 100.0f;
            }
            int i15 = (int) (f2 + 0.5f);
            int i16 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) - i15;
            layoutManagerHelper.measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(i6 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams2.topMargin + i15 + marginLayoutParams2.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(i7 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams3.topMargin + i16 + marginLayoutParams3.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view3, View.MeasureSpec.makeMeasureSpec(i8 + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams4.topMargin + i16 + marginLayoutParams4.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view4, View.MeasureSpec.makeMeasureSpec(i9 + marginLayoutParams5.leftMargin + marginLayoutParams5.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams5.topMargin + i16 + marginLayoutParams5.bottomMargin, 1073741824));
            onePlusNLayoutHelper.calculateRect(Math.max(measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, i15 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin + Math.max(marginLayoutParams3.topMargin + i16 + marginLayoutParams3.bottomMargin, i16 + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin)), onePlusNLayoutHelper.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther = onePlusNLayoutHelper.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view5);
            Rect rect = onePlusNLayoutHelper.mAreaRect;
            onePlusNLayoutHelper.layoutChildWithMargin(view5, rect.left, rect.top, decoratedMeasurementInOther, rect.bottom, layoutManagerHelper);
            int decoratedMeasurementInOther2 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            int i17 = onePlusNLayoutHelper.mAreaRect.top;
            onePlusNLayoutHelper.layoutChildWithMargin(view, decoratedMeasurementInOther, i17, decoratedMeasurementInOther2, i17 + mainOrientationHelper.getDecoratedMeasurement(view), layoutManagerHelper);
            int decoratedMeasurementInOther3 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view2);
            int decoratedMeasurement = onePlusNLayoutHelper.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view2);
            int i18 = onePlusNLayoutHelper.mAreaRect.bottom;
            onePlusNLayoutHelper = onePlusNLayoutHelper;
            onePlusNLayoutHelper.layoutChildWithMargin(view2, decoratedMeasurementInOther, decoratedMeasurement, decoratedMeasurementInOther3, i18, layoutManagerHelper);
            int decoratedMeasurementInOther4 = decoratedMeasurementInOther3 + mainOrientationHelper.getDecoratedMeasurementInOther(view3);
            onePlusNLayoutHelper.layoutChildWithMargin(view3, decoratedMeasurementInOther3, onePlusNLayoutHelper.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view3), decoratedMeasurementInOther3 + mainOrientationHelper.getDecoratedMeasurementInOther(view3), onePlusNLayoutHelper.mAreaRect.bottom, layoutManagerHelper);
            onePlusNLayoutHelper.layoutChildWithMargin(view4, decoratedMeasurementInOther4, onePlusNLayoutHelper.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view4), decoratedMeasurementInOther4 + mainOrientationHelper.getDecoratedMeasurementInOther(view4), onePlusNLayoutHelper.mAreaRect.bottom, layoutManagerHelper);
            Rect rect2 = onePlusNLayoutHelper.mAreaRect;
            int i19 = rect2.bottom - rect2.top;
            if (onePlusNLayoutHelper.hasHeader) {
                i10 = 0;
            } else {
                i10 = onePlusNLayoutHelper.mMarginTop + onePlusNLayoutHelper.mPaddingTop;
            }
            int i20 = i19 + i10;
            if (onePlusNLayoutHelper.hasFooter) {
                i11 = 0;
            } else {
                i11 = onePlusNLayoutHelper.mMarginBottom + onePlusNLayoutHelper.mPaddingBottom;
            }
            i5 = i11 + i20;
        } else {
            i5 = 0;
        }
        onePlusNLayoutHelper.handleStateOnResult(layoutChunkResult, onePlusNLayoutHelper.mChildrenViews);
        return i5;
    }

    private int handleFour(VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2;
        float f;
        int i5;
        int i6;
        int i7;
        float f2;
        int i8;
        int i9;
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        int i10 = 0;
        View view3 = this.mChildrenViews[0];
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view = this.mChildrenViews[3];
        } else {
            view = this.mChildrenViews[1];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        View view4 = this.mChildrenViews[2];
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
        if (layoutManagerHelper.getReverseLayout()) {
            view2 = this.mChildrenViews[1];
        } else {
            view2 = this.mChildrenViews[3];
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        float viewMainWeight = getViewMainWeight(0);
        float viewMainWeight2 = getViewMainWeight(1);
        float viewMainWeight3 = getViewMainWeight(2);
        float viewMainWeight4 = getViewMainWeight(3);
        if (z) {
            marginLayoutParams2.topMargin = marginLayoutParams.topMargin;
            int i11 = marginLayoutParams.bottomMargin;
            marginLayoutParams4.bottomMargin = i11;
            marginLayoutParams3.bottomMargin = i11;
            marginLayoutParams3.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams4.rightMargin = marginLayoutParams2.rightMargin;
            if (!Float.isNaN(this.mAspectRatio)) {
                marginLayoutParams.height = (int) ((i - i3) / this.mAspectRatio);
            }
            int i12 = ((((i - i3) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin) - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin;
            if (Float.isNaN(viewMainWeight)) {
                f = i12 / 2.0f;
            } else {
                f = (i12 * viewMainWeight) / 100.0f;
            }
            int i13 = (int) (f + 0.5f);
            if (Float.isNaN(viewMainWeight2)) {
                i5 = i12 - i13;
            } else {
                i5 = (int) (((i12 * viewMainWeight2) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight3)) {
                i6 = (int) ((((i5 - marginLayoutParams3.rightMargin) - marginLayoutParams4.leftMargin) / 2.0f) + 0.5f);
            } else {
                i6 = (int) (((i12 * viewMainWeight3) / 100.0f) + 0.5f);
            }
            if (Float.isNaN(viewMainWeight4)) {
                i7 = ((i5 - marginLayoutParams3.rightMargin) - marginLayoutParams4.leftMargin) - i6;
            } else {
                i7 = (int) (((i12 * viewMainWeight4) / 100.0f) + 0.5f);
            }
            layoutManagerHelper.measureChildWithMargins(view3, View.MeasureSpec.makeMeasureSpec(i13 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, 1073741824), layoutManagerHelper.getChildMeasureSpec(layoutManagerHelper.getContentHeight(), marginLayoutParams.height, true));
            int measuredHeight = view3.getMeasuredHeight();
            if (Float.isNaN(this.mRowWeight)) {
                f2 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) / 2.0f;
            } else {
                f2 = (((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) * this.mRowWeight) / 100.0f;
            }
            int i14 = (int) (f2 + 0.5f);
            int i15 = ((measuredHeight - marginLayoutParams2.bottomMargin) - marginLayoutParams3.topMargin) - i14;
            layoutManagerHelper.measureChildWithMargins(view, View.MeasureSpec.makeMeasureSpec(i5 + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams2.topMargin + i14 + marginLayoutParams2.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view4, View.MeasureSpec.makeMeasureSpec(i6 + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams3.topMargin + i15 + marginLayoutParams3.bottomMargin, 1073741824));
            layoutManagerHelper.measureChildWithMargins(view2, View.MeasureSpec.makeMeasureSpec(i7 + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams4.topMargin + i15 + marginLayoutParams4.bottomMargin, 1073741824));
            calculateRect(Math.max(measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, i14 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin + Math.max(marginLayoutParams3.topMargin + i15 + marginLayoutParams3.bottomMargin, i15 + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin)), this.mAreaRect, layoutStateWrapper, layoutManagerHelper);
            int decoratedMeasurementInOther = this.mAreaRect.left + mainOrientationHelper.getDecoratedMeasurementInOther(view3);
            Rect rect = this.mAreaRect;
            layoutChildWithMargin(view3, rect.left, rect.top, decoratedMeasurementInOther, rect.bottom, layoutManagerHelper);
            int decoratedMeasurementInOther2 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view);
            int i16 = this.mAreaRect.top;
            layoutChildWithMargin(view, decoratedMeasurementInOther, i16, decoratedMeasurementInOther2, i16 + mainOrientationHelper.getDecoratedMeasurement(view), layoutManagerHelper);
            int decoratedMeasurementInOther3 = decoratedMeasurementInOther + mainOrientationHelper.getDecoratedMeasurementInOther(view4);
            layoutChildWithMargin(view4, decoratedMeasurementInOther, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view4), decoratedMeasurementInOther3, this.mAreaRect.bottom, layoutManagerHelper);
            layoutChildWithMargin(view2, decoratedMeasurementInOther3, this.mAreaRect.bottom - mainOrientationHelper.getDecoratedMeasurement(view2), decoratedMeasurementInOther3 + mainOrientationHelper.getDecoratedMeasurementInOther(view2), this.mAreaRect.bottom, layoutManagerHelper);
            Rect rect2 = this.mAreaRect;
            int i17 = rect2.bottom - rect2.top;
            if (this.hasHeader) {
                i8 = 0;
            } else {
                i8 = this.mMarginTop + this.mPaddingTop;
            }
            int i18 = i17 + i8;
            if (this.hasFooter) {
                i9 = 0;
            } else {
                i9 = this.mMarginBottom + this.mPaddingBottom;
            }
            i10 = i9 + i18;
        }
        handleStateOnResult(layoutChunkResult, this.mChildrenViews);
        return i10;
    }

    private int handleFooter(View view, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (view == null) {
            return 0;
        }
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i7 = i - i3;
        if (z) {
            i5 = -1;
        } else {
            i5 = marginLayoutParams.width;
        }
        int childMeasureSpec = layoutManagerHelper.getChildMeasureSpec(i7, i5, !z);
        int i8 = i2 - i4;
        if (z) {
            i6 = marginLayoutParams.height;
        } else {
            i6 = 1073741824;
        }
        layoutManagerHelper.measureChildWithMargins(view, childMeasureSpec, layoutManagerHelper.getChildMeasureSpec(i8, i6, z));
        return mainOrientationHelper.getDecoratedMeasurement(view);
    }

    private int handleHeader(View view, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (view == null) {
            return 0;
        }
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i7 = i - i3;
        if (z) {
            i5 = -1;
        } else {
            i5 = marginLayoutParams.width;
        }
        int childMeasureSpec = layoutManagerHelper.getChildMeasureSpec(i7, i5, !z);
        int i8 = i2 - i4;
        if (z) {
            i6 = marginLayoutParams.height;
        } else {
            i6 = 1073741824;
        }
        layoutManagerHelper.measureChildWithMargins(view, childMeasureSpec, layoutManagerHelper.getChildMeasureSpec(i8, i6, z));
        return mainOrientationHelper.getDecoratedMeasurement(view);
    }
}
