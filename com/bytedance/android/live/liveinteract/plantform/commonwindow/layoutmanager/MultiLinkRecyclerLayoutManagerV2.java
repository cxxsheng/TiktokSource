package com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager;

import X.C311790C3y;
import X.C664340Puv;
import X.C667060PzJ;
import X.C668690Q4q;
import X.C670840QCx;
import X.InterfaceC666280Py3;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class MultiLinkRecyclerLayoutManagerV2 extends RecyclerView.LayoutManager implements InterfaceC666280Py3 {
    public C667060PzJ a;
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

    public Pair<Integer, Integer> LJIIIZ(int i) {
        Object next;
        Iterator<T> it = this.a.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C664340Puv) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C664340Puv c664340Puv = (C664340Puv) next;
        if (c664340Puv == null) {
            return new Pair<>(0, 0);
        }
        return new Pair<>(Integer.valueOf(c664340Puv.LJ), Integer.valueOf(c664340Puv.LJFF));
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIJ(int i) {
        Object next;
        Iterator<T> it = this.a.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C664340Puv) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C664340Puv c664340Puv = (C664340Puv) next;
        if (c664340Puv == null) {
            return new Pair<>(0, 0);
        }
        return new Pair<>(Integer.valueOf(c664340Puv.LIZJ), Integer.valueOf(c664340Puv.LIZLLL));
    }

    public MultiLinkRecyclerLayoutManagerV2(LinkWindowLayoutConfig linkWindowLayoutConfig, C667060PzJ layoutConfigResult) {
        Intrinsics.checkNotNullParameter(linkWindowLayoutConfig, "linkWindowLayoutConfig");
        Intrinsics.checkNotNullParameter(layoutConfigResult, "layoutConfigResult");
        this.a = layoutConfigResult;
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
        C667060PzJ c667060PzJ = layoutConfig.LJIILL;
        if (c667060PzJ != null) {
            Intrinsics.checkNotNull(c667060PzJ);
            this.a = c667060PzJ;
            return;
        }
        Pair pairLIZIZ = C311790C3y.LIZIZ(layoutConfig.LJIILIIL(), layoutConfig.LJIJJ(), i, i2);
        Pair pairLIZ = C311790C3y.LIZ();
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        C667060PzJ c667060PzJLIZ = C668690Q4q.LIZ(layoutConfig, new Triple(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), "MultiLinkRecyclerLayoutManagerV2#updateLinkWindowLayoutConfig#backup"), pairLIZ);
        layoutConfig.LJIILL = c667060PzJLIZ;
        this.a = c667060PzJLIZ;
    }
}
