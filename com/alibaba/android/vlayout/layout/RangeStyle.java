package com.alibaba.android.vlayout.layout;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutManagerHelper;
import com.alibaba.android.vlayout.OrientationHelperEx;
import com.alibaba.android.vlayout.Range;
import com.alibaba.android.vlayout.layout.BaseLayoutHelper;
import com.alibaba.android.vlayout.layout.RangeStyle;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes46.dex */
public class RangeStyle<T extends RangeStyle> {
    public int mBgColor;
    public BaseLayoutHelper mLayoutHelper;
    public View mLayoutView;
    public BaseLayoutHelper.LayoutViewBindListener mLayoutViewBindListener;
    public BaseLayoutHelper.LayoutViewUnBindListener mLayoutViewUnBindListener;
    public int mMarginBottom;
    public int mMarginLeft;
    public int mMarginRight;
    public int mMarginTop;
    public int mOriginEndOffset;
    public int mOriginStartOffset;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    public T mParent;
    public Range<Integer> mRange;
    public HashMap<Range<Integer>, T> mChildren = new HashMap<>();
    public Rect mLayoutRegion = new Rect();

    private boolean isValidScrolled(int i) {
        return (i == Integer.MAX_VALUE || i == Integer.MIN_VALUE) ? false : true;
    }

    public int getMarginBottom() {
        return this.mMarginBottom;
    }

    public int getMarginLeft() {
        return this.mMarginLeft;
    }

    public int getMarginRight() {
        return this.mMarginRight;
    }

    public int getMarginTop() {
        return this.mMarginTop;
    }

    public int getOriginEndOffset() {
        return this.mOriginEndOffset;
    }

    public int getOriginStartOffset() {
        return this.mOriginStartOffset;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public int getPaddingLeft() {
        return this.mPaddingLeft;
    }

    public int getPaddingRight() {
        return this.mPaddingRight;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public Range<Integer> getRange() {
        return this.mRange;
    }

    public int getHorizontalMargin() {
        return this.mMarginLeft + this.mMarginRight;
    }

    public int getHorizontalPadding() {
        return this.mPaddingLeft + this.mPaddingRight;
    }

    public int getVerticalMargin() {
        return this.mMarginTop + this.mMarginBottom;
    }

    public int getVerticalPadding() {
        return this.mPaddingTop + this.mPaddingBottom;
    }

    public boolean isChildrenEmpty() {
        return this.mChildren.isEmpty();
    }

    public boolean isRoot() {
        if (this.mParent == null) {
            return true;
        }
        return false;
    }

    public void onClearChildMap() {
        this.mChildren.clear();
    }

    public int getFamilyHorizontalMargin() {
        int familyHorizontalMargin;
        T t2 = this.mParent;
        if (t2 != null) {
            familyHorizontalMargin = t2.getFamilyHorizontalMargin();
        } else {
            familyHorizontalMargin = 0;
        }
        return familyHorizontalMargin + getHorizontalMargin();
    }

    public int getFamilyHorizontalPadding() {
        int familyHorizontalPadding;
        T t2 = this.mParent;
        if (t2 != null) {
            familyHorizontalPadding = t2.getFamilyHorizontalPadding();
        } else {
            familyHorizontalPadding = 0;
        }
        return familyHorizontalPadding + getHorizontalPadding();
    }

    public int getFamilyMarginBottom() {
        int familyMarginBottom;
        T t2 = this.mParent;
        if (t2 != null) {
            familyMarginBottom = t2.getFamilyMarginBottom();
        } else {
            familyMarginBottom = 0;
        }
        return familyMarginBottom + this.mMarginBottom;
    }

    public int getFamilyMarginLeft() {
        int familyMarginLeft;
        T t2 = this.mParent;
        if (t2 != null) {
            familyMarginLeft = t2.getFamilyMarginLeft();
        } else {
            familyMarginLeft = 0;
        }
        return familyMarginLeft + this.mMarginLeft;
    }

    public int getFamilyMarginRight() {
        int familyMarginRight;
        T t2 = this.mParent;
        if (t2 != null) {
            familyMarginRight = t2.getFamilyMarginRight();
        } else {
            familyMarginRight = 0;
        }
        return familyMarginRight + this.mMarginRight;
    }

    public int getFamilyMarginTop() {
        int familyMarginTop;
        T t2 = this.mParent;
        if (t2 != null) {
            familyMarginTop = t2.getFamilyMarginTop();
        } else {
            familyMarginTop = 0;
        }
        return familyMarginTop + this.mMarginTop;
    }

    public int getFamilyPaddingBottom() {
        int familyPaddingBottom;
        T t2 = this.mParent;
        if (t2 != null) {
            familyPaddingBottom = t2.getFamilyPaddingBottom();
        } else {
            familyPaddingBottom = 0;
        }
        return familyPaddingBottom + this.mPaddingBottom;
    }

    public int getFamilyPaddingLeft() {
        int familyPaddingLeft;
        T t2 = this.mParent;
        if (t2 != null) {
            familyPaddingLeft = t2.getFamilyPaddingLeft();
        } else {
            familyPaddingLeft = 0;
        }
        return familyPaddingLeft + this.mPaddingLeft;
    }

    public int getFamilyPaddingRight() {
        int familyPaddingRight;
        T t2 = this.mParent;
        if (t2 != null) {
            familyPaddingRight = t2.getFamilyPaddingRight();
        } else {
            familyPaddingRight = 0;
        }
        return familyPaddingRight + this.mPaddingRight;
    }

    public int getFamilyPaddingTop() {
        int familyPaddingTop;
        T t2 = this.mParent;
        if (t2 != null) {
            familyPaddingTop = t2.getFamilyPaddingTop();
        } else {
            familyPaddingTop = 0;
        }
        return familyPaddingTop + this.mPaddingTop;
    }

    public int getFamilyVerticalMargin() {
        int familyVerticalMargin;
        T t2 = this.mParent;
        if (t2 != null) {
            familyVerticalMargin = t2.getFamilyVerticalMargin();
        } else {
            familyVerticalMargin = 0;
        }
        return familyVerticalMargin + getVerticalMargin();
    }

    public int getFamilyVerticalPadding() {
        int familyVerticalPadding;
        T t2 = this.mParent;
        if (t2 != null) {
            familyVerticalPadding = t2.getFamilyVerticalPadding();
        } else {
            familyVerticalPadding = 0;
        }
        return familyVerticalPadding + getVerticalPadding();
    }

    public BaseLayoutHelper getLayoutHelper() {
        BaseLayoutHelper baseLayoutHelper = this.mLayoutHelper;
        if (baseLayoutHelper != null) {
            return baseLayoutHelper;
        }
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getLayoutHelper();
        }
        return null;
    }

    public int getAncestorHorizontalMargin() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorHorizontalMargin() + this.mParent.getHorizontalMargin();
        }
        return 0;
    }

    public int getAncestorHorizontalPadding() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorHorizontalPadding() + this.mParent.getHorizontalPadding();
        }
        return 0;
    }

    public int getAncestorMarginBottom() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorMarginBottom() + this.mParent.getMarginBottom();
        }
        return 0;
    }

    public int getAncestorMarginLeft() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorMarginLeft() + this.mParent.getMarginLeft();
        }
        return 0;
    }

    public int getAncestorMarginRight() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorMarginRight() + this.mParent.getMarginRight();
        }
        return 0;
    }

    public int getAncestorMarginTop() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorMarginTop() + this.mParent.getMarginTop();
        }
        return 0;
    }

    public int getAncestorPaddingBottom() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorPaddingBottom() + this.mParent.getPaddingBottom();
        }
        return 0;
    }

    public int getAncestorPaddingLeft() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorPaddingLeft() + this.mParent.getPaddingLeft();
        }
        return 0;
    }

    public int getAncestorPaddingRight() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorPaddingRight() + this.mParent.getPaddingRight();
        }
        return 0;
    }

    public int getAncestorPaddingTop() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorPaddingTop() + this.mParent.getPaddingTop();
        }
        return 0;
    }

    public int getAncestorVerticalMargin() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorVerticalMargin() + this.mParent.getVerticalMargin();
        }
        return 0;
    }

    public int getAncestorVerticalPadding() {
        T t2 = this.mParent;
        if (t2 != null) {
            return t2.getAncestorVerticalPadding() + this.mParent.getVerticalPadding();
        }
        return 0;
    }

    public boolean requireLayoutView() {
        boolean z;
        if (this.mBgColor == 0 && this.mLayoutViewBindListener == null) {
            z = false;
        } else {
            z = true;
        }
        if (!isChildrenEmpty()) {
            return z | requireChildLayoutView(this);
        }
        return z;
    }

    public RangeStyle() {
    }

    public void onClear(LayoutManagerHelper layoutManagerHelper) {
        clearChild(layoutManagerHelper, this);
    }

    public void setBgColor(int i) {
        this.mBgColor = i;
    }

    public void setLayoutViewBindListener(BaseLayoutHelper.LayoutViewBindListener layoutViewBindListener) {
        this.mLayoutViewBindListener = layoutViewBindListener;
    }

    public void setLayoutViewUnBindListener(BaseLayoutHelper.LayoutViewUnBindListener layoutViewUnBindListener) {
        this.mLayoutViewUnBindListener = layoutViewUnBindListener;
    }

    public void setMarginBottom(int i) {
        this.mMarginBottom = i;
    }

    public void setMarginLeft(int i) {
        this.mMarginLeft = i;
    }

    public void setMarginRight(int i) {
        this.mMarginRight = i;
    }

    public void setMarginTop(int i) {
        this.mMarginTop = i;
    }

    public void setOriginEndOffset(int i) {
        this.mOriginEndOffset = i;
    }

    public void setOriginStartOffset(int i) {
        this.mOriginStartOffset = i;
    }

    public void setPaddingBottom(int i) {
        this.mPaddingBottom = i;
    }

    public void setPaddingLeft(int i) {
        this.mPaddingLeft = i;
    }

    public void setPaddingRight(int i) {
        this.mPaddingRight = i;
    }

    public void setPaddingTop(int i) {
        this.mPaddingTop = i;
    }

    public void setParent(T t2) {
        this.mParent = t2;
    }

    public void setLayoutViewHelper(BaseLayoutHelper.DefaultLayoutViewHelper defaultLayoutViewHelper) {
        this.mLayoutViewBindListener = defaultLayoutViewHelper;
        this.mLayoutViewUnBindListener = defaultLayoutViewHelper;
    }

    /* loaded from: classes27.dex */
    public static class RangeMap<T> {
        public T[] mCardMap;
        public Class<T> mClass;
        public int lastIndex = -1;
        public int[] mOffsetMap = new int[64];

        public T getChild(int i) {
            return this.mCardMap[this.mOffsetMap[i]];
        }

        public RangeMap(Class<T> cls) {
            this.mCardMap = (T[]) ((Object[]) Array.newInstance((Class<?>) this.mClass, 64));
            this.mClass = cls;
        }

        public void addChild(int i, int i2, T t2) {
            int length = this.lastIndex + 1;
            T[] tArr = this.mCardMap;
            if (length < tArr.length) {
                tArr[length] = t2;
            } else {
                length = tArr.length;
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance((Class<?>) this.mClass, length * 2));
                System.arraycopy(this.mCardMap, 0, tArr2, 0, length);
                this.mCardMap = tArr2;
                tArr2[length] = t2;
                int[] iArr = this.mOffsetMap;
                int length2 = iArr.length;
                int[] iArr2 = new int[length2 * 2];
                System.arraycopy(iArr, 0, iArr2, 0, length2);
                this.mOffsetMap = iArr2;
            }
            this.lastIndex = length;
            while (i <= i2) {
                this.mOffsetMap[i] = length;
                i++;
            }
        }
    }

    public RangeStyle(BaseLayoutHelper baseLayoutHelper) {
        this.mLayoutHelper = baseLayoutHelper;
    }

    private void hideLayoutViews(LayoutManagerHelper layoutManagerHelper) {
        if (isRoot()) {
            hideChildLayoutViews(layoutManagerHelper, this);
            View view = this.mLayoutView;
            if (view != null) {
                layoutManagerHelper.hideView(view);
            }
        }
    }

    public boolean isFirstPosition(int i) {
        Range<Integer> range = this.mRange;
        if (range == null || ((Integer) range.getLower()).intValue() != i) {
            return false;
        }
        return true;
    }

    public boolean isLastPosition(int i) {
        Range<Integer> range = this.mRange;
        if (range == null || ((Integer) range.getUpper()).intValue() != i) {
            return false;
        }
        return true;
    }

    public boolean isOutOfRange(int i) {
        Range<Integer> range = this.mRange;
        if (range == null || !range.contains((Range<Integer>) Integer.valueOf(i))) {
            return true;
        }
        return false;
    }

    private boolean requireChildLayoutView(RangeStyle<T> rangeStyle) {
        boolean zRequireChildLayoutView;
        if (rangeStyle.mBgColor == 0 && rangeStyle.mLayoutViewBindListener == null) {
            zRequireChildLayoutView = false;
        } else {
            zRequireChildLayoutView = true;
        }
        Iterator<Map.Entry<Range<Integer>, T>> it = rangeStyle.mChildren.entrySet().iterator();
        while (it.hasNext()) {
            T value = it.next().getValue();
            if (!value.isChildrenEmpty()) {
                zRequireChildLayoutView |= requireChildLayoutView(value);
            } else {
                return value.requireLayoutView();
            }
        }
        return zRequireChildLayoutView;
    }

    public void bindLayoutView(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(this.mLayoutRegion.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.mLayoutRegion.height(), 1073741824));
        Rect rect = this.mLayoutRegion;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
        view.setBackgroundColor(this.mBgColor);
        BaseLayoutHelper.LayoutViewBindListener layoutViewBindListener = this.mLayoutViewBindListener;
        if (layoutViewBindListener != null) {
            layoutViewBindListener.onBind(view, getLayoutHelper());
        }
        this.mLayoutRegion.set(0, 0, 0, 0);
    }

    private void unionChildRegion(RangeStyle<T> rangeStyle) {
        if (!rangeStyle.isChildrenEmpty()) {
            Iterator<Map.Entry<Range<Integer>, T>> it = rangeStyle.mChildren.entrySet().iterator();
            while (it.hasNext()) {
                T value = it.next().getValue();
                unionChildRegion(value);
                View view = value.mLayoutView;
                if (view != null) {
                    rangeStyle.mLayoutRegion.union(view.getLeft(), value.mLayoutView.getTop(), value.mLayoutView.getRight(), value.mLayoutView.getBottom());
                }
            }
        }
    }

    private void hideChildLayoutViews(LayoutManagerHelper layoutManagerHelper, RangeStyle<T> rangeStyle) {
        Iterator<Map.Entry<Range<Integer>, T>> it = rangeStyle.mChildren.entrySet().iterator();
        while (it.hasNext()) {
            T value = it.next().getValue();
            if (!value.isChildrenEmpty()) {
                hideChildLayoutViews(layoutManagerHelper, value);
            }
            View view = value.mLayoutView;
            if (view != null) {
                layoutManagerHelper.hideView(view);
            }
        }
    }

    private void removeChildViews(LayoutManagerHelper layoutManagerHelper, RangeStyle<T> rangeStyle) {
        if (!rangeStyle.isChildrenEmpty()) {
            Iterator<Map.Entry<Range<Integer>, T>> it = rangeStyle.mChildren.entrySet().iterator();
            while (it.hasNext()) {
                removeChildViews(layoutManagerHelper, it.next().getValue());
            }
        }
        View view = rangeStyle.mLayoutView;
        if (view != null) {
            BaseLayoutHelper.LayoutViewUnBindListener layoutViewUnBindListener = rangeStyle.mLayoutViewUnBindListener;
            if (layoutViewUnBindListener != null) {
                layoutViewUnBindListener.onUnbind(view, getLayoutHelper());
            }
            layoutManagerHelper.removeChildView(rangeStyle.mLayoutView);
            rangeStyle.mLayoutView = null;
        }
    }

    private void clearChild(LayoutManagerHelper layoutManagerHelper, RangeStyle<T> rangeStyle) {
        View view = rangeStyle.mLayoutView;
        if (view != null) {
            BaseLayoutHelper.LayoutViewUnBindListener layoutViewUnBindListener = rangeStyle.mLayoutViewUnBindListener;
            if (layoutViewUnBindListener != null) {
                layoutViewUnBindListener.onUnbind(view, getLayoutHelper());
            }
            layoutManagerHelper.removeChildView(rangeStyle.mLayoutView);
            rangeStyle.mLayoutView = null;
        }
        if (rangeStyle.mChildren.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<Range<Integer>, T>> it = rangeStyle.mChildren.entrySet().iterator();
        while (it.hasNext()) {
            clearChild(layoutManagerHelper, it.next().getValue());
        }
    }

    public void setRange(int i, int i2) {
        this.mRange = Range.create(Integer.valueOf(i), Integer.valueOf(i2));
        if (!this.mChildren.isEmpty()) {
            HashMap map = new HashMap();
            Iterator<Map.Entry<Range<Integer>, T>> it = this.mChildren.entrySet().iterator();
            while (it.hasNext()) {
                T value = it.next().getValue();
                int originStartOffset = value.getOriginStartOffset() + i;
                int originEndOffset = value.getOriginEndOffset() + i;
                map.put(Range.create(Integer.valueOf(originStartOffset), Integer.valueOf(originEndOffset)), value);
                value.setRange(originStartOffset, originEndOffset);
            }
            this.mChildren.clear();
            this.mChildren.putAll(map);
        }
    }

    public void addChildRangeStyle(int i, int i2, T t2) {
        if (i <= i2 && t2 != null) {
            t2.setParent(this);
            t2.setOriginStartOffset(i);
            t2.setOriginEndOffset(i2);
            t2.setRange(i, i2);
            this.mChildren.put(t2.getRange(), t2);
        }
    }

    public void beforeLayout(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        View view;
        if (!isChildrenEmpty()) {
            Iterator<Map.Entry<Range<Integer>, T>> it = this.mChildren.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().beforeLayout(recycler, state, layoutManagerHelper);
            }
        }
        if (!requireLayoutView() && (view = this.mLayoutView) != null) {
            BaseLayoutHelper.LayoutViewUnBindListener layoutViewUnBindListener = this.mLayoutViewUnBindListener;
            if (layoutViewUnBindListener != null) {
                layoutViewUnBindListener.onUnbind(view, getLayoutHelper());
            }
            layoutManagerHelper.removeChildView(this.mLayoutView);
            this.mLayoutView = null;
        }
    }

    public void adjustLayout(int i, int i2, LayoutManagerHelper layoutManagerHelper) {
        if (!isChildrenEmpty()) {
            Iterator<Map.Entry<Range<Integer>, T>> it = this.mChildren.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().adjustLayout(i, i2, layoutManagerHelper);
            }
        }
        if (requireLayoutView()) {
            Rect rect = new Rect();
            OrientationHelperEx mainOrientationHelper = layoutManagerHelper.getMainOrientationHelper();
            for (int i3 = 0; i3 < layoutManagerHelper.getChildCount(); i3++) {
                View childAt = layoutManagerHelper.getChildAt(i3);
                if (getRange().contains((Range<Integer>) Integer.valueOf(layoutManagerHelper.getPosition(childAt)))) {
                    if (childAt.getVisibility() == 8) {
                        rect.setEmpty();
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                        if (layoutManagerHelper.getOrientation() == 1) {
                            rect.union(layoutManagerHelper.getDecoratedLeft(childAt) - marginLayoutParams.leftMargin, mainOrientationHelper.getDecoratedStart(childAt), layoutManagerHelper.getDecoratedRight(childAt) + marginLayoutParams.rightMargin, mainOrientationHelper.getDecoratedEnd(childAt));
                        } else {
                            rect.union(mainOrientationHelper.getDecoratedStart(childAt), layoutManagerHelper.getDecoratedTop(childAt) - marginLayoutParams.topMargin, mainOrientationHelper.getDecoratedEnd(childAt), layoutManagerHelper.getDecoratedBottom(childAt) + marginLayoutParams.bottomMargin);
                        }
                    }
                }
            }
            if (!rect.isEmpty()) {
                this.mLayoutRegion.set(rect.left - this.mPaddingLeft, rect.top - this.mPaddingTop, rect.right + this.mPaddingRight, rect.bottom + this.mPaddingBottom);
            } else {
                this.mLayoutRegion.setEmpty();
            }
            View view = this.mLayoutView;
            if (view != null) {
                Rect rect2 = this.mLayoutRegion;
                view.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        }
    }

    public void setMargin(int i, int i2, int i3, int i4) {
        this.mMarginLeft = i;
        this.mMarginTop = i2;
        this.mMarginRight = i3;
        this.mMarginBottom = i4;
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        this.mPaddingLeft = i;
        this.mPaddingRight = i3;
        this.mPaddingTop = i2;
        this.mPaddingBottom = i4;
    }

    public void fillLayoutRegion(int i, int i2, int i3, int i4, boolean z) {
        if (z) {
            this.mLayoutRegion.union((i - this.mPaddingLeft) - this.mMarginLeft, (i2 - this.mPaddingTop) - this.mMarginTop, this.mPaddingRight + i3 + this.mMarginRight, this.mPaddingBottom + i4 + this.mMarginBottom);
        } else {
            this.mLayoutRegion.union(i - this.mPaddingLeft, i2 - this.mPaddingTop, this.mPaddingRight + i3, this.mPaddingBottom + i4);
        }
        T t2 = this.mParent;
        if (t2 != null) {
            int i5 = i - this.mPaddingLeft;
            int i6 = this.mMarginLeft;
            t2.fillLayoutRegion(i5 - i6, (i2 - this.mPaddingTop) - i6, this.mPaddingRight + i3 + this.mMarginRight, this.mPaddingBottom + i4 + this.mMarginBottom, z);
        }
    }

    public void afterLayout(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
        View view;
        if (!isChildrenEmpty()) {
            Iterator<Map.Entry<Range<Integer>, T>> it = this.mChildren.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().afterLayout(recycler, state, i, i2, i3, layoutManagerHelper);
            }
        }
        if (requireLayoutView()) {
            if (isValidScrolled(i3) && (view = this.mLayoutView) != null) {
                this.mLayoutRegion.union(view.getLeft(), this.mLayoutView.getTop(), this.mLayoutView.getRight(), this.mLayoutView.getBottom());
            }
            if (!this.mLayoutRegion.isEmpty()) {
                if (isValidScrolled(i3)) {
                    if (layoutManagerHelper.getOrientation() == 1) {
                        this.mLayoutRegion.offset(0, -i3);
                    } else {
                        this.mLayoutRegion.offset(-i3, 0);
                    }
                }
                unionChildRegion(this);
                int contentWidth = layoutManagerHelper.getContentWidth();
                int contentHeight = layoutManagerHelper.getContentHeight();
                if (layoutManagerHelper.getOrientation() != 1 ? this.mLayoutRegion.intersects((-contentWidth) / 4, 0, contentWidth + (contentWidth / 4), contentHeight) : this.mLayoutRegion.intersects(0, (-contentHeight) / 4, contentWidth, contentHeight + (contentHeight / 4))) {
                    if (this.mLayoutView == null) {
                        View viewGenerateLayoutView = layoutManagerHelper.generateLayoutView();
                        this.mLayoutView = viewGenerateLayoutView;
                        layoutManagerHelper.addBackgroundView(viewGenerateLayoutView, true);
                    }
                    if (layoutManagerHelper.getOrientation() == 1) {
                        this.mLayoutRegion.left = layoutManagerHelper.getPaddingLeft() + getFamilyMarginLeft() + getAncestorPaddingLeft();
                        this.mLayoutRegion.right = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingRight()) - getFamilyMarginRight()) - getAncestorPaddingRight();
                    } else {
                        this.mLayoutRegion.top = layoutManagerHelper.getPaddingTop() + getFamilyMarginTop() + getAncestorPaddingTop();
                        this.mLayoutRegion.bottom = ((layoutManagerHelper.getContentWidth() - layoutManagerHelper.getPaddingBottom()) - getFamilyMarginBottom()) - getAncestorPaddingBottom();
                    }
                    bindLayoutView(this.mLayoutView);
                    hideLayoutViews(layoutManagerHelper);
                    return;
                }
                this.mLayoutRegion.set(0, 0, 0, 0);
                View view2 = this.mLayoutView;
                if (view2 != null) {
                    view2.layout(0, 0, 0, 0);
                }
                hideLayoutViews(layoutManagerHelper);
            }
        }
        hideLayoutViews(layoutManagerHelper);
        if (isRoot()) {
            removeChildViews(layoutManagerHelper, this);
        }
    }

    public void layoutChild(View view, int i, int i2, int i3, int i4, LayoutManagerHelper layoutManagerHelper, boolean z) {
        layoutManagerHelper.layoutChildWithMargins(view, i, i2, i3, i4);
        fillLayoutRegion(i, i2, i3, i4, z);
    }
}
