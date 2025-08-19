package X;

import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19759812Cr {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final TokenCert LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19759812Cr)) {
            return false;
        }
        C19759812Cr c19759812Cr = (C19759812Cr) obj;
        return this.LIZ == c19759812Cr.LIZ && this.LIZIZ == c19759812Cr.LIZIZ && this.LIZJ == c19759812Cr.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19759812Cr.LIZLLL) && Intrinsics.areEqual(this.LJ, c19759812Cr.LJ) && Intrinsics.areEqual(this.LJFF, c19759812Cr.LJFF) && Intrinsics.areEqual(this.LJI, c19759812Cr.LJI) && Intrinsics.areEqual(this.LJII, c19759812Cr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19759812Cr.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        Integer num = this.LJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJIIIIZZ;
        return iHashCode5 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CGVideoCaptureConfig(cameraId=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", bpeaToken=");
        sb.append(this.LIZLLL);
        sb.append(", fps=");
        sb.append(this.LJ);
        sb.append(", maxBitRate=");
        sb.append(this.LJFF);
        sb.append(", minBitRate=");
        sb.append(this.LJI);
        sb.append(", codecMode=");
        sb.append(this.LJII);
        sb.append(", codecId=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19759812Cr(int i, int i2, int i3, TokenCert bpeaToken, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        Intrinsics.checkNotNullParameter(bpeaToken, "bpeaToken");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = bpeaToken;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = num4;
        this.LJIIIIZZ = num5;
    }
}
