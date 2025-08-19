package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRG {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final String LJI;
    public final Float LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TRG)) {
            return false;
        }
        C0TRG c0trg = (C0TRG) obj;
        return Intrinsics.areEqual(this.LIZ, c0trg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0trg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0trg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0trg.LIZLLL) && Intrinsics.areEqual(this.LJ, c0trg.LJ) && Intrinsics.areEqual(this.LJFF, c0trg.LJFF) && Intrinsics.areEqual(this.LJI, c0trg.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c0trg.LJII);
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
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f = this.LJII;
        return iHashCode7 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoQualitySourceKeyParams(materialType=");
        sb.append(this.LIZ);
        sb.append(", materialId=");
        sb.append(this.LIZIZ);
        sb.append(", resolution=");
        sb.append(this.LIZJ);
        sb.append(", bitrate=");
        sb.append(this.LIZLLL);
        sb.append(", fileSize=");
        sb.append(this.LJ);
        sb.append(", materialIdEdited=");
        sb.append(this.LJFF);
        sb.append(", materialPathEdited=");
        sb.append(this.LJI);
        sb.append(", vqScore=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C0TRG(String str, String str2, String str3, String str4, Long l, String str5, String str6, Float f) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = f;
    }
}
