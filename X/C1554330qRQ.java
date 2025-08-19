package X;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554330qRQ {
    public String LIZ;
    public String LIZIZ;
    public final boolean LIZJ;
    public final Map<String, String> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public Integer LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public int LJIIJ;
    public final int LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public final String LJIILJJIL;

    public C1554330qRQ() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554330qRQ)) {
            return false;
        }
        C1554330qRQ c1554330qRQ = (C1554330qRQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1554330qRQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554330qRQ.LIZIZ) && this.LIZJ == c1554330qRQ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1554330qRQ.LIZLLL) && this.LJ == c1554330qRQ.LJ && this.LJFF == c1554330qRQ.LJFF && Intrinsics.areEqual(this.LJI, c1554330qRQ.LJI) && this.LJII == c1554330qRQ.LJII && this.LJIIIIZZ == c1554330qRQ.LJIIIIZZ && this.LJIIIZ == c1554330qRQ.LJIIIZ && this.LJIIJ == c1554330qRQ.LJIIJ && this.LJIIJJI == c1554330qRQ.LJIIJJI && this.LJIIL == c1554330qRQ.LJIIL && this.LJIILIIL == c1554330qRQ.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1554330qRQ.LJIILJJIL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        boolean z = this.LIZJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode2 = (((iHashCode + i) * 31) + this.LIZLLL.hashCode()) * 31;
        boolean z2 = this.LJ;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (iHashCode2 + i2) * 31;
        boolean z3 = this.LJFF;
        int i4 = z3;
        if (z3 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        Integer num = this.LJI;
        int iHashCode3 = (i5 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z4 = this.LJII;
        int i6 = z4;
        if (z4 != 0) {
            i6 = 1;
        }
        int i7 = (((((((((iHashCode3 + i6) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        long j = this.LJIIL;
        int i8 = (((i7 + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIILIIL ? 1 : 0)) * 31;
        String str = this.LJIILJJIL;
        return i8 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WebUrlData(webUrl=" + this.LIZ + ", webTitle=" + this.LIZIZ + ", hideNavBar=" + this.LIZJ + ", queryParams=" + this.LIZLLL + ", useOrdinaryWeb=" + this.LJ + ", showReport=" + this.LJFF + ", backgroundColor=" + this.LJI + ", forbiddenJump=" + this.LJII + ", preloadWeb=" + this.LJIIIIZZ + ", useWebUrl=" + this.LJIIIZ + ", webType=" + this.LJIIJ + ", appAdFrom=" + this.LJIIJJI + ", userClickTime=" + this.LJIIL + ", isFromLynxLandPage=" + this.LJIILIIL + ", secondPagePreloadChannelName=" + this.LJIILJJIL + ')';
    }

    public C1554330qRQ(Object obj) {
        Map<String, String> queryParams = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = false;
        this.LIZLLL = queryParams;
        this.LJ = true;
        this.LJFF = false;
        this.LJI = null;
        this.LJII = true;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
        this.LJIIL = 0L;
        this.LJIILIIL = false;
        this.LJIILJJIL = null;
    }
}
