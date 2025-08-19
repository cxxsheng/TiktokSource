package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dRQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054610dRQ {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final String LJIIL;
    public final Map<String, Object> LJIILIIL;
    public final InterfaceC1051350dMA LJIILJJIL;
    public final C03B7 LJIILL;
    public final Integer LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054610dRQ)) {
            return false;
        }
        C1054610dRQ c1054610dRQ = (C1054610dRQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1054610dRQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054610dRQ.LIZIZ) && this.LIZJ == c1054610dRQ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1054610dRQ.LIZLLL) && this.LJ == c1054610dRQ.LJ && this.LJFF == c1054610dRQ.LJFF && this.LJI == c1054610dRQ.LJI && this.LJII == c1054610dRQ.LJII && this.LJIIIIZZ == c1054610dRQ.LJIIIIZZ && this.LJIIIZ == c1054610dRQ.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1054610dRQ.LJIIJ) && this.LJIIJJI == c1054610dRQ.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1054610dRQ.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1054610dRQ.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1054610dRQ.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1054610dRQ.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1054610dRQ.LJIILLIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        int iHashCode2 = commentRoot == null ? 0 : commentRoot.hashCode();
        long j = this.LIZJ;
        int iHashCode3 = (((((((((((((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        String str = this.LJIIJ;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL.hashCode()) * 31;
        Map<String, Object> map = this.LJIILIIL;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LJIILJJIL;
        int iHashCode6 = (iHashCode5 + (interfaceC1051350dMA == null ? 0 : interfaceC1051350dMA.hashCode())) * 31;
        C03B7 c03b7 = this.LJIILL;
        int iHashCode7 = (iHashCode6 + (c03b7 == null ? 0 : c03b7.hashCode())) * 31;
        Integer num = this.LJIILLIIL;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "CloseCommentMobParams(enterFrom=" + this.LIZ + ", group=" + this.LIZIZ + ", stayTime=" + this.LIZJ + ", closeType=" + this.LIZLLL + ", isHotPlayer=" + this.LJ + ", isLandscapeStatus=" + this.LJFF + ", isLandscapeFirst=" + this.LJI + ", consumeCount=" + this.LJII + ", showCountFirstLevel=" + this.LJIIIIZZ + ", showCountSecondLevel=" + this.LJIIIZ + ", landingPage=" + this.LJIIJ + ", isCommentListFullScreen=" + this.LJIIJJI + ", enterMethod=" + this.LJIIL + ", mobExtra=" + this.LJIILIIL + ", commentTrackNode=" + this.LJIILJJIL + ", trackParams=" + this.LJIILL + ", commentReviewMix=" + this.LJIILLIIL + ')';
    }

    public C1054610dRQ(String enterFrom, CommentRoot<?> commentRoot, long j, String closeType, boolean z, int i, boolean z2, int i2, int i3, int i4, String str, boolean z3, String enterMethod, Map<String, Object> map, InterfaceC1051350dMA interfaceC1051350dMA, C03B7 c03b7, Integer num) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = commentRoot;
        this.LIZJ = j;
        this.LIZLLL = closeType;
        this.LJ = z;
        this.LJFF = i;
        this.LJI = z2;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = str;
        this.LJIIJJI = z3;
        this.LJIIL = enterMethod;
        this.LJIILIIL = map;
        this.LJIILJJIL = interfaceC1051350dMA;
        this.LJIILL = c03b7;
        this.LJIILLIIL = num;
    }
}
