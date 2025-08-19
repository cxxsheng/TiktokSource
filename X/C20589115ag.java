package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20589115ag {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final Long LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final List<String> LJFF;
    public final List<String> LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20589115ag)) {
            return false;
        }
        C20589115ag c20589115ag = (C20589115ag) obj;
        return Intrinsics.areEqual(this.LIZ, c20589115ag.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20589115ag.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20589115ag.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20589115ag.LIZLLL) && Intrinsics.areEqual(this.LJ, c20589115ag.LJ) && Intrinsics.areEqual(this.LJFF, c20589115ag.LJFF) && Intrinsics.areEqual(this.LJI, c20589115ag.LJI) && Intrinsics.areEqual(this.LJII, c20589115ag.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20589115ag.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20589115ag.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20589115ag.LJIIJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "CommentStruct(orderId=" + this.LIZ + ", productId=" + this.LIZIZ + ", content=" + this.LIZJ + ", contentCount=" + this.LIZLLL + ", rankGood=" + this.LJ + ", photos=" + this.LJFF + ", videos=" + this.LJI + ", price=" + this.LJII + ", sales=" + this.LJIIIIZZ + ", imageUrls=" + this.LJIIIZ + ", productTitle=" + this.LJIIJ + ')';
    }

    public C20589115ag() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C20589115ag(Long l, Long l2, String str, Long l3, Long l4, List<String> list, List<String> list2, String str2, String str3, List<String> list3, String str4) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = l3;
        this.LJ = l4;
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = list3;
        this.LJIIJ = str4;
    }
}
