package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Af, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21537019Af {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21537019Af)) {
            return false;
        }
        C21537019Af c21537019Af = (C21537019Af) obj;
        return Float.compare(this.LIZ, c21537019Af.LIZ) == 0 && Float.compare(this.LIZIZ, c21537019Af.LIZIZ) == 0 && this.LIZJ == c21537019Af.LIZJ && this.LIZLLL == c21537019Af.LIZLLL && this.LJ == c21537019Af.LJ && this.LJFF == c21537019Af.LJFF && this.LJI == c21537019Af.LJI && Intrinsics.areEqual(this.LJII, c21537019Af.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21537019Af.LJIIIIZZ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str = this.LJII;
        int iHashCode = (iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantGuideConfig(lottieDesX=");
        sb.append(this.LIZ);
        sb.append(", lottieDesY=");
        sb.append(this.LIZIZ);
        sb.append(", inspireItemCount=");
        sb.append(this.LIZJ);
        sb.append(", inspireTime=");
        sb.append(this.LIZLLL);
        sb.append(", inspireNum=");
        sb.append(this.LJ);
        sb.append(", styleType=");
        sb.append(this.LJFF);
        sb.append(", benefitType=");
        sb.append(this.LJI);
        sb.append(", maskGuideText=");
        sb.append(this.LJII);
        sb.append(", maskGuideSubText=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C21537019Af(float f, float f2, int i, int i2, int i3, String str, String str2) {
        this(f, f2, 0, i, i2, i3, 0, str, str2);
    }

    public C21537019Af(float f, float f2, int i, int i2, int i3, int i4, int i5, String str, String str2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = str;
        this.LJIIIIZZ = str2;
    }
}
