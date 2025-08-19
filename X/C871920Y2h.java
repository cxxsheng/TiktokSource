package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871920Y2h {
    public static final /* synthetic */ int LJIIL = 0;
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C871920Y2h)) {
            return false;
        }
        C871920Y2h c871920Y2h = (C871920Y2h) obj;
        return Intrinsics.areEqual(this.LIZ, c871920Y2h.LIZ) && this.LIZIZ == c871920Y2h.LIZIZ && Intrinsics.areEqual(this.LIZJ, c871920Y2h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c871920Y2h.LIZLLL) && Intrinsics.areEqual(this.LJ, c871920Y2h.LJ) && Intrinsics.areEqual(this.LJFF, c871920Y2h.LJFF) && Intrinsics.areEqual(this.LJI, c871920Y2h.LJI) && this.LJII == c871920Y2h.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c871920Y2h.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c871920Y2h.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c871920Y2h.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c871920Y2h.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31;
        String str = this.LJIIJJI;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return O.C("EventParam(authorId=", this.LIZ, ", awemeType=", Integer.valueOf(this.LIZIZ), ", enterFrom=", this.LIZJ, ", enterMethod=", this.LIZLLL, ", groupId=", this.LJ, ", imprId=", this.LJFF, ", logPb=", this.LJI, ", rank=", Integer.valueOf(this.LJII), ", searchId=", this.LJIIIIZZ, ", searchKeyword=", this.LJIIIZ, ", searchResultId=", this.LJIIJ, ", tokenType=", this.LJIIJJI, ')');
    }

    public C871920Y2h(int i, String authorId, String enterFrom, String enterMethod, String groupId, String imprId, String logPb, String searchId, int i2, String searchKeyword, String searchResultId, String str) {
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
    }
}
