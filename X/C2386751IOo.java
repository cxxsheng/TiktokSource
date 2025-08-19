package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1IOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386751IOo {
    public int LIZIZ;
    public int LIZLLL;
    public int LJFF;
    public int LJI;
    public int LJII;
    public AbstractC2386741IOn[] LIZ = new AbstractC2386741IOn[16];
    public int[] LIZJ = new int[16];
    public Object[] LJ = new Object[16];

    public static int LIZIZ(int i) {
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    @Deprecated(message = "toString() will return the default implementation from Any. Did you mean to use toDebugString()?", replaceWith = @ReplaceWith(expression = "toDebugString()", imports = {}))
    public final String toString() {
        return super.toString();
    }

    public final void LIZ() {
        this.LIZIZ = 0;
        this.LIZLLL = 0;
        ArraysKt___ArraysJvmKt.fill(this.LJ, (Object) null, 0, this.LJFF);
        this.LJFF = 0;
    }

    public final AbstractC2386741IOn LIZLLL() {
        AbstractC2386741IOn abstractC2386741IOn = this.LIZ[this.LIZIZ - 1];
        Intrinsics.checkNotNull(abstractC2386741IOn);
        return abstractC2386741IOn;
    }

    public final void LJ(AbstractC2386741IOn abstractC2386741IOn) {
        if (abstractC2386741IOn.LIZ == 0 && abstractC2386741IOn.LIZIZ == 0) {
            LJFF(abstractC2386741IOn);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot push ");
        sb.append(abstractC2386741IOn);
        sb.append(" without arguments because it expects ");
        sb.append(abstractC2386741IOn.LIZ);
        sb.append(" ints and ");
        sb.append(abstractC2386741IOn.LIZIZ);
        sb.append(" objects.");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void LJFF(AbstractC2386741IOn abstractC2386741IOn) {
        this.LJI = 0;
        this.LJII = 0;
        int i = this.LIZIZ;
        if (i == this.LIZ.length) {
            Object[] objArrCopyOf = Arrays.copyOf(this.LIZ, this.LIZIZ + RangesKt___RangesKt.coerceAtMost(i, 1024));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.LIZ = (AbstractC2386741IOn[]) objArrCopyOf;
        }
        int i2 = this.LIZLLL + abstractC2386741IOn.LIZ;
        int[] iArr = this.LIZJ;
        int length = iArr.length;
        if (i2 > length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, RangesKt___RangesKt.coerceAtLeast(length + RangesKt___RangesKt.coerceAtMost(length, 1024), i2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.LIZJ = iArrCopyOf;
        }
        int i3 = this.LJFF + abstractC2386741IOn.LIZIZ;
        Object[] objArr = this.LJ;
        int length2 = objArr.length;
        if (i3 > length2) {
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, RangesKt___RangesKt.coerceAtLeast(length2 + RangesKt___RangesKt.coerceAtMost(length2, 1024), i3));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
            this.LJ = objArrCopyOf2;
        }
        AbstractC2386741IOn[] abstractC2386741IOnArr = this.LIZ;
        int i4 = this.LIZIZ;
        this.LIZIZ = i4 + 1;
        abstractC2386741IOnArr[i4] = abstractC2386741IOn;
        this.LIZLLL += abstractC2386741IOn.LIZ;
        this.LJFF += abstractC2386741IOn.LIZIZ;
    }

    public final void LIZJ(C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv) {
        int i;
        if (this.LIZIZ != 0) {
            C1IP2 c1ip2 = new C1IP2(this);
            do {
                AbstractC2386741IOn abstractC2386741IOn = c1ip2.LIZLLL.LIZ[c1ip2.LIZ];
                Intrinsics.checkNotNull(abstractC2386741IOn);
                abstractC2386741IOn.LIZ(c1ip2, c1ip8, c2386701IOj, c2386301IMv);
                int i2 = c1ip2.LIZ;
                C2386751IOo c2386751IOo = c1ip2.LIZLLL;
                if (i2 >= c2386751IOo.LIZIZ) {
                    break;
                }
                AbstractC2386741IOn abstractC2386741IOn2 = c2386751IOo.LIZ[i2];
                Intrinsics.checkNotNull(abstractC2386741IOn2);
                c1ip2.LIZIZ += abstractC2386741IOn2.LIZ;
                c1ip2.LIZJ += abstractC2386741IOn2.LIZIZ;
                i = c1ip2.LIZ + 1;
                c1ip2.LIZ = i;
            } while (i < c1ip2.LIZLLL.LIZIZ);
        }
        LIZ();
    }
}
