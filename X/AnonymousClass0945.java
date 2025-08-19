package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0945, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0945 {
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

    public AnonymousClass0945() {
        this(null, null, null, null, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0945)) {
            return false;
        }
        AnonymousClass0945 anonymousClass0945 = (AnonymousClass0945) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0945.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0945.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0945.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0945.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass0945.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass0945.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass0945.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass0945.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass0945.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass0945.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongVideoRequest(albumId=");
        sb.append(this.LIZ);
        sb.append(", episodeId=");
        sb.append(this.LIZIZ);
        sb.append(", lastAlbumId=");
        sb.append(this.LIZJ);
        sb.append(", lastEpisodeId=");
        sb.append(this.LIZLLL);
        sb.append(", awemeId=");
        sb.append(this.LJ);
        sb.append(", highlightId=");
        sb.append(this.LJFF);
        sb.append(", highlightItemId=");
        sb.append(this.LJI);
        sb.append(", previousPage=");
        sb.append(this.LJII);
        sb.append(", enterMethod=");
        sb.append(this.LJIIIIZZ);
        sb.append(", entrance=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0945(String str, String str2, String str3, String str4, String str5, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & 64) != 0 ? null : str5;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
