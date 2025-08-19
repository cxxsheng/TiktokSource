package com.alibaba.android.vlayout;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes46.dex */
public abstract class OrientationHelperEx {
    public int mLastTotalSpace;
    public final ExposeLinearLayoutManagerEx mLayoutManager;

    public abstract int getDecoratedEnd(View view);

    public abstract int getDecoratedEndInOther(View view);

    public abstract int getDecoratedMeasurement(View view);

    public abstract int getDecoratedMeasurementInOther(View view);

    public abstract int getDecoratedStart(View view);

    public abstract int getDecoratedStartInOther(View view);

    public abstract int getDecorationSpaceEnd(View view);

    public abstract int getDecorationSpaceStart(View view);

    public abstract int getEnd();

    public abstract int getEndAfterPadding();

    public abstract int getEndPadding();

    public abstract int getStartAfterPadding();

    public abstract int getTotalSpace();

    public abstract void offsetChild(View view, int i);

    public abstract void offsetChildren(int i);

    public void onLayoutComplete() {
        this.mLastTotalSpace = getTotalSpace();
    }

    public int getTotalSpaceChange() {
        if (Integer.MIN_VALUE == this.mLastTotalSpace) {
            return 0;
        }
        return getTotalSpace() - this.mLastTotalSpace;
    }

    public static OrientationHelperEx createHorizontalHelper(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
        return new OrientationHelperEx(exposeLinearLayoutManagerEx) { // from class: com.alibaba.android.vlayout.OrientationHelperEx.1
            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getEnd() {
                return this.mLayoutManager.getWidth();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getEndPadding() {
                return this.mLayoutManager.getPaddingRight();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getStartAfterPadding() {
                return this.mLayoutManager.getPaddingLeft();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getEndAfterPadding() {
                return this.mLayoutManager.getWidth() - this.mLayoutManager.getPaddingRight();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getTotalSpace() {
                return (this.mLayoutManager.getWidth() - this.mLayoutManager.getPaddingLeft()) - this.mLayoutManager.getPaddingRight();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public void offsetChildren(int i) {
                this.mLayoutManager.offsetChildrenHorizontal(i);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedEnd(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedRight(view) + marginLayoutParams.rightMargin;
                }
                return this.mLayoutManager.getDecoratedRight(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedEndInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedBottom(view) + marginLayoutParams.bottomMargin;
                }
                return this.mLayoutManager.getDecoratedBottom(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedMeasurementInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                return this.mLayoutManager.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedStart(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedLeft(view) - marginLayoutParams.leftMargin;
                }
                return this.mLayoutManager.getDecoratedLeft(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedStartInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedTop(view) - marginLayoutParams.topMargin;
                }
                return this.mLayoutManager.getDecoratedTop(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecorationSpaceEnd(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getRightDecorationWidth(view) + marginLayoutParams.rightMargin;
                }
                return this.mLayoutManager.getRightDecorationWidth(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecorationSpaceStart(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getLeftDecorationWidth(view) + marginLayoutParams.leftMargin;
                }
                return this.mLayoutManager.getLeftDecorationWidth(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedMeasurement(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                }
                return this.mLayoutManager.getDecoratedMeasuredWidth(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public void offsetChild(View view, int i) {
                view.offsetLeftAndRight(i);
            }
        };
    }

    public static OrientationHelperEx createVerticalHelper(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
        return new OrientationHelperEx(exposeLinearLayoutManagerEx) { // from class: com.alibaba.android.vlayout.OrientationHelperEx.2
            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getEnd() {
                return this.mLayoutManager.getHeight();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getEndPadding() {
                return this.mLayoutManager.getPaddingBottom();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getStartAfterPadding() {
                return this.mLayoutManager.getPaddingTop();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getEndAfterPadding() {
                return this.mLayoutManager.getHeight() - this.mLayoutManager.getPaddingBottom();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getTotalSpace() {
                return (this.mLayoutManager.getHeight() - this.mLayoutManager.getPaddingTop()) - this.mLayoutManager.getPaddingBottom();
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public void offsetChildren(int i) {
                this.mLayoutManager.offsetChildrenVertical(i);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedEnd(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedBottom(view) + marginLayoutParams.bottomMargin;
                }
                return this.mLayoutManager.getDecoratedBottom(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedEndInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedRight(view) + marginLayoutParams.rightMargin;
                }
                return this.mLayoutManager.getDecoratedRight(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedMeasurementInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                return this.mLayoutManager.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedStart(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedTop(view) - marginLayoutParams.topMargin;
                }
                return this.mLayoutManager.getDecoratedTop(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedStartInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedLeft(view) - marginLayoutParams.leftMargin;
                }
                return this.mLayoutManager.getDecoratedLeft(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecorationSpaceEnd(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getBottomDecorationHeight(view) + marginLayoutParams.bottomMargin;
                }
                return this.mLayoutManager.getBottomDecorationHeight(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecorationSpaceStart(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getTopDecorationHeight(view) + marginLayoutParams.topMargin;
                }
                return this.mLayoutManager.getTopDecorationHeight(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public int getDecoratedMeasurement(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (!this.mLayoutManager.isEnableMarginOverLap()) {
                    return this.mLayoutManager.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                }
                return this.mLayoutManager.getDecoratedMeasuredHeight(view);
            }

            @Override // com.alibaba.android.vlayout.OrientationHelperEx
            public void offsetChild(View view, int i) {
                view.offsetTopAndBottom(i);
            }
        };
    }

    public OrientationHelperEx(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx) {
        this.mLastTotalSpace = Integer.MIN_VALUE;
        this.mLayoutManager = exposeLinearLayoutManagerEx;
    }

    public static OrientationHelperEx createOrientationHelper(ExposeLinearLayoutManagerEx exposeLinearLayoutManagerEx, int i) {
        if (i != 0) {
            if (i == 1) {
                return createVerticalHelper(exposeLinearLayoutManagerEx);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return createHorizontalHelper(exposeLinearLayoutManagerEx);
    }
}
