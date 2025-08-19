package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719380S3p {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL = 0;
    public final int LJ;
    public final long LJFF;
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C719380S3p)) {
            return false;
        }
        C719380S3p c719380S3p = (C719380S3p) obj;
        return this.LIZ == c719380S3p.LIZ && this.LIZIZ == c719380S3p.LIZIZ && this.LIZJ == c719380S3p.LIZJ && this.LIZLLL == c719380S3p.LIZLLL && this.LJ == c719380S3p.LJ && this.LJFF == c719380S3p.LJFF && Intrinsics.areEqual(this.LJI, c719380S3p.LJI);
    }

    public final int hashCode() {
        int i = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool = this.LJI;
        return i2 + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScaleData(scaleUp=");
        sb.append(this.LIZ);
        sb.append(", topMenu=");
        sb.append(this.LIZIZ);
        sb.append(", minVideoHeight=");
        sb.append(this.LIZJ);
        sb.append(", maxVideoHeight=");
        sb.append(this.LIZLLL);
        sb.append(", marginBottom=");
        sb.append(this.LJ);
        sb.append(", animDuration=");
        sb.append(this.LJFF);
        sb.append(", loop=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C719380S3p(boolean z, int i, int i2, int i3, long j, Boolean bool) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LJ = i3;
        this.LJFF = j;
        this.LJI = bool;
    }
}
