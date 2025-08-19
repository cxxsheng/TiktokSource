package com.alibaba.android.vlayout.layout;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.LayoutManagerHelper;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.android.vlayout.settings.StickyLayoutMeasureOptSettings;
import com.alibaba.android.vlayout.settings.StickySupportItemGapSettings;

/* loaded from: classes46.dex */
public class StickyLayoutHelper extends FixAreaLayoutHelper {
    public boolean isLastStatusSticking;
    public int mDividerHeight;
    public boolean mDoNormalHandle;
    public View mFixView;
    public int mOffset;
    public int mPos;
    public Stackable mStackable;
    public boolean mStickyStart;
    public StickyListener stickyListener;

    public interface Stackable {
        boolean enable();
    }

    public interface StickyListener {
        void onSticky(int i, View view);

        void onUnSticky(int i, View view);
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public boolean requireLayoutView() {
        return false;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public View getFixedView() {
        return this.mFixView;
    }

    public StickyLayoutHelper() {
        this(true);
    }

    public boolean isStickyNow() {
        if (!this.mDoNormalHandle && this.mFixView != null) {
            return true;
        }
        return false;
    }

    public void setOffset(int i) {
        this.mOffset = i;
    }

    public void setStackable(Stackable stackable) {
        this.mStackable = stackable;
    }

    public void setStickyListener(StickyListener stickyListener) {
        this.stickyListener = stickyListener;
    }

    public void setStickyStart(boolean z) {
        this.mStickyStart = z;
    }

    public void setDividerHeight(int i) {
        if (i < 0) {
            i = 0;
        }
        this.mDividerHeight = i;
    }

    public StickyLayoutHelper(boolean z) {
        this.mPos = -1;
        this.mStickyStart = z;
        setItemCount(1);
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void setItemCount(int i) {
        if (i > 0) {
            super.setItemCount(1);
        } else {
            super.setItemCount(0);
        }
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    public void onClear(LayoutManagerHelper layoutManagerHelper) {
        super.onClear(layoutManagerHelper);
        View view = this.mFixView;
        if (view != null) {
            layoutManagerHelper.recycleView(view);
            layoutManagerHelper.removeChildView(this.mFixView);
            this.mFixView = null;
        }
    }

    private int getExtraTopOffset(LayoutManagerHelper layoutManagerHelper) {
        View fixedView;
        Stackable stackable = this.mStackable;
        int height = 0;
        if (stackable != null && stackable.enable() && (layoutManagerHelper instanceof VirtualLayoutManager)) {
            for (LayoutHelper layoutHelper : ((VirtualLayoutManager) layoutManagerHelper).getLayoutHelpers()) {
                if (layoutHelper.isFixLayout() && ((Integer) layoutHelper.getRange().getUpper()).intValue() < ((Integer) getRange().getLower()).intValue() && (fixedView = layoutHelper.getFixedView()) != null) {
                    height += fixedView.getHeight();
                }
            }
        }
        return height;
    }

    @Override // com.alibaba.android.vlayout.LayoutHelper
    public void onRangeChange(int i, int i2) {
        this.mPos = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void doMeasure(android.view.View r13, com.alibaba.android.vlayout.LayoutManagerHelper r14) {
        /*
            r12 = this;
            android.view.ViewGroup$LayoutParams r7 = r13.getLayoutParams()
            com.alibaba.android.vlayout.VirtualLayoutManager$LayoutParams r7 = (com.alibaba.android.vlayout.VirtualLayoutManager.LayoutParams) r7
            int r0 = r14.getOrientation()
            r1 = 0
            r5 = 1
            if (r0 != r5) goto L7b
            r3 = 1
        Lf:
            int r6 = r14.getContentWidth()
            int r0 = r14.getPaddingLeft()
            int r6 = r6 - r0
            int r0 = r14.getPaddingRight()
            int r6 = r6 - r0
            int r0 = r12.getHorizontalMargin()
            int r6 = r6 - r0
            int r2 = r14.getContentHeight()
            int r0 = r14.getPaddingTop()
            int r2 = r2 - r0
            int r0 = r14.getPaddingBottom()
            int r2 = r2 - r0
            int r0 = r12.getVerticalMargin()
            int r2 = r2 - r0
            float r8 = r7.mAspectRatio
            r10 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            r4 = 1073741824(0x40000000, float:2.0)
            r9 = 0
            if (r3 == 0) goto L7d
            int r0 = r7.width
            int r3 = r14.getChildMeasureSpec(r6, r0, r1)
            boolean r0 = java.lang.Float.isNaN(r8)
            if (r0 != 0) goto L5c
            int r0 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r0 <= 0) goto L5c
            float r1 = (float) r6
            float r1 = r1 / r8
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
        L58:
            r14.measureChildWithMargins(r13, r3, r0)
            return
        L5c:
            float r0 = r12.mAspectRatio
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L74
            float r1 = r12.mAspectRatio
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 <= 0) goto L74
            float r0 = (float) r6
            float r0 = r0 / r1
            double r1 = (double) r0
            double r1 = r1 + r10
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L58
        L74:
            int r0 = r7.height
            int r0 = r14.getChildMeasureSpec(r2, r0, r5)
            goto L58
        L7b:
            r3 = 0
            goto Lf
        L7d:
            int r0 = r7.height
            int r3 = r14.getChildMeasureSpec(r2, r0, r1)
            boolean r0 = java.lang.Float.isNaN(r8)
            if (r0 != 0) goto L9a
            int r0 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r0 <= 0) goto L9a
            float r0 = (float) r2
            float r0 = r0 * r8
            double r1 = (double) r0
            double r1 = r1 + r10
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
        L96:
            r14.measureChildWithMargins(r13, r0, r3)
            return
        L9a:
            float r0 = r12.mAspectRatio
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb2
            float r1 = r12.mAspectRatio
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 <= 0) goto Lb2
            float r0 = (float) r2
            float r0 = r0 * r1
            double r1 = (double) r0
            double r1 = r1 + r10
            int r0 = (int) r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L96
        Lb2:
            int r0 = r7.width
            int r0 = r14.getChildMeasureSpec(r6, r0, r5)
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.StickyLayoutHelper.doMeasure(android.view.View, com.alibaba.android.vlayout.LayoutManagerHelper):void");
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void beforeLayout(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        super.beforeLayout(recycler, state, layoutManagerHelper);
        View view = this.mFixView;
        if (view != null && layoutManagerHelper.isViewHolderUpdated(view)) {
            layoutManagerHelper.removeChildView(this.mFixView);
            recycler.recycleView(this.mFixView);
            this.mFixView = null;
        }
        this.mDoNormalHandle = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void fixLayoutStateFromAbnormal2Normal(com.alibaba.android.vlayout.OrientationHelperEx r6, androidx.recyclerview.widget.RecyclerView.Recycler r7, int r8, int r9, com.alibaba.android.vlayout.LayoutManagerHelper r10) {
        /*
            r5 = this;
            boolean r0 = com.alibaba.android.vlayout.VirtualLayoutManager.sDebuggable
            android.view.View r0 = r5.mFixView
            if (r0 == 0) goto L3c
            boolean r0 = r5.mStickyStart
            r3 = 1
            if (r0 == 0) goto L50
            int r4 = r10.getChildCount()
            int r4 = r4 - r3
        L10:
            if (r4 < 0) goto L3c
            android.view.View r2 = r10.getChildAt(r4)
            int r1 = r10.getPosition(r2)
            int r0 = r5.mPos
            if (r1 >= r0) goto L4d
            int r2 = r6.getDecoratedEnd(r2)
            com.alibaba.android.vlayout.LayoutHelper r1 = r10.findLayoutHelperByPosition(r1)
            boolean r0 = r1 instanceof com.alibaba.android.vlayout.layout.RangeGridLayoutHelper
            if (r0 == 0) goto L3d
            com.alibaba.android.vlayout.layout.RangeGridLayoutHelper r1 = (com.alibaba.android.vlayout.layout.RangeGridLayoutHelper) r1
            int r0 = r1.getBorderEndSpace(r10)
        L30:
            int r2 = r2 + r0
        L31:
            int r1 = r5.mOffset
            com.alibaba.android.vlayout.layout.FixAreaAdjuster r0 = r5.mAdjuster
            int r0 = r0.top
            int r1 = r1 + r0
            if (r2 < r1) goto L3c
            r5.mDoNormalHandle = r3
        L3c:
            return
        L3d:
            boolean r0 = r1 instanceof com.alibaba.android.vlayout.layout.MarginLayoutHelper
            if (r0 == 0) goto L31
            com.alibaba.android.vlayout.layout.MarginLayoutHelper r1 = (com.alibaba.android.vlayout.layout.MarginLayoutHelper) r1
            int r0 = r1.getMarginBottom()
            int r2 = r2 + r0
            int r0 = r1.getPaddingBottom()
            goto L30
        L4d:
            int r4 = r4 + (-1)
            goto L10
        L50:
            r4 = 0
        L51:
            int r0 = r10.getChildCount()
            if (r4 >= r0) goto L3c
            android.view.View r2 = r10.getChildAt(r4)
            int r1 = r10.getPosition(r2)
            int r0 = r5.mPos
            if (r1 <= r0) goto L92
            int r2 = r6.getDecoratedStart(r2)
            com.alibaba.android.vlayout.LayoutHelper r1 = r10.findLayoutHelperByPosition(r1)
            boolean r0 = r1 instanceof com.alibaba.android.vlayout.layout.RangeGridLayoutHelper
            if (r0 == 0) goto L82
            com.alibaba.android.vlayout.layout.RangeGridLayoutHelper r1 = (com.alibaba.android.vlayout.layout.RangeGridLayoutHelper) r1
            int r0 = r1.getBorderStartSpace(r10)
        L75:
            int r2 = r2 - r0
        L76:
            int r1 = r5.mOffset
            com.alibaba.android.vlayout.layout.FixAreaAdjuster r0 = r5.mAdjuster
            int r0 = r0.bottom
            int r1 = r1 + r0
            if (r2 < r1) goto L3c
            r5.mDoNormalHandle = r3
            return
        L82:
            boolean r0 = r1 instanceof com.alibaba.android.vlayout.layout.MarginLayoutHelper
            if (r0 == 0) goto L76
            com.alibaba.android.vlayout.layout.MarginLayoutHelper r1 = (com.alibaba.android.vlayout.layout.MarginLayoutHelper) r1
            int r0 = r1.getMarginTop()
            int r2 = r2 - r0
            int r0 = r1.getPaddingTop()
            goto L75
        L92:
            int r4 = r4 + 1
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.StickyLayoutHelper.fixLayoutStateFromAbnormal2Normal(com.alibaba.android.vlayout.OrientationHelperEx, androidx.recyclerview.widget.RecyclerView$Recycler, int, int, com.alibaba.android.vlayout.LayoutManagerHelper):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void layoutViews(androidx.recyclerview.widget.RecyclerView.Recycler r17, androidx.recyclerview.widget.RecyclerView.State r18, com.alibaba.android.vlayout.VirtualLayoutManager.LayoutStateWrapper r19, com.alibaba.android.vlayout.layout.LayoutChunkResult r20, com.alibaba.android.vlayout.LayoutManagerHelper r21) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.StickyLayoutHelper.layoutViews(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, com.alibaba.android.vlayout.VirtualLayoutManager$LayoutStateWrapper, com.alibaba.android.vlayout.layout.LayoutChunkResult, com.alibaba.android.vlayout.LayoutManagerHelper):void");
    }

    @Override // com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public void afterLayout(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
        int i4;
        int i5 = i3;
        super.afterLayout(recycler, state, i, i2, i5, layoutManagerHelper);
        if (!StickySupportItemGapSettings.isOpen() || !isValidScrolled(i5)) {
            i5 = 0;
        }
        if (this.mPos < 0) {
            return;
        }
        OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
        if (!this.mDoNormalHandle && (i4 = this.mPos) >= i && i4 <= i2) {
            fixLayoutStateFromAbnormal2Normal(mainOrientationHelper, recycler, i, i2, layoutManagerHelper);
        }
        if (this.mDoNormalHandle || state.isPreLayout()) {
            state.isPreLayout();
            View view = this.mFixView;
            if (view != null) {
                layoutManagerHelper.removeChildView(view);
            } else {
                return;
            }
        }
        View view2 = this.mFixView;
        if (!this.mDoNormalHandle && view2 != null) {
            if (view2.getParent() == null) {
                layoutManagerHelper.addFixedView(this.mFixView);
            } else {
                fixLayoutStateInCase1(mainOrientationHelper, recycler, i, i2, layoutManagerHelper, i5);
            }
        } else {
            fixLayoutStateInCase2(mainOrientationHelper, recycler, i, i2, layoutManagerHelper, i5);
        }
        if (this.stickyListener != null) {
            if (this.isLastStatusSticking && !isStickyNow()) {
                this.stickyListener.onUnSticky(this.mPos, view2);
                this.isLastStatusSticking = false;
            } else {
                if (this.isLastStatusSticking || !isStickyNow()) {
                    return;
                }
                this.stickyListener.onSticky(this.mPos, this.mFixView);
                this.isLastStatusSticking = true;
            }
        }
    }

    private void fixLayoutStateInCase1(OrientationHelperEx orientationHelperEx, RecyclerView.Recycler recycler, int i, int i2, LayoutManagerHelper layoutManagerHelper, int i3) {
        boolean z;
        int i4;
        int i5;
        int paddingTop;
        int decoratedMeasurementInOther;
        int endAfterPadding;
        int startAfterPadding;
        View childAt;
        int paddingTop2;
        int childCount;
        int decoratedStart;
        int paddingBottom;
        if (!this.mStickyStart ? i > this.mPos : i2 < this.mPos) {
            layoutManagerHelper.removeChildView(this.mFixView);
            layoutManagerHelper.recycleView(this.mFixView);
            this.mFixView = null;
            return;
        }
        if (this.mFixView != null && StickyLayoutMeasureOptSettings.isOpen()) {
            doMeasure(this.mFixView, layoutManagerHelper);
        }
        int decoratedMeasurement = orientationHelperEx.getDecoratedMeasurement(this.mFixView);
        int decoratedEnd = 0;
        if (layoutManagerHelper.getOrientation() == 1) {
            z = true;
        } else {
            z = false;
        }
        int extraTopOffset = getExtraTopOffset(layoutManagerHelper);
        if (z) {
            i4 = this.mAdjuster.top + extraTopOffset;
        } else {
            i4 = this.mAdjuster.left;
        }
        FixAreaAdjuster fixAreaAdjuster = this.mAdjuster;
        if (z) {
            i5 = fixAreaAdjuster.bottom;
        } else {
            i5 = fixAreaAdjuster.right;
        }
        int i6 = -1;
        if (z) {
            if (layoutManagerHelper.isDoLayoutRTL()) {
                endAfterPadding = layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight();
                startAfterPadding = endAfterPadding - orientationHelperEx.getDecoratedMeasurementInOther(this.mFixView);
            } else {
                startAfterPadding = layoutManagerHelper.getPaddingLeft();
                endAfterPadding = orientationHelperEx.getDecoratedMeasurementInOther(this.mFixView) + startAfterPadding;
            }
            if (this.mStickyStart) {
                childCount = layoutManagerHelper.getChildCount() - 1;
                childAt = null;
                while (childCount >= 0) {
                    childAt = layoutManagerHelper.getChildAt(childCount);
                    int position = layoutManagerHelper.getPosition(childAt);
                    if (position < this.mPos) {
                        paddingTop = orientationHelperEx.getDecoratedEnd(childAt);
                        LayoutHelper layoutHelperFindLayoutHelperByPosition = layoutManagerHelper.findLayoutHelperByPosition(position);
                        if (layoutHelperFindLayoutHelperByPosition instanceof RangeGridLayoutHelper) {
                            paddingBottom = ((RangeGridLayoutHelper) layoutHelperFindLayoutHelperByPosition).getBorderEndSpace(layoutManagerHelper);
                        } else {
                            if (layoutHelperFindLayoutHelperByPosition instanceof MarginLayoutHelper) {
                                MarginLayoutHelper marginLayoutHelper = (MarginLayoutHelper) layoutHelperFindLayoutHelperByPosition;
                                paddingTop += marginLayoutHelper.getMarginBottom();
                                paddingBottom = marginLayoutHelper.getPaddingBottom();
                            }
                            decoratedMeasurementInOther = paddingTop + decoratedMeasurement;
                            this.mDoNormalHandle = true;
                            i6 = childCount;
                        }
                        paddingTop += paddingBottom;
                        decoratedMeasurementInOther = paddingTop + decoratedMeasurement;
                        this.mDoNormalHandle = true;
                        i6 = childCount;
                    } else {
                        childCount--;
                    }
                }
                paddingTop = 0;
                decoratedMeasurementInOther = 0;
            } else {
                childAt = null;
                for (int i7 = 0; i7 < layoutManagerHelper.getChildCount(); i7++) {
                    childAt = layoutManagerHelper.getChildAt(i7);
                    int position2 = layoutManagerHelper.getPosition(childAt);
                    if (position2 > this.mPos) {
                        decoratedMeasurementInOther = orientationHelperEx.getDecoratedStart(childAt);
                        LayoutHelper layoutHelperFindLayoutHelperByPosition2 = layoutManagerHelper.findLayoutHelperByPosition(position2);
                        if (layoutHelperFindLayoutHelperByPosition2 instanceof RangeGridLayoutHelper) {
                            paddingTop2 = ((RangeGridLayoutHelper) layoutHelperFindLayoutHelperByPosition2).getBorderStartSpace(layoutManagerHelper);
                        } else {
                            if (layoutHelperFindLayoutHelperByPosition2 instanceof MarginLayoutHelper) {
                                MarginLayoutHelper marginLayoutHelper2 = (MarginLayoutHelper) layoutHelperFindLayoutHelperByPosition2;
                                decoratedMeasurementInOther -= marginLayoutHelper2.getMarginTop();
                                paddingTop2 = marginLayoutHelper2.getPaddingTop();
                            }
                            paddingTop = decoratedMeasurementInOther - decoratedMeasurement;
                            childCount = i7 + 1;
                            this.mDoNormalHandle = true;
                            i6 = childCount;
                        }
                        decoratedMeasurementInOther -= paddingTop2;
                        paddingTop = decoratedMeasurementInOther - decoratedMeasurement;
                        childCount = i7 + 1;
                        this.mDoNormalHandle = true;
                        i6 = childCount;
                    }
                }
                paddingTop = 0;
                decoratedMeasurementInOther = 0;
            }
            if (childAt == null || i6 < 0) {
                if (StickySupportItemGapSettings.isOpen() && (decoratedStart = orientationHelperEx.getDecoratedStart(this.mFixView)) != orientationHelperEx.getStartAfterPadding() + this.mOffset + i4) {
                    paddingTop = decoratedStart - i3;
                }
                this.mDoNormalHandle = false;
            }
            if (!layoutManagerHelper.getReverseLayout() && this.mStickyStart) {
                if (paddingTop < orientationHelperEx.getStartAfterPadding() + this.mOffset + i4) {
                    this.mDoNormalHandle = false;
                }
            } else if (decoratedMeasurementInOther > (orientationHelperEx.getEndAfterPadding() - this.mOffset) - i5) {
                this.mDoNormalHandle = false;
            }
            if (!this.mDoNormalHandle) {
                if (!layoutManagerHelper.getReverseLayout() && this.mStickyStart) {
                    if (!StickySupportItemGapSettings.isOpen() || paddingTop <= orientationHelperEx.getStartAfterPadding() + this.mOffset + i4) {
                        int startAfterPadding2 = orientationHelperEx.getStartAfterPadding();
                        int i8 = this.mOffset;
                        paddingTop = startAfterPadding2 + i8 + i4;
                    }
                    decoratedMeasurementInOther = paddingTop + decoratedMeasurement;
                } else {
                    decoratedMeasurementInOther = (orientationHelperEx.getEndAfterPadding() - this.mOffset) - i5;
                    paddingTop = decoratedMeasurementInOther - decoratedMeasurement;
                }
            }
        } else {
            paddingTop = layoutManagerHelper.getPaddingTop();
            decoratedMeasurementInOther = orientationHelperEx.getDecoratedMeasurementInOther(this.mFixView) + paddingTop;
            if (this.mDoNormalHandle) {
                if (this.mStickyStart) {
                    for (int childCount2 = layoutManagerHelper.getChildCount() - 1; childCount2 >= 0; childCount2--) {
                        View childAt2 = layoutManagerHelper.getChildAt(childCount2);
                        if (layoutManagerHelper.getPosition(childAt2) < this.mPos) {
                            decoratedEnd = orientationHelperEx.getDecoratedEnd(childAt2);
                            endAfterPadding = decoratedEnd + decoratedMeasurement;
                            break;
                        }
                    }
                    endAfterPadding = 0;
                    startAfterPadding = decoratedEnd;
                } else {
                    for (int i9 = 0; i9 < layoutManagerHelper.getChildCount(); i9++) {
                        View childAt3 = layoutManagerHelper.getChildAt(i9);
                        if (layoutManagerHelper.getPosition(childAt3) > this.mPos) {
                            endAfterPadding = orientationHelperEx.getDecoratedStart(childAt3);
                            decoratedEnd = endAfterPadding - decoratedMeasurement;
                            break;
                        }
                    }
                    endAfterPadding = 0;
                    startAfterPadding = decoratedEnd;
                }
            } else if (!layoutManagerHelper.getReverseLayout() && this.mStickyStart) {
                startAfterPadding = orientationHelperEx.getStartAfterPadding() + this.mOffset + i4;
                endAfterPadding = decoratedMeasurement + startAfterPadding;
            } else {
                endAfterPadding = (orientationHelperEx.getEndAfterPadding() - this.mOffset) - i5;
                startAfterPadding = endAfterPadding - decoratedMeasurement;
            }
        }
        layoutChildWithMargin(this.mFixView, startAfterPadding, paddingTop, endAfterPadding, decoratedMeasurementInOther, layoutManagerHelper);
        if (this.mDoNormalHandle) {
            if (i6 < 0) {
                return;
            }
            if (this.mFixView.getParent() == null) {
                layoutManagerHelper.addChildView(this.mFixView, i6);
            }
            this.mFixView = null;
            return;
        }
        layoutManagerHelper.showView(this.mFixView);
        layoutManagerHelper.addFixedView(this.mFixView);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void fixLayoutStateInCase2(com.alibaba.android.vlayout.OrientationHelperEx r21, androidx.recyclerview.widget.RecyclerView.Recycler r22, int r23, int r24, com.alibaba.android.vlayout.LayoutManagerHelper r25, int r26) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.vlayout.layout.StickyLayoutHelper.fixLayoutStateInCase2(com.alibaba.android.vlayout.OrientationHelperEx, androidx.recyclerview.widget.RecyclerView$Recycler, int, int, com.alibaba.android.vlayout.LayoutManagerHelper, int):void");
    }
}
