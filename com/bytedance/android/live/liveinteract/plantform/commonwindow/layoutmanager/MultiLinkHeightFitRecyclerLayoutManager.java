package com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager;

import X.C311790C3y;
import X.C665940PxV;
import X.C666830Pyw;
import X.C668650Q4m;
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
public final class MultiLinkHeightFitRecyclerLayoutManager extends RecyclerView.LayoutManager implements InterfaceC666280Py3 {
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

    public MultiLinkHeightFitRecyclerLayoutManager(LinkWindowLayoutConfig linkWindowLayoutConfig) {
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
        int width = 0;
        Object obj = null;
        if (listLJIIIIZZ != null) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C666830Pyw) next).getPosition() == i) {
                    obj = next;
                    break;
                }
            }
            C666830Pyw c666830Pyw = (C666830Pyw) obj;
            if (c666830Pyw != null) {
                double dLIZJ = c666830Pyw.LIZJ();
                Intrinsics.checkNotNull(this.a.LJ());
                double dLIZJ2 = dLIZJ / r0.LIZJ();
                double dLIZIZ = c666830Pyw.LIZIZ();
                Intrinsics.checkNotNull(this.a.LJ());
                double dLIZIZ2 = dLIZIZ / r0.LIZIZ();
                List<String> list = C665940PxV.LIZ;
                int iLIZ = C665940PxV.LIZ(this.a.LJIJJ()) * 2;
                int height = getHeight();
                C668650Q4m c668650Q4mLJ = this.a.LJ();
                Intrinsics.checkNotNull(c668650Q4mLJ);
                float fLIZJ = c668650Q4mLJ.LIZJ();
                Intrinsics.checkNotNull(this.a.LJ());
                float fLIZIZ = height * (fLIZJ / r0.LIZIZ());
                if (C311790C3y.LIZJ(this.a) && c666830Pyw.LIZLLL() == 0.0d) {
                    width = getWidth() - ((int) fLIZIZ);
                }
                return new Pair<>(Integer.valueOf((((int) (fLIZIZ * dLIZJ2)) - iLIZ) + width), Integer.valueOf(((int) (height * dLIZIZ2)) - iLIZ));
            }
        }
        return new Pair<>(0, 0);
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIJ(int i) {
        int width;
        List<C666830Pyw> listLJIIIIZZ = this.a.LJIIIIZZ();
        Object obj = null;
        if (listLJIIIIZZ != null) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C666830Pyw) next).getPosition() == i) {
                    obj = next;
                    break;
                }
            }
            C666830Pyw c666830Pyw = (C666830Pyw) obj;
            if (c666830Pyw != null) {
                double dLIZLLL = c666830Pyw.LIZLLL();
                Intrinsics.checkNotNull(this.a.LJ());
                double dLIZJ = dLIZLLL / r0.LIZJ();
                double dLJ = c666830Pyw.LJ();
                Intrinsics.checkNotNull(this.a.LJ());
                double dLIZIZ = dLJ / r0.LIZIZ();
                List<String> list = C665940PxV.LIZ;
                int iLIZ = C665940PxV.LIZ(this.a.LJIJJ());
                int height = getHeight();
                C668650Q4m c668650Q4mLJ = this.a.LJ();
                Intrinsics.checkNotNull(c668650Q4mLJ);
                float fLIZJ = c668650Q4mLJ.LIZJ();
                Intrinsics.checkNotNull(this.a.LJ());
                float fLIZIZ = height * (fLIZJ / r0.LIZIZ());
                if (C311790C3y.LIZJ(this.a)) {
                    width = getWidth() - ((int) fLIZIZ);
                } else {
                    width = 0;
                }
                int iMax = Math.max(0, ((int) (fLIZIZ * dLIZJ)) + iLIZ + width);
                int iMax2 = Math.max(0, ((int) (height * dLIZIZ)) + iLIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getChildViewAnchorPoint=");
                sb.append(iMax);
                sb.append(" x ");
                sb.append(iMax2);
                sb.append(" & width=");
                sb.append(getWidth());
                sb.append(" & isAspectFillAndRightAlign=");
                sb.append(C311790C3y.LIZJ(this.a));
                ALogger.i("IMultiLinkRVLayoutManager", StringBuilderCache.release(sb));
                return new Pair<>(Integer.valueOf(iMax), Integer.valueOf(iMax2));
            }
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
