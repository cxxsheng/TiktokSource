package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054710dRa {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Comment LJFF;
    public final String LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final Boolean LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final InterfaceC1051350dMA LJIILIIL;
    public final Map<String, String> LJIILJJIL;

    public C1054710dRa() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054710dRa)) {
            return false;
        }
        C1054710dRa c1054710dRa = (C1054710dRa) obj;
        return Intrinsics.areEqual(this.LIZ, c1054710dRa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054710dRa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054710dRa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1054710dRa.LIZLLL) && Intrinsics.areEqual(this.LJ, c1054710dRa.LJ) && Intrinsics.areEqual(this.LJFF, c1054710dRa.LJFF) && Intrinsics.areEqual(this.LJI, c1054710dRa.LJI) && Intrinsics.areEqual(this.LJII, c1054710dRa.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1054710dRa.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1054710dRa.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1054710dRa.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1054710dRa.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1054710dRa.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1054710dRa.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1054710dRa.LJIILJJIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = (iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Comment comment = this.LJFF;
        int iHashCode6 = (iHashCode5 + (comment == null ? 0 : comment.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (interfaceC1051350dMA == null ? 0 : interfaceC1051350dMA.hashCode())) * 31;
        Map<String, String> map = this.LJIILJJIL;
        return iHashCode14 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "CommentReportMobParam(enterFrom=" + this.LIZ + ", commentRoot=" + this.LIZIZ + ", commentId=" + this.LIZJ + ", pageType=" + this.LIZLLL + ", enterMethod=" + this.LJ + ", comment=" + this.LJFF + ", panelType=" + this.LJI + ", multiCommentCnt=" + this.LJII + ", fansNum=" + this.LJIIIIZZ + ", isInflow=" + this.LJIIIZ + ", innerInFlow=" + this.LJIIJ + ", managerSearchQuery=" + this.LJIIJJI + ", managerFilterChoice=" + this.LJIIL + ", cmtTrackNode=" + this.LJIILIIL + ", extraMobParams=" + this.LJIILJJIL + ')';
    }

    public C1054710dRa(String str, CommentRoot commentRoot, String str2, Comment comment, String str3, Integer num, Integer num2, Boolean bool, Boolean bool2, String str4, String str5, InterfaceC1051350dMA interfaceC1051350dMA, Map map, int i) {
        str3 = (i & 64) != 0 ? null : str3;
        num = (i & 128) != 0 ? null : num;
        num2 = (i & 256) != 0 ? null : num2;
        bool = (i & 512) != 0 ? Boolean.FALSE : bool;
        bool2 = (i & 1024) != 0 ? Boolean.FALSE : bool2;
        str4 = (i & 2048) != 0 ? null : str4;
        str5 = (i & 4096) != 0 ? null : str5;
        interfaceC1051350dMA = (i & 8192) != 0 ? null : interfaceC1051350dMA;
        Map map2 = (i & 16384) == 0 ? map : null;
        this.LIZ = str;
        this.LIZIZ = commentRoot;
        this.LIZJ = str2;
        this.LIZLLL = "list";
        this.LJ = "click_report_button";
        this.LJFF = comment;
        this.LJI = str3;
        this.LJII = num;
        this.LJIIIIZZ = num2;
        this.LJIIIZ = bool;
        this.LJIIJ = bool2;
        this.LJIIJJI = str4;
        this.LJIIL = str5;
        this.LJIILIIL = interfaceC1051350dMA;
        this.LJIILJJIL = map2;
    }
}
