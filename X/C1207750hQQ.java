package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207750hQQ {
    public static final /* synthetic */ int LJJII = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;
    public final String LJJIFFI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207750hQQ)) {
            return false;
        }
        C1207750hQQ c1207750hQQ = (C1207750hQQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1207750hQQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1207750hQQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1207750hQQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1207750hQQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1207750hQQ.LJ) && Intrinsics.areEqual(this.LJFF, c1207750hQQ.LJFF) && Intrinsics.areEqual(this.LJI, c1207750hQQ.LJI) && Intrinsics.areEqual(this.LJII, c1207750hQQ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1207750hQQ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1207750hQQ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1207750hQQ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1207750hQQ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1207750hQQ.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1207750hQQ.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1207750hQQ.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1207750hQQ.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1207750hQQ.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1207750hQQ.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1207750hQQ.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1207750hQQ.LJIJI) && this.LJIJJ == c1207750hQQ.LJIJJ && this.LJIJJLI == c1207750hQQ.LJIJJLI && Intrinsics.areEqual(this.LJIL, c1207750hQQ.LJIL) && Intrinsics.areEqual(this.LJJ, c1207750hQQ.LJJ) && Intrinsics.areEqual(this.LJJI, c1207750hQQ.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c1207750hQQ.LJJIFFI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        String str = this.LJII;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode7 = (((((((((((((((((((((((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31) + this.LJIIZILJ.hashCode()) * 31) + this.LJIJ.hashCode()) * 31) + this.LJIJI.hashCode()) * 31) + this.LJIJJ) * 31) + this.LJIJJLI) * 31) + this.LJIL.hashCode()) * 31) + this.LJJ.hashCode()) * 31) + this.LJJI.hashCode()) * 31;
        String str7 = this.LJJIFFI;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return O.C("SearchAiEntityParam(query=", this.LIZ, ", conversationId=", this.LIZIZ, ", searchId=", this.LIZJ, ", enterFrom=", this.LIZLLL, ", enterFromSecond=", this.LJ, ", enterMethod=", this.LJFF, ", relatedkeyword=", this.LJI, ", hitScene=", this.LJII, ", extraLogData=", this.LJIIIIZZ, ", groupId=", this.LJIIIZ, ", clientServerExtra=", this.LJIIJ, ", aiEntitySearchScene=", this.LJIIJJI, ", entityExtraParams=", this.LJIIL, ", subjectId=", this.LJIILIIL, ", titleText=", this.LJIILJJIL, ", listResultType=", this.LJIILL, ", searchResultId=", this.LJIILLIIL, ", tokenType=", this.LJIIZILJ, ", entityType=", this.LJIJ, ", generalOrAiSearchId=", this.LJIJI, ", recommendPointNum=", Integer.valueOf(this.LJIJJ), ", complaintPointNum=", Integer.valueOf(this.LJIJJLI), ", imprId=", this.LJIL, ", logPb=", this.LJJ, ", listItemId=", this.LJJI, ", isAladdin=", this.LJJIFFI, ')');
    }

    public C1207750hQQ(String query, String conversationId, String searchId, String enterFrom, String enterFromSecond, String enterMethod, String relatedkeyword, String str, String str2, String str3, String str4, String str5, String str6, String subjectId, String titleText, String listResultType, String searchResultId, String tokenType, String entityType, String generalOrAiSearchId, String imprId, String logPb, String listItemId, String str7) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(relatedkeyword, "relatedkeyword");
        Intrinsics.checkNotNullParameter(subjectId, "subjectId");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(listResultType, "listResultType");
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(generalOrAiSearchId, "generalOrAiSearchId");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(listItemId, "listItemId");
        this.LIZ = query;
        this.LIZIZ = conversationId;
        this.LIZJ = searchId;
        this.LIZLLL = enterFrom;
        this.LJ = enterFromSecond;
        this.LJFF = enterMethod;
        this.LJI = relatedkeyword;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
        this.LJIILIIL = subjectId;
        this.LJIILJJIL = titleText;
        this.LJIILL = listResultType;
        this.LJIILLIIL = searchResultId;
        this.LJIIZILJ = tokenType;
        this.LJIJ = entityType;
        this.LJIJI = generalOrAiSearchId;
        this.LJIJJ = 0;
        this.LJIJJLI = 0;
        this.LJIL = imprId;
        this.LJJ = logPb;
        this.LJJI = listItemId;
        this.LJJIFFI = str7;
    }
}
