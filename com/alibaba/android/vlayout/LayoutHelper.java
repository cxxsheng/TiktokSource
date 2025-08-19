package com.alibaba.android.vlayout;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.VirtualLayoutManager;
import com.alibaba.android.vlayout.layout.LayoutChunkResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes46.dex */
public abstract class LayoutHelper {
    public static final Range<Integer> RANGE_ALL = Range.create(Integer.MIN_VALUE, Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
    public static final Range<Integer> RANGE_EMPTY = Range.create(-1, -1);
    public int mZIndex;
    public Range<Integer> mRange = RANGE_EMPTY;
    public final List<View> mOffFlowViews = new LinkedList();

    public enum ItemChangeType {
        ADD,
        REMOVE,
        MOVE,
        UPDATE
    }

    public abstract void adjustLayout(int i, int i2, LayoutManagerHelper layoutManagerHelper);

    public abstract void afterLayout(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper);

    public abstract void beforeLayout(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper);

    public abstract void bindLayoutView(View view);

    public void checkAnchorInfo(RecyclerView.State state, VirtualLayoutManager.AnchorInfoWrapper anchorInfoWrapper, LayoutManagerHelper layoutManagerHelper) {
    }

    public abstract void clear(LayoutManagerHelper layoutManagerHelper);

    public abstract int computeAlignOffset(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper);

    public abstract int computeMarginEnd(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper);

    public abstract int computeMarginStart(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper);

    public abstract int computePaddingEnd(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper);

    public abstract int computePaddingStart(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper);

    public abstract void doLayout(RecyclerView.Recycler recycler, RecyclerView.State state, VirtualLayoutManager.LayoutStateWrapper layoutStateWrapper, LayoutChunkResult layoutChunkResult, LayoutManagerHelper layoutManagerHelper);

    public View getFixedView() {
        return null;
    }

    public abstract int getItemCount();

    public abstract boolean isFixLayout();

    public boolean isRecyclable(int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper, boolean z) {
        return true;
    }

    public void onItemsChanged(LayoutManagerHelper layoutManagerHelper) {
    }

    public void onItemsChanged(LayoutManagerHelper layoutManagerHelper, int i, int i2, ItemChangeType itemChangeType, boolean z) {
    }

    public void onOffsetChildrenHorizontal(int i, LayoutManagerHelper layoutManagerHelper) {
    }

    public void onOffsetChildrenVertical(int i, LayoutManagerHelper layoutManagerHelper) {
    }

    public void onRangeChange(int i, int i2) {
    }

    public void onRefreshLayout(RecyclerView.State state, VirtualLayoutManager.AnchorInfoWrapper anchorInfoWrapper, LayoutManagerHelper layoutManagerHelper) {
    }

    public void onRestoreInstanceState(Bundle bundle) {
    }

    public void onSaveState(Bundle bundle) {
    }

    public void onScrollStateChanged(int i, int i2, int i3, LayoutManagerHelper layoutManagerHelper) {
    }

    public abstract boolean requireLayoutView();

    public abstract void setItemCount(int i);

    public List<View> getOffFlowViews() {
        return this.mOffFlowViews;
    }

    public final Range<Integer> getRange() {
        return this.mRange;
    }

    public int getZIndex() {
        return this.mZIndex;
    }

    public void setZIndex(int i) {
        this.mZIndex = i;
    }

    public boolean isOutOfRange(int i) {
        return !this.mRange.contains((Range<Integer>) Integer.valueOf(i));
    }

    public void setRange(int i, int i2) {
        if (i2 >= i) {
            if (i == -1 && i2 == -1) {
                this.mRange = RANGE_EMPTY;
                onRangeChange(i, i2);
                return;
            }
            if ((i2 - i) + 1 == getItemCount()) {
                if (i == ((Integer) this.mRange.getUpper()).intValue() && i2 == ((Integer) this.mRange.getLower()).intValue()) {
                    return;
                }
                this.mRange = Range.create(Integer.valueOf(i), Integer.valueOf(i2));
                onRangeChange(i, i2);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ItemCount mismatch when range: ");
            sb.append(this.mRange.toString());
            sb.append(" childCount: ");
            sb.append(getItemCount());
            throw new MismatchChildCountException(StringBuilderCache.release(sb));
        }
        throw new IllegalArgumentException("end should be larger or equeal then start position");
    }
}
