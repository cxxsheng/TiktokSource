package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRE, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRE {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Long LJFF;
    public final boolean LJI;
    public C754470Tbu LJII;
    public final String LJIIIIZZ;
    public final Float LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TRE)) {
            return false;
        }
        C0TRE c0tre = (C0TRE) obj;
        return this.LIZ == c0tre.LIZ && Intrinsics.areEqual(this.LIZIZ, c0tre.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0tre.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0tre.LIZLLL) && Intrinsics.areEqual(this.LJ, c0tre.LJ) && Intrinsics.areEqual(this.LJFF, c0tre.LJFF) && this.LJI == c0tre.LJI && Intrinsics.areEqual(this.LJII, c0tre.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0tre.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c0tre.LJIIIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (l == null ? 0 : l.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C754470Tbu c754470Tbu = this.LJII;
        int iHashCode6 = (iHashCode5 + (c754470Tbu == null ? 0 : c754470Tbu.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Float f = this.LJIIIZ;
        return iHashCode7 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoQualityKeyParams(isShoot=");
        sb.append(this.LIZ);
        sb.append(", materialType=");
        sb.append(this.LIZIZ);
        sb.append(", materialId=");
        sb.append(this.LIZJ);
        sb.append(", resolution=");
        sb.append(this.LIZLLL);
        sb.append(", bitrate=");
        sb.append(this.LJ);
        sb.append(", fileSize=");
        sb.append(this.LJFF);
        sb.append(", isFastImport=");
        sb.append(this.LJI);
        sb.append(", downgrade=");
        sb.append(this.LJII);
        sb.append(", fps=");
        sb.append(this.LJIIIIZZ);
        sb.append(", vqScore=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final Long LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public C0TRE(boolean z, String str, String str2, String str3, String str4, Long l, boolean z2, String str5, Float f, int i) {
        z2 = (i & 64) != 0 ? false : z2;
        str5 = (i & 256) != 0 ? null : str5;
        f = (i & 512) != 0 ? null : f;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = l;
        this.LJI = z2;
        this.LJII = null;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = f;
    }
}
