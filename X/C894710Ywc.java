package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.PreloadTriggerSource;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;

/* renamed from: X.0Ywc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C894710Ywc implements IAsyncPrefetchStrategy {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public long LIZJ() {
        return 0L;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final boolean LJ() {
        return true;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final IntProgression LJI(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return null;
    }

    public int LJII() {
        return 2;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public long timeout() {
        return 50L;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final PreloadTriggerSource getPreloadTrigger() {
        return IAsyncPrefetchStrategy.DefaultImpls.getPreloadTrigger(this);
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final IntProgression LJFF(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final IntProgression LIZLLL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Integer numLIZIZ = C0Z4P.LIZIZ(recyclerView);
        if (numLIZIZ != null) {
            return new IntRange(numLIZIZ.intValue() + 1, numLIZIZ.intValue() + Math.min(C0Z4P.LIZLLL(recyclerView, numLIZIZ) * 2, LJII()));
        }
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final Integer LIZIZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
    public final Queue<Integer> onScrollStateChanged(RecyclerView recyclerView, int i) {
        Integer numLIZ;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinkedList linkedList = new LinkedList();
        if (i == 0) {
            int i2 = this.LIZ;
            if (i2 >= 5) {
                Integer numLIZIZ = C0Z4P.LIZIZ(recyclerView);
                if (numLIZIZ != null && (iIntValue3 = numLIZIZ.intValue() + 1) <= (iIntValue4 = numLIZIZ.intValue() + (LJII() * C0Z4P.LIZLLL(recyclerView, numLIZIZ)))) {
                    while (true) {
                        linkedList.add(Integer.valueOf(iIntValue3));
                        if (iIntValue3 == iIntValue4) {
                            break;
                        }
                        iIntValue3++;
                    }
                }
            } else if (i2 <= -5 && (numLIZ = C0Z4P.LIZ(recyclerView)) != null && (iIntValue2 = numLIZ.intValue() - (LJII() * C0Z4P.LIZLLL(recyclerView, numLIZ))) <= numLIZ.intValue() - 1) {
                while (true) {
                    linkedList.add(Integer.valueOf(iIntValue));
                    if (iIntValue == iIntValue2) {
                        break;
                    }
                    iIntValue--;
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
