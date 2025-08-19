package androidx.recyclerview.widget;

import X.C198900iu;
import X.C2289201EcF;
import X.C2289391EcY;
import Y.AComparatorS98S0000000_49;
import android.os.SystemClock;
import androidx.core.os.TraceCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.lancet.RecyclerViewPrefetchLancet;
import com.ss.android.ugc.aweme.lancet.RecyclerViewUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.async.AsyncUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class GapWorker implements Runnable {
    public static final ThreadLocal<GapWorker> e = new ThreadLocal<>();
    public static final AComparatorS98S0000000_49 f = new AComparatorS98S0000000_49(0);
    public CallbackRunnable _d_p;
    public long b;
    public long c;
    public final ArrayList<RecyclerView> a = new ArrayList<>();
    public final ArrayList<C2289391EcY> d = new ArrayList<>();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TraceCompat.beginSection("RV Prefetch");
            if (!this.a.isEmpty()) {
                int size = this.a.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.a.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    LIZJ(TimeUnit.MILLISECONDS.toNanos(jMax) + this.c);
                }
            }
        } finally {
            this.b = 0L;
            TraceCompat.endSection();
        }
    }

    public final void LIZJ(long j) {
        C2289391EcY c2289391EcY;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        C2289391EcY c2289391EcY2;
        boolean z;
        int size = this.a.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = this.a.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.LIZ(recyclerView3, false);
                i += recyclerView3.mPrefetchRegistry.LIZLLL;
            }
        }
        this.d.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = this.a.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                C2289201EcF c2289201EcF = recyclerView4.mPrefetchRegistry;
                int iAbs = Math.abs(c2289201EcF.LIZ) + Math.abs(c2289201EcF.LIZIZ);
                for (int i5 = 0; i5 < c2289201EcF.LIZLLL * 2; i5 += 2) {
                    if (i3 >= this.d.size()) {
                        c2289391EcY2 = new C2289391EcY();
                        this.d.add(c2289391EcY2);
                    } else {
                        c2289391EcY2 = this.d.get(i3);
                    }
                    int[] iArr = c2289201EcF.LIZJ;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= iAbs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c2289391EcY2.LIZ = z;
                    c2289391EcY2.LIZIZ = iAbs;
                    c2289391EcY2.LIZJ = i6;
                    c2289391EcY2.LIZLLL = recyclerView4;
                    c2289391EcY2.LJ = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.d, f);
        for (int i7 = 0; i7 < this.d.size() && (recyclerView = (c2289391EcY = this.d.get(i7)).LIZLLL) != null; i7++) {
            if (c2289391EcY.LIZ) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            RecyclerView.ViewHolder viewHolderPrefetchPositionWithDeadline = prefetchPositionWithDeadline(recyclerView, c2289391EcY.LJ, j2);
            if (viewHolderPrefetchPositionWithDeadline != null && viewHolderPrefetchPositionWithDeadline.mNestedRecyclerView != null && viewHolderPrefetchPositionWithDeadline.isBound() && !viewHolderPrefetchPositionWithDeadline.isInvalid() && (recyclerView2 = viewHolderPrefetchPositionWithDeadline.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.getUnfilteredChildCount() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                C2289201EcF c2289201EcF2 = recyclerView2.mPrefetchRegistry;
                c2289201EcF2.LIZ(recyclerView2, true);
                if (c2289201EcF2.LIZLLL != 0) {
                    try {
                        TraceCompat.beginSection("RV Nested Prefetch");
                        recyclerView2.mState.prepareForNestedPrefetch(recyclerView2.mAdapter);
                        for (int i8 = 0; i8 < c2289201EcF2.LIZLLL * 2; i8 += 2) {
                            prefetchPositionWithDeadline(recyclerView2, c2289201EcF2.LIZJ[i8], j);
                        }
                    } finally {
                        TraceCompat.endSection();
                    }
                } else {
                    continue;
                }
            }
            c2289391EcY.LIZ = false;
            c2289391EcY.LIZIZ = 0;
            c2289391EcY.LIZJ = 0;
            c2289391EcY.LIZLLL = null;
            c2289391EcY.LJ = 0;
        }
    }

    public final void LIZIZ(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow() && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            TimonTransmit.android_view_View_post(recyclerView, this);
        }
        C2289201EcF c2289201EcF = recyclerView.mPrefetchRegistry;
        c2289201EcF.LIZ = i;
        c2289201EcF.LIZIZ = i2;
    }

    public static RecyclerView.ViewHolder LIZ(RecyclerView recyclerView, int i, long j) {
        int unfilteredChildCount = recyclerView.mChildHelper.getUnfilteredChildCount();
        for (int i2 = 0; i2 < unfilteredChildCount; i2++) {
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.getUnfilteredChildAt(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        RecyclerView.Recycler recycler = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.ViewHolder viewHolderTryGetViewHolderForPositionByDeadline = recycler.tryGetViewHolderForPositionByDeadline(i, false, j);
            if (viewHolderTryGetViewHolderForPositionByDeadline != null) {
                if (viewHolderTryGetViewHolderForPositionByDeadline.isBound() && !viewHolderTryGetViewHolderForPositionByDeadline.isInvalid()) {
                    recycler.recycleView(viewHolderTryGetViewHolderForPositionByDeadline.itemView);
                } else {
                    recycler.addViewHolderToRecycledViewPool(viewHolderTryGetViewHolderForPositionByDeadline, false);
                }
            }
            return viewHolderTryGetViewHolderForPositionByDeadline;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    private RecyclerView.ViewHolder prefetchPositionWithDeadline(RecyclerView recyclerView, int i, long j) {
        RecyclerView.ViewHolder viewHolderLIZ;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            if (!C198900iu.LIZ || RecyclerViewPrefetchLancet.mRecyclerField == null || RecyclerViewPrefetchLancet.mIsBoundMethod == null || RecyclerViewPrefetchLancet.mViewCacheExtensionField == null || !AsyncUtils.LIZIZ(recyclerView)) {
                viewHolderLIZ = LIZ(recyclerView, i, j);
            } else if (i != -1 && RecyclerViewUtilsKt.isCardCompatibleWithPrefetch(recyclerView, i) && !RecyclerViewUtilsKt.alreadyInPreBindCache(recyclerView, i)) {
                viewHolderLIZ = LIZ(recyclerView, i, j);
            } else {
                AsyncUtils.LIZ(recyclerView, jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
                return null;
            }
            return viewHolderLIZ;
        } finally {
            AsyncUtils.LIZ(recyclerView, jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
        }
    }
}
