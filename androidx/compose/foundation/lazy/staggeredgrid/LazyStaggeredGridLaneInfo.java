package androidx.compose.foundation.lazy.staggeredgrid;

import X.C0F2D;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class LazyStaggeredGridLaneInfo {
    public int LIZ;
    public int[] LIZIZ = new int[16];
    public final ArrayDeque<C0F2D> LIZJ = new ArrayDeque<>();

    public final void LJI() {
        ArraysKt___ArraysJvmKt.fill$default(this.LIZIZ, 0, 0, 0, 6, (Object) null);
        this.LIZJ.clear();
    }

    public final int LJFF(int i) {
        int i2 = this.LIZ;
        if (i >= i2) {
            if (i < this.LIZIZ.length + i2) {
                return r1[i - i2] - 1;
            }
        }
        return -1;
    }

    public final int[] LJ(int i) {
        ArrayDeque<C0F2D> arrayDeque = this.LIZJ;
        C0F2D c0f2d = (C0F2D) CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, CollectionsKt__CollectionsKt.binarySearch(arrayDeque, 0, arrayDeque.size(), new ALambdaS892S0100000_8((Comparable) Integer.valueOf(i), 33)));
        if (c0f2d != null) {
            return c0f2d.LIZIZ;
        }
        return null;
    }

    public final void LIZJ(int i) {
        int i2 = this.LIZ;
        int i3 = i - i2;
        if (i3 >= 0 && i3 < 131072) {
            LIZIZ(i3 + 1, 0);
        } else {
            int iMax = Math.max(i - (this.LIZIZ.length / 2), 0);
            this.LIZ = iMax;
            int i4 = iMax - i2;
            if (i4 >= 0) {
                int[] iArr = this.LIZIZ;
                if (i4 < iArr.length) {
                    ArraysKt.copyInto(iArr, iArr, 0, i4, iArr.length);
                }
                int[] iArr2 = this.LIZIZ;
                ArraysKt___ArraysJvmKt.fill(iArr2, 0, Math.max(0, iArr2.length - i4), this.LIZIZ.length);
            } else {
                int i5 = -i4;
                int[] iArr3 = this.LIZIZ;
                if (iArr3.length + i5 < 131072) {
                    LIZIZ(iArr3.length + i5 + 1, i5);
                } else {
                    if (i5 < iArr3.length) {
                        ArraysKt.copyInto(iArr3, iArr3, i5, 0, iArr3.length - i5);
                    }
                    int[] iArr4 = this.LIZIZ;
                    ArraysKt___ArraysJvmKt.fill(iArr4, 0, 0, Math.min(iArr4.length, i5));
                }
            }
        }
        while ((!this.LIZJ.isEmpty()) && this.LIZJ.first().LIZ < this.LIZ) {
            this.LIZJ.removeFirst();
        }
        while ((!this.LIZJ.isEmpty()) && this.LIZJ.last().LIZ > this.LIZ + this.LIZIZ.length) {
            this.LIZJ.removeLast();
        }
    }

    public final boolean LIZ(int i, int i2) {
        int iLJFF = LJFF(i);
        if (iLJFF != i2 && iLJFF != -1 && iLJFF != -2) {
            return false;
        }
        return true;
    }

    public final int LIZLLL(int i, int i2) {
        for (int i3 = i - 1; -1 < i3; i3--) {
            if (LIZ(i3, i2)) {
                return i3;
            }
        }
        return -1;
    }

    public final void LJII(int i, int i2) {
        if (i >= 0) {
            LIZJ(i);
            this.LIZIZ[i - this.LIZ] = i2 + 1;
        } else {
            "Negative lanes are not supported".toString();
            throw new IllegalArgumentException("Negative lanes are not supported");
        }
    }

    public final void LIZIZ(int i, int i2) {
        if (i <= 131072) {
            int[] iArr = this.LIZIZ;
            if (iArr.length < i) {
                int length = iArr.length;
                while (length < i) {
                    length *= 2;
                }
                int[] iArr2 = new int[length];
                ArraysKt.copyInto$default(this.LIZIZ, iArr2, i2, 0, 0, 12, (Object) null);
                this.LIZIZ = iArr2;
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Requested item capacity ");
        sb.append(i);
        sb.append(" is larger than max supported: 131072!");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
