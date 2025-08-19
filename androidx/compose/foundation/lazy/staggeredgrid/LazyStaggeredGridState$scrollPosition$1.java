package androidx.compose.foundation.lazy.staggeredgrid;

import X.C387680F1v;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class LazyStaggeredGridState$scrollPosition$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, int[]> {
    public LazyStaggeredGridState$scrollPosition$1(Object obj) {
        super(2, obj, LazyStaggeredGridState.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ int[] invoke(Integer num, Integer num2) {
        return invoke(num.intValue(), num2.intValue());
    }

    public final int[] invoke(int i, int i2) {
        int length = i;
        LazyStaggeredGridState lazyStaggeredGridState = (LazyStaggeredGridState) this.receiver;
        lazyStaggeredGridState.getClass();
        int[] iArr = new int[i2];
        C387680F1v c387680F1v = lazyStaggeredGridState.LJIILL;
        int iMin = 0;
        if (c387680F1v != null && c387680F1v.LIZ(length)) {
            ArraysKt___ArraysJvmKt.fill$default(iArr, length, 0, 0, 6, (Object) null);
        } else {
            lazyStaggeredGridState.LIZJ.LIZJ(length + i2);
            int iLJFF = lazyStaggeredGridState.LIZJ.LJFF(length);
            if (iLJFF != -2 && iLJFF != -1) {
                if (iLJFF >= 0) {
                    iMin = Math.min(iLJFF, i2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Expected positive lane number, got ");
                    sb.append(iLJFF);
                    sb.append(" instead.");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
            }
            int i3 = iMin - 1;
            int iLIZLLL = length;
            while (true) {
                if (-1 >= i3) {
                    break;
                }
                iLIZLLL = lazyStaggeredGridState.LIZJ.LIZLLL(iLIZLLL, i3);
                iArr[i3] = iLIZLLL;
                if (iLIZLLL == -1) {
                    ArraysKt___ArraysJvmKt.fill$default(iArr, -1, 0, i3, 2, (Object) null);
                    break;
                }
                i3--;
            }
            iArr[iMin] = length;
            for (int i4 = iMin + 1; i4 < i2; i4++) {
                LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo = lazyStaggeredGridState.LIZJ;
                length++;
                int length2 = lazyStaggeredGridLaneInfo.LIZ + lazyStaggeredGridLaneInfo.LIZIZ.length;
                while (true) {
                    if (length < length2) {
                        if (!lazyStaggeredGridLaneInfo.LIZ(length, i4)) {
                            length++;
                        }
                    } else {
                        length = lazyStaggeredGridLaneInfo.LIZ + lazyStaggeredGridLaneInfo.LIZIZ.length;
                        break;
                    }
                }
                iArr[i4] = length;
            }
        }
        return iArr;
    }
}
