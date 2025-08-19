package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062850dei {
    public final String LIZ;
    public final String LIZIZ;
    public final CommentRoot<?> LIZJ;
    public final String LIZLLL;
    public String LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final InterfaceC1051350dMA LJIIIZ;
    public final C1062920dep LJIIJ;
    public final C1918430zug LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1062850dei)) {
            return false;
        }
        C1062850dei c1062850dei = (C1062850dei) obj;
        return Intrinsics.areEqual(this.LIZ, c1062850dei.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1062850dei.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1062850dei.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1062850dei.LIZLLL) && Intrinsics.areEqual(this.LJ, c1062850dei.LJ) && this.LJFF == c1062850dei.LJFF && this.LJI == c1062850dei.LJI && this.LJII == c1062850dei.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1062850dei.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1062850dei.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1062850dei.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1062850dei.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZJ;
        int iHashCode2 = (((iHashCode + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        InterfaceC1051350dMA interfaceC1051350dMA = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (interfaceC1051350dMA == null ? 0 : interfaceC1051350dMA.hashCode())) * 31;
        C1062920dep c1062920dep = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (c1062920dep == null ? 0 : c1062920dep.hashCode())) * 31;
        C1918430zug c1918430zug = this.LJIIJJI;
        return iHashCode6 + (c1918430zug != null ? c1918430zug.hashCode() : 0);
    }

    public final String toString() {
        return "SearchUserShowPageMobParams(enterMethod=" + this.LIZ + ", showType=" + this.LIZIZ + ", commentRoot=" + this.LIZJ + ", keyword=" + this.LIZLLL + ", imprId=" + this.LJ + ", imprPosi=" + this.LJFF + ", ignoreRecorded=" + this.LJI + ", isFullEditPage=" + this.LJII + ", enterFrom=" + this.LJIIIIZZ + ", commentTrackNode=" + this.LJIIIZ + ", friendItem=" + this.LJIIJ + ", user=" + this.LJIIJJI + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1062850dei(String str, CommentRoot commentRoot, String str2, int i, boolean z, int i2, String str3, C1055690dTA c1055690dTA, C1062920dep c1062920dep, int i3) {
        String str4;
        C1062920dep c1062920dep2 = c1062920dep;
        C1055690dTA c1055690dTA2 = c1055690dTA;
        boolean z2 = z;
        String str5 = str2;
        C1918430zug c1918430zugLIZ = null;
        if ((i3 & 2) != 0) {
            str4 = "individual";
        } else {
            str4 = null;
        }
        str5 = (i3 & 8) != 0 ? "" : str5;
        z2 = (i3 & 64) != 0 ? false : z2;
        c1055690dTA2 = (i3 & 512) != 0 ? null : c1055690dTA2;
        c1062920dep2 = (i3 & 1024) != 0 ? null : c1062920dep2;
        if ((i3 & 2048) != 0 && c1062920dep2 != null) {
            c1918430zugLIZ = c1062920dep2.LIZ();
        }
        this(str, str4, commentRoot, str5, null, i, z2, i2, str3, c1055690dTA2, c1062920dep2, c1918430zugLIZ);
    }

    public C1062850dei(String str, String showType, CommentRoot<?> commentRoot, String keyword, String str2, int i, boolean z, int i2, String str3, InterfaceC1051350dMA interfaceC1051350dMA, C1062920dep c1062920dep, C1918430zug c1918430zug) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = str;
        this.LIZIZ = showType;
        this.LIZJ = commentRoot;
        this.LIZLLL = keyword;
        this.LJ = str2;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = i2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = interfaceC1051350dMA;
        this.LJIIJ = c1062920dep;
        this.LJIIJJI = c1918430zug;
    }
}
