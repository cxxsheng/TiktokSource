package X;

import java.util.List;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F1F, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F1F {
    public final int LIZ;
    public final C0F13[] LIZIZ;
    public final C0F2U LIZJ;
    public final List<C387630F1q> LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;

    public final C0F13[] LIZ(int i, int i2, int i3) {
        int i4;
        int i5;
        C0F13[] c0f13Arr = this.LIZIZ;
        int length = c0f13Arr.length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < length) {
            C0F13 c0f13 = c0f13Arr[i6];
            int i9 = i7 + 1;
            int i10 = (int) this.LIZLLL.get(i7).LIZ;
            int i11 = this.LIZJ.LIZIZ[i8];
            if (this.LJ) {
                i4 = this.LIZ;
                i5 = i8;
            } else {
                i4 = i8;
                i5 = this.LIZ;
            }
            c0f13.LIZLLL(i, i11, i2, i3, i4, i5);
            i8 += i10;
            i6++;
            i7 = i9;
        }
        return this.LIZIZ;
    }

    public C0F1F(int i, C0F13[] c0f13Arr, C0F2U c0f2u, List<C387630F1q> list, boolean z, int i2) {
        this.LIZ = i;
        this.LIZIZ = c0f13Arr;
        this.LIZJ = c0f2u;
        this.LIZLLL = list;
        this.LJ = z;
        this.LJFF = i2;
        int iMax = 0;
        for (C0F13 c0f13 : c0f13Arr) {
            iMax = Math.max(iMax, c0f13.LJIIL);
        }
        this.LJI = iMax;
        this.LJII = RangesKt___RangesKt.coerceAtLeast(iMax + this.LJFF, 0);
    }
}
