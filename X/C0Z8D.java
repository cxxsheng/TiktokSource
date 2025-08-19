package X;

import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8D, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8D {
    public final long LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final BusinessDataItem LJI;
    public final boolean LJII;
    public final Long LJIIIIZZ;
    public final Long LJIIIZ;
    public final Map<String, String> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z8D)) {
            return false;
        }
        C0Z8D c0z8d = (C0Z8D) obj;
        return this.LIZ == c0z8d.LIZ && this.LIZIZ == c0z8d.LIZIZ && this.LIZJ == c0z8d.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0z8d.LIZLLL) && Intrinsics.areEqual(this.LJ, c0z8d.LJ) && Intrinsics.areEqual(this.LJFF, c0z8d.LJFF) && Intrinsics.areEqual(this.LJI, c0z8d.LJI) && this.LJII == c0z8d.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0z8d.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0z8d.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0z8d.LJIIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BusinessDataItem businessDataItem = this.LJI;
        int iHashCode4 = (((iHashCode3 + (businessDataItem == null ? 0 : businessDataItem.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Long l = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIIIZ;
        return ((iHashCode5 + (l2 != null ? l2.hashCode() : 0)) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "CardRenderRecord(cost=" + this.LIZ + ", position=" + this.LIZIZ + ", isFirstScreenDrawing=" + this.LIZJ + ", renderType=" + this.LIZLLL + ", cardType=" + this.LJ + ", cardTypeName=" + this.LJFF + ", data=" + this.LJI + ", isCached=" + this.LJII + ", start=" + this.LJIIIIZZ + ", realStart=" + this.LJIIIZ + ", extra=" + this.LJIIJ + ')';
    }

    public C0Z8D(long j, int i, boolean z, String str, String str2, String str3, BusinessDataItem businessDataItem, boolean z2, Long l, Long l2, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = businessDataItem;
        this.LJII = z2;
        this.LJIIIIZZ = l;
        this.LJIIIZ = l2;
        this.LJIIJ = extra;
    }
}
