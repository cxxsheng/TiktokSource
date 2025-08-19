package androidx.compose.foundation.lazy.grid;

import X.C0F2O;
import X.C0F2X;
import X.C387630F1q;
import X.C387660F1t;
import X.C387690F1w;
import X.InterfaceC388160F3r;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS23S0001000_8;

/* loaded from: classes54.dex */
public final class LazyGridSpanLayoutProvider {
    public final LazyGridIntervalContent LIZ;
    public final ArrayList<C0F2O> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final List<Integer> LJI;
    public List<C387630F1q> LJII;
    public int LJIIIIZZ;

    public final int LIZLLL() {
        return this.LIZ.LIZIZ.LIZIZ;
    }

    public final int LIZ() {
        return ((int) Math.sqrt((LIZLLL() * 1.0d) / this.LJIIIIZZ)) + 1;
    }

    public LazyGridSpanLayoutProvider(LazyGridIntervalContent lazyGridIntervalContent) {
        this.LIZ = lazyGridIntervalContent;
        ArrayList<C0F2O> arrayList = new ArrayList<>();
        arrayList.add(new C0F2O(0, 0));
        this.LIZIZ = arrayList;
        this.LJFF = -1;
        this.LJI = new ArrayList();
        this.LJII = CollectionsKt__CollectionsKt.emptyList();
    }

    public final int LJ(int i) {
        C0F2X c0f2x = new InterfaceC388160F3r() { // from class: X.0F2X
        };
        C387690F1w<C387660F1t> c387690F1w = this.LIZ.LIZIZ.get(i);
        return (int) c387690F1w.LIZJ.LIZIZ.invoke(c0f2x, Integer.valueOf(i - c387690F1w.LIZ)).LIZ;
    }

    public final int LIZJ(int i) {
        int i2;
        if (LIZLLL() <= 0) {
            return 0;
        }
        if (i < LIZLLL()) {
            if (!this.LIZ.LIZJ) {
                return i / this.LJIIIIZZ;
            }
            int iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(this.LIZIZ, 0, 0, new ALambdaS23S0001000_8(i, 0), 3, (Object) null);
            if (iBinarySearch$default < 0) {
                iBinarySearch$default = (-iBinarySearch$default) - 2;
            }
            int iLIZ = LIZ() * iBinarySearch$default;
            int i3 = this.LIZIZ.get(iBinarySearch$default).LIZ;
            if (i3 <= i) {
                int i4 = 0;
                while (i3 < i) {
                    int i5 = i3 + 1;
                    int iLJ = LJ(i3);
                    i4 += iLJ;
                    int i6 = this.LJIIIIZZ;
                    if (i4 >= i6) {
                        iLIZ++;
                        if (i4 == i6) {
                            i4 = 0;
                        } else {
                            i4 = iLJ;
                        }
                    }
                    if (iLIZ % LIZ() == 0 && iLIZ / LIZ() >= this.LIZIZ.size()) {
                        ArrayList<C0F2O> arrayList = this.LIZIZ;
                        if (i4 > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        arrayList.add(new C0F2O(i5 - i2, 0));
                    }
                    i3 = i5;
                }
                if (i4 + LJ(i) > this.LJIIIIZZ) {
                    return iLIZ + 1;
                }
                return iLIZ;
            }
            "currentItemIndex > itemIndex".toString();
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        "ItemIndex > total count".toString();
        throw new IllegalArgumentException("ItemIndex > total count");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C387620F1p LIZIZ(int r9) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LIZIZ(int):X.0F1p");
    }
}
