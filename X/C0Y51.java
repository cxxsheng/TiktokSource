package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y51, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y51 {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Y51)) {
            return false;
        }
        C0Y51 c0y51 = (C0Y51) obj;
        return Intrinsics.areEqual(this.LIZ, c0y51.LIZ) && this.LIZIZ == c0y51.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0y51.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0y51.LIZLLL) && Intrinsics.areEqual(this.LJ, c0y51.LJ) && Intrinsics.areEqual(this.LJFF, c0y51.LJFF) && Intrinsics.areEqual(this.LJI, c0y51.LJI) && this.LJII == c0y51.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0y51.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0y51.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0y51.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0y51.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0y51.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0y51.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31;
        String str = this.LJIIJJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILIIL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return O.C("EventParam(authorId=", this.LIZ, ", awemeType=", Integer.valueOf(this.LIZIZ), ", enterFrom=", this.LIZJ, ", enterMethod=", this.LIZLLL, ", groupId=", this.LJ, ", imprId=", this.LJFF, ", logPb=", this.LJI, ", rank=", Integer.valueOf(this.LJII), ", searchId=", this.LJIIIIZZ, ", searchKeyword=", this.LJIIIZ, ", searchResultId=", this.LJIIJ, ", tokenType=", this.LJIIJJI, ", dcm=", this.LJIIL, ", btm=", this.LJIILIIL, ')');
    }

    public C0Y51(int i, int i2, String authorId, String enterFrom, String enterMethod, String groupId, String imprId, String logPb, String searchId, String searchKeyword, String searchResultId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        this.LIZ = authorId;
        this.LIZIZ = i;
        this.LIZJ = enterFrom;
        this.LIZLLL = enterMethod;
        this.LJ = groupId;
        this.LJFF = imprId;
        this.LJI = logPb;
        this.LJII = i2;
        this.LJIIIIZZ = searchId;
        this.LJIIIZ = searchKeyword;
        this.LJIIJ = searchResultId;
        this.LJIIJJI = str;
        this.LJIIL = str2;
        this.LJIILIIL = str3;
    }
}
