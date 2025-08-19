package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.PreloadTriggerSource;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;

/* renamed from: X.0Ywb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C894700Ywb implements IAsyncPrefetchStrategy {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public long LIZJ() {
        return 0L;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public boolean LJ() {
        return true;
    }

    public int LJII() {
        return 2;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public long timeout() {
        return 50L;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public PreloadTriggerSource getPreloadTrigger() {
        return IAsyncPrefetchStrategy.DefaultImpls.getPreloadTrigger(this);
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public IntProgression LJFF(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public IntProgression LIZLLL(RecyclerView recyclerView) {
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.LIZLLL != 0 || (numLIZIZ = C0Z4P.LIZIZ(recyclerView)) == null) {
            return null;
        }
        return new IntRange(numLIZIZ.intValue() + 1, numLIZIZ.intValue() + Math.min(C0Z4P.LIZLLL(recyclerView, numLIZIZ) * 2, LJII()));
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public IntProgression LJI(RecyclerView recyclerView) {
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.LIZLLL != 0 || (numLIZIZ = C0Z4P.LIZIZ(recyclerView)) == null) {
            return null;
        }
        return new IntRange(numLIZIZ.intValue() + 1, numLIZIZ.intValue() + Math.min(C0Z4P.LIZLLL(recyclerView, numLIZIZ) * 2, LJII()));
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final Integer LIZIZ(RecyclerView recyclerView, int i) {
        Integer numLIZ;
        View viewLIZJ;
        int top;
        View viewLIZJ2;
        int bottom;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if ((recyclerView.getDrawingTime() + 16) - (System.nanoTime() / 1000000) <= 1) {
            return null;
        }
        if (i > 5) {
            Integer numLIZIZ = C0Z4P.LIZIZ(recyclerView);
            if (numLIZIZ != null && (viewLIZJ2 = C0Z4P.LIZJ(recyclerView, numLIZIZ.intValue())) != null && (bottom = viewLIZJ2.getBottom() - recyclerView.getBottom()) < 150 && bottom > 0) {
                return Integer.valueOf(numLIZIZ.intValue() + 1);
            }
        } else if (i < -5 && (numLIZ = C0Z4P.LIZ(recyclerView)) != null && (viewLIZJ = C0Z4P.LIZJ(recyclerView, numLIZ.intValue())) != null && (top = viewLIZJ.getTop()) > -150 && top < 0) {
            return Integer.valueOf(numLIZ.intValue() - 1);
        }
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public Queue<Integer> onScrollStateChanged(RecyclerView recyclerView, int i) {
        int iIntValue;
        int iIntValue2;
        Integer numLIZ;
        int iIntValue3;
        int iIntValue4;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZLLL = i;
        LinkedList linkedList = new LinkedList();
        if (i == 0) {
            if (this.LIZ < 0 && (numLIZ = C0Z4P.LIZ(recyclerView)) != null && (iIntValue4 = numLIZ.intValue() - (LJII() * C0Z4P.LIZLLL(recyclerView, numLIZ))) <= numLIZ.intValue() - 1) {
                while (true) {
                    linkedList.add(Integer.valueOf(iIntValue3));
                    if (iIntValue3 == iIntValue4) {
                        break;
                    }
                    iIntValue3--;
                }
            }
            Integer numLIZIZ = C0Z4P.LIZIZ(recyclerView);
            if (numLIZIZ != null && (iIntValue = numLIZIZ.intValue() + 1) <= (iIntValue2 = numLIZIZ.intValue() + (LJII() * C0Z4P.LIZLLL(recyclerView, numLIZIZ)))) {
                while (true) {
                    linkedList.add(Integer.valueOf(iIntValue));
                    if (iIntValue == iIntValue2) {
                        break;
                    }
                    iIntValue++;
                }
            }
        }
        return linkedList;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final Queue LIZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = i;
        LinkedList linkedList = null;
        if (i >= 5) {
            Integer numLIZIZ = C0Z4P.LIZIZ(recyclerView);
            int i2 = this.LIZJ;
            if (numLIZIZ != null) {
                if (numLIZIZ.intValue() == i2) {
                    return null;
                }
                this.LIZJ = numLIZIZ.intValue();
                LinkedList linkedList2 = new LinkedList();
                int iIntValue = numLIZIZ.intValue() + 1;
                int iIntValue2 = numLIZIZ.intValue() + (LJII() * C0Z4P.LIZLLL(recyclerView, numLIZIZ));
                if (iIntValue <= iIntValue2) {
                    while (true) {
                        linkedList2.add(Integer.valueOf(iIntValue));
                        if (iIntValue == iIntValue2) {
                            break;
                        }
                        iIntValue++;
                    }
                }
                return linkedList2;
            }
        } else if (i <= -5) {
            Integer numLIZ = C0Z4P.LIZ(recyclerView);
            int i3 = this.LIZIZ;
            if (numLIZ != null) {
                if (numLIZ.intValue() == i3) {
                    return null;
                }
                this.LIZIZ = numLIZ.intValue();
                linkedList = new LinkedList();
                int iIntValue3 = numLIZ.intValue() - 1;
                int iIntValue4 = numLIZ.intValue() - (LJII() * C0Z4P.LIZLLL(recyclerView, numLIZ));
                if (iIntValue4 <= iIntValue3) {
                    while (true) {
                        linkedList.add(Integer.valueOf(iIntValue3));
                        if (iIntValue3 == iIntValue4) {
                            break;
                        }
                        iIntValue3--;
                    }
                }
            }
        }
        return linkedList;
    }
}
