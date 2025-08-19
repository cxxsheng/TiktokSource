package com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager;

import X.C666830Pyw;
import X.InterfaceC666280Py3;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkAudiHamletFitRecyclerLayoutManager extends RecyclerView.LayoutManager implements InterfaceC666280Py3 {
    public LinkWindowLayoutConfig a;
    public int b;

    @Override // X.InterfaceC666280Py3
    public final boolean isDynamicAnimating() {
        return false;
    }

    @Override // X.InterfaceC666280Py3
    public final void setDynamicAnimatorListener(Function0<Unit> function0) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-1, -1);
    }

    public MultiLinkAudiHamletFitRecyclerLayoutManager(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        Intrinsics.checkNotNullParameter(linkWindowLayoutConfig, "linkWindowLayoutConfig");
        this.a = linkWindowLayoutConfig;
    }

    @Override // X.InterfaceC666280Py3
    public final void LJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGuestVisibility: ");
        sb.append(i);
        ALogger.i("IMultiLinkRVLayoutManager", StringBuilderCache.release(sb));
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIIZ(int i) {
        List<C666830Pyw> listLJIIIIZZ = this.a.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C666830Pyw) next).getPosition() == i) {
                    if (next != null) {
                        int height = getHeight();
                        int width = getWidth();
                        if (i == 0) {
                            return new Pair<>(Integer.valueOf(width), Integer.valueOf(height));
                        }
                        int i2 = (int) (height * 0.093023255f);
                        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i2));
                    }
                }
            }
        }
        return new Pair<>(0, 0);
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIJ(int i) {
        List<C666830Pyw> listLJIIIIZZ = this.a.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            int size = listLJIIIIZZ.size();
            if (i == 0) {
                return new Pair<>(0, 0);
            }
            float height = getHeight();
            float f = 0.046511628f * height;
            float f2 = ((height - (2 * f)) - ((0.023255814f * height) * (size - 2))) / (size - 1);
            float width = getWidth();
            float f3 = i - 1;
            return new Pair<>(Integer.valueOf((int) ((width - f2) - (0.064257026f * width))), Integer.valueOf((int) (f + (f2 * f3) + (f3 * 0.023255814f * height))));
        }
        return new Pair<>(0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getItemCount() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        detachAndScrapAttachedViews(recycler);
        int itemCount = state.getItemCount();
        if (itemCount == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            View viewForPosition = recycler.getViewForPosition(i);
            Intrinsics.checkNotNullExpressionValue(viewForPosition, "getViewForPosition(...)");
            Pair<Integer, Integer> pairLJIIIZ = LJIIIZ(i);
            int iIntValue = pairLJIIIZ.getFirst().intValue();
            int iIntValue2 = pairLJIIIZ.getSecond().intValue();
            viewForPosition.getLayoutParams().width = iIntValue;
            viewForPosition.getLayoutParams().height = iIntValue2;
            addView(viewForPosition);
            measureChild(viewForPosition, 0, 0);
            Pair<Integer, Integer> pairLJIIJ = LJIIJ(i);
            int iIntValue3 = pairLJIIJ.getFirst().intValue();
            int iIntValue4 = pairLJIIJ.getSecond().intValue();
            layoutDecorated(viewForPosition, iIntValue3, iIntValue4, iIntValue3 + getDecoratedMeasuredWidth(viewForPosition), iIntValue4 + getDecoratedMeasuredHeight(viewForPosition));
            if (i != 0) {
                viewForPosition.setVisibility(this.b);
            } else {
                viewForPosition.setVisibility(0);
            }
        }
    }

    @Override // X.InterfaceC666280Py3
    public final void LJIILJJIL(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.a = layoutConfig;
    }
}
