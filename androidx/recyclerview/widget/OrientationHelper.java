package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes46.dex */
public abstract class OrientationHelper {
    public final RecyclerView.LayoutManager LIZ;
    public int LIZIZ = Integer.MIN_VALUE;
    public final Rect LIZJ = new Rect();

    public abstract int LIZ();

    public abstract int getDecoratedEnd(View view);

    public abstract int getDecoratedMeasurement(View view);

    public abstract int getDecoratedMeasurementInOther(View view);

    public abstract int getDecoratedStart(View view);

    public abstract int getEnd();

    public abstract int getEndAfterPadding();

    public abstract int getEndPadding();

    public abstract int getMode();

    public abstract int getStartAfterPadding();

    public abstract int getTotalSpace();

    public abstract int getTransformedEndWithDecoration(View view);

    public abstract int getTransformedStartWithDecoration(View view);

    public abstract void offsetChildren(int i);

    public RecyclerView.LayoutManager getLayoutManager() {
        return this.LIZ;
    }

    public void onLayoutComplete() {
        this.LIZIZ = getTotalSpace();
    }

    public int getTotalSpaceChange() {
        if (Integer.MIN_VALUE == this.LIZIZ) {
            return 0;
        }
        return getTotalSpace() - this.LIZIZ;
    }

    public static OrientationHelper createHorizontalHelper(final RecyclerView.LayoutManager layoutManager) {
        return new OrientationHelper(layoutManager) { // from class: X.1EcJ
            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int LIZ() {
                return this.LIZ.getHeightMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getEnd() {
                return this.LIZ.getWidth();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getEndPadding() {
                return this.LIZ.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getMode() {
                return this.LIZ.getWidthMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getStartAfterPadding() {
                return this.LIZ.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getEndAfterPadding() {
                return this.LIZ.getWidth() - this.LIZ.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getTotalSpace() {
                return (this.LIZ.getWidth() - this.LIZ.getPaddingLeft()) - this.LIZ.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final void offsetChildren(int i) {
                this.LIZ.offsetChildrenHorizontal(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedEnd(View view) {
                return this.LIZ.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedStart(View view) {
                return this.LIZ.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getTransformedEndWithDecoration(View view) {
                this.LIZ.getTransformedBoundingBox(view, true, this.LIZJ);
                return this.LIZJ.right;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getTransformedStartWithDecoration(View view) {
                this.LIZ.getTransformedBoundingBox(view, true, this.LIZJ);
                return this.LIZJ.left;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedMeasurement(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                return this.LIZ.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedMeasurementInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                return this.LIZ.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
        };
    }

    public static OrientationHelper createVerticalHelper(final RecyclerView.LayoutManager layoutManager) {
        return new OrientationHelper(layoutManager) { // from class: X.1EcK
            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int LIZ() {
                return this.LIZ.getWidthMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getEnd() {
                return this.LIZ.getHeight();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getEndPadding() {
                return this.LIZ.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getMode() {
                return this.LIZ.getHeightMode();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getStartAfterPadding() {
                return this.LIZ.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getEndAfterPadding() {
                return this.LIZ.getHeight() - this.LIZ.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getTotalSpace() {
                return (this.LIZ.getHeight() - this.LIZ.getPaddingTop()) - this.LIZ.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final void offsetChildren(int i) {
                this.LIZ.offsetChildrenVertical(i);
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedEnd(View view) {
                return this.LIZ.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedStart(View view) {
                return this.LIZ.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getTransformedEndWithDecoration(View view) {
                this.LIZ.getTransformedBoundingBox(view, true, this.LIZJ);
                return this.LIZJ.bottom;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getTransformedStartWithDecoration(View view) {
                this.LIZ.getTransformedBoundingBox(view, true, this.LIZJ);
                return this.LIZJ.top;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedMeasurement(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                return this.LIZ.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }

            @Override // androidx.recyclerview.widget.OrientationHelper
            public final int getDecoratedMeasurementInOther(View view) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                return this.LIZ.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }
        };
    }

    public OrientationHelper(RecyclerView.LayoutManager layoutManager) {
        this.LIZ = layoutManager;
    }

    public static OrientationHelper createOrientationHelper(RecyclerView.LayoutManager layoutManager, int i) {
        if (i != 0) {
            if (i == 1) {
                return createVerticalHelper(layoutManager);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return createHorizontalHelper(layoutManager);
    }
}
