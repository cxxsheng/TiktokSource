package com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager;

import X.C665940PxV;
import X.C666380PyD;
import X.C666830Pyw;
import X.C668640Q4l;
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
public final class PCLandscapeLinkSeatRecyclerLayoutManager extends RecyclerView.LayoutManager implements InterfaceC666280Py3 {
    public LinkWindowLayoutConfig a;
    public float b;
    public float c;
    public C666380PyD d;
    public boolean e;
    public int f;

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

    public final void LJIILLIIL() {
        if (this.b <= 0.0f || this.e) {
            this.e = false;
            this.b = getWidth();
            this.c = this.a.LJIJ(getWidth(), getHeight());
            List<String> list = C665940PxV.LIZ;
            this.d = C665940PxV.LIZIZ(this.a, getWidth(), getHeight());
        }
    }

    public PCLandscapeLinkSeatRecyclerLayoutManager(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        Intrinsics.checkNotNullParameter(linkWindowLayoutConfig, "linkWindowLayoutConfig");
        this.a = linkWindowLayoutConfig;
    }

    @Override // X.InterfaceC666280Py3
    public final void LJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGuestVisibility: ");
        sb.append(i);
        ALogger.i("IMultiLinkRVLayoutManager", StringBuilderCache.release(sb));
        if (this.f != i) {
            this.f = i;
            requestLayout();
        }
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIIZ(int i) {
        int size;
        int i2;
        List<C666830Pyw> listLJIIIIZZ = this.a.LJIIIIZZ();
        int i3 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        Object obj = null;
        if (i >= size) {
            int i4 = i - size;
            List<C668640Q4l> listLJIIJJI = this.a.LJIIJJI();
            if (listLJIIJJI != null) {
                Iterator<T> it = listLJIIJJI.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C668640Q4l) next).LIZJ() == i4) {
                        obj = next;
                        break;
                    }
                }
                C668640Q4l c668640Q4l = (C668640Q4l) obj;
                if (c668640Q4l != null) {
                    LJIILLIIL();
                    C666380PyD c666380PyD = this.d;
                    if (c666380PyD != null) {
                        i2 = c666380PyD.LIZJ;
                        i3 = c666380PyD.LIZLLL;
                    } else {
                        i2 = 0;
                    }
                    return new Pair<>(Integer.valueOf((int) (i2 * c668640Q4l.LIZLLL())), Integer.valueOf((int) (i3 * c668640Q4l.LIZIZ())));
                }
            }
            return new Pair<>(0, 0);
        }
        List<C666830Pyw> listLJIIIIZZ2 = this.a.LJIIIIZZ();
        if (listLJIIIIZZ2 != null) {
            Iterator<T> it2 = listLJIIIIZZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C666830Pyw) next2).getPosition() == i) {
                    obj = next2;
                    break;
                }
            }
            C666830Pyw c666830Pyw = (C666830Pyw) obj;
            if (c666830Pyw != null) {
                LJIILLIIL();
                double dLIZJ = c666830Pyw.LIZJ();
                Intrinsics.checkNotNull(this.a.LJ());
                double dLIZJ2 = dLIZJ / r0.LIZJ();
                double dLIZIZ = c666830Pyw.LIZIZ();
                Intrinsics.checkNotNull(this.a.LJ());
                return new Pair<>(Integer.valueOf((int) (this.b * dLIZJ2)), Integer.valueOf((int) (this.c * (dLIZIZ / r0.LIZIZ()))));
            }
        }
        return new Pair<>(0, 0);
    }

    @Override // X.InterfaceC666280Py3
    public final Pair<Integer, Integer> LJIIJ(int i) {
        int size;
        int i2;
        int i3;
        int i4;
        List<C666830Pyw> listLJIIIIZZ = this.a.LJIIIIZZ();
        int i5 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        Object obj = null;
        if (i >= size) {
            int i6 = i - size;
            List<C668640Q4l> listLJIIJJI = this.a.LJIIJJI();
            if (listLJIIJJI != null) {
                Iterator<T> it = listLJIIJJI.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C668640Q4l) next).LIZJ() == i6) {
                        obj = next;
                        break;
                    }
                }
                C668640Q4l c668640Q4l = (C668640Q4l) obj;
                if (c668640Q4l != null) {
                    LJIILLIIL();
                    C666380PyD c666380PyD = this.d;
                    if (c666380PyD != null) {
                        i2 = c666380PyD.LIZJ;
                        i3 = c666380PyD.LIZLLL;
                        i4 = c666380PyD.LIZ;
                        i5 = c666380PyD.LIZIZ;
                    } else {
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    }
                    return new Pair<>(Integer.valueOf((int) ((i2 * c668640Q4l.LJ()) + i4)), Integer.valueOf((int) ((i3 * c668640Q4l.LJFF()) + i5)));
                }
            }
            return new Pair<>(0, 0);
        }
        List<C666830Pyw> listLJIIIIZZ2 = this.a.LJIIIIZZ();
        if (listLJIIIIZZ2 != null) {
            Iterator<T> it2 = listLJIIIIZZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((C666830Pyw) next2).getPosition() == i) {
                    obj = next2;
                    break;
                }
            }
            C666830Pyw c666830Pyw = (C666830Pyw) obj;
            if (c666830Pyw != null) {
                LJIILLIIL();
                double dLIZLLL = c666830Pyw.LIZLLL();
                Intrinsics.checkNotNull(this.a.LJ());
                double dLIZJ = dLIZLLL / r0.LIZJ();
                double dLJ = c666830Pyw.LJ();
                Intrinsics.checkNotNull(this.a.LJ());
                return new Pair<>(Integer.valueOf((int) (this.b * dLIZJ)), Integer.valueOf((int) (this.c * (dLJ / r0.LIZIZ()))));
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
                viewForPosition.setVisibility(this.f);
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
