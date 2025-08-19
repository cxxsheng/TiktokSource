package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985290bdc {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public String[] LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C985290bdc() {
        int i = 0;
        this(i, i, i, i, i, i, i, i, i, i, i, 8191);
    }

    public final String toString() {
        return "FeedMemoryInfo(feedHolderCreateCount=" + this.LIZ + ", feedBindCount=" + this.LIZIZ + ", feedDataCount=" + this.LIZJ + ", diamondCardCount=" + this.LIZLLL + ", diamondCards=" + Arrays.toString(this.LJ) + ", feedLynxBindCount=" + this.LJFF + ", feedLynxCreateCount=" + this.LJI + ", feedLynxReleaseCount=" + this.LJII + ", feedLynxShowCount=" + this.LJIIIIZZ + ", feedLynxCachedCount=" + this.LJIIIZ + ", feedLynxRecycledPoolCount=" + this.LJIIJ + ", feedLynxPrerenderPoolCount=" + this.LJIIJJI + ", feedLynxPreloadPoolCount=" + this.LJIIL + ')';
    }

    public final int hashCode() {
        int iHashCode;
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String[] strArr = this.LJ;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        return ((((((((((((((((i + iHashCode) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C985290bdc.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.locallife.aweme.groupon.container.api.FeedMemoryInfo");
        C985290bdc c985290bdc = (C985290bdc) obj;
        if (this.LIZ != c985290bdc.LIZ || this.LIZIZ != c985290bdc.LIZIZ || this.LIZJ != c985290bdc.LIZJ || this.LIZLLL != c985290bdc.LIZLLL) {
            return false;
        }
        String[] strArr = this.LJ;
        if (strArr != null) {
            String[] strArr2 = c985290bdc.LJ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (c985290bdc.LJ != null) {
            return false;
        }
        if (this.LJFF == c985290bdc.LJFF && this.LJI == c985290bdc.LJI && this.LJII == c985290bdc.LJII && this.LJIIIIZZ == c985290bdc.LJIIIIZZ && this.LJIIIZ == c985290bdc.LJIIIZ && this.LJIIJ == c985290bdc.LJIIJ && this.LJIIJJI == c985290bdc.LJIIJJI && this.LJIIL == c985290bdc.LJIIL) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C985290bdc(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        int i13;
        int i14 = i11;
        int i15 = i10;
        int i16 = i9;
        int i17 = i8;
        int i18 = i7;
        int i19 = i6;
        int i20 = i5;
        int i21 = i4;
        int i22 = i3;
        int i23 = i2;
        int i24 = (i12 & 1) != 0 ? -1 : i;
        i23 = (i12 & 2) != 0 ? -1 : i23;
        i22 = (i12 & 4) != 0 ? -1 : i22;
        if ((i12 & 8) != 0) {
            i13 = -1;
        } else {
            i13 = 0;
        }
        this(i24, i23, i22, i13, null, (i12 & 32) != 0 ? -1 : i21, (i12 & 64) != 0 ? -1 : i20, (i12 & 128) != 0 ? -1 : i19, (i12 & 256) != 0 ? -1 : i18, (i12 & 512) != 0 ? -1 : i17, (i12 & 1024) != 0 ? -1 : i16, (i12 & 2048) != 0 ? -1 : i15, (i12 & 4096) != 0 ? -1 : i14);
    }

    public C985290bdc(int i, int i2, int i3, int i4, String[] strArr, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = strArr;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = i9;
        this.LJIIJ = i10;
        this.LJIIJJI = i11;
        this.LJIIL = i12;
    }
}
