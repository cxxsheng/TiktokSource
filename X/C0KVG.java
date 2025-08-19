package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVG {
    public final boolean LIZ;
    public final long LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final C0KVC LJ;
    public final C0KVC LJFF;
    public final C0KVD LJI;
    public final C0KVD LJII;

    public C0KVG() {
        this(false, null, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KVG)) {
            return false;
        }
        C0KVG c0kvg = (C0KVG) obj;
        return this.LIZ == c0kvg.LIZ && this.LIZIZ == c0kvg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0kvg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kvg.LIZLLL) && Intrinsics.areEqual(this.LJ, c0kvg.LJ) && Intrinsics.areEqual(this.LJFF, c0kvg.LJFF) && Intrinsics.areEqual(this.LJI, c0kvg.LJI) && Intrinsics.areEqual(this.LJII, c0kvg.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LIZJ;
        int iHashCode = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C0KVC c0kvc = this.LJ;
        int iHashCode3 = (iHashCode2 + (c0kvc == null ? 0 : c0kvc.hashCode())) * 31;
        C0KVC c0kvc2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c0kvc2 == null ? 0 : c0kvc2.hashCode())) * 31;
        C0KVD c0kvd = this.LJI;
        int iHashCode5 = (iHashCode4 + (c0kvd == null ? 0 : c0kvd.hashCode())) * 31;
        C0KVD c0kvd2 = this.LJII;
        return iHashCode5 + (c0kvd2 != null ? c0kvd2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseUploadData(success=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(", mainPic=");
        sb.append(this.LJ);
        sb.append(", sensePic=");
        sb.append(this.LJFF);
        sb.append(", feMainPic=");
        sb.append(this.LJI);
        sb.append(", feSensePic=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KVG(boolean z, C0KVC c0kvc, C0KVC c0kvc2, C0KVD c0kvd, C0KVD c0kvd2, int i) {
        z = (i & 1) != 0 ? false : z;
        c0kvc = (i & 16) != 0 ? null : c0kvc;
        c0kvc2 = (i & 32) != 0 ? null : c0kvc2;
        c0kvd = (i & 64) != 0 ? null : c0kvd;
        c0kvd2 = (i & 128) != 0 ? null : c0kvd2;
        this.LIZ = z;
        this.LIZIZ = 0L;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = c0kvc;
        this.LJFF = c0kvc2;
        this.LJI = c0kvd;
        this.LJII = c0kvd2;
    }
}
