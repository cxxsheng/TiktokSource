package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520480KMp {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final Number LIZLLL;
    public final String LJ;
    public final String LJFF;
    public String LJI;
    public final String LJII;
    public Double LJIIIIZZ;
    public Double LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C520480KMp)) {
            return false;
        }
        C520480KMp c520480KMp = (C520480KMp) obj;
        return Intrinsics.areEqual(this.LIZ, c520480KMp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c520480KMp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c520480KMp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c520480KMp.LIZLLL) && Intrinsics.areEqual(this.LJ, c520480KMp.LJ) && Intrinsics.areEqual(this.LJFF, c520480KMp.LJFF) && Intrinsics.areEqual(this.LJI, c520480KMp.LJI) && Intrinsics.areEqual(this.LJII, c520480KMp.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c520480KMp.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c520480KMp.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Number number = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (number == null ? 0 : number.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.LJIIIZ;
        return iHashCode9 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeRateMaterialStruct(id=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", base64=");
        sb.append(this.LIZJ);
        sb.append(", mediaType=");
        sb.append(this.LIZLLL);
        sb.append(", contentSource=");
        sb.append(this.LJ);
        sb.append(", assetId=");
        sb.append(this.LJFF);
        sb.append(", uri=");
        sb.append(this.LJI);
        sb.append(", originPath=");
        sb.append(this.LJII);
        sb.append(", latitude=");
        sb.append(this.LJIIIIZZ);
        sb.append(", longitude=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C520480KMp(String id, String str, String str2, Number number, String str3, String str4, String str5, String str6, int i) {
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & 64) != 0 ? null : str5;
        str6 = (i & 128) != 0 ? null : str6;
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = number;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
