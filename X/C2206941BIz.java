package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206941BIz {
    public long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Long LJI;
    public Long LJII;
    public Long LJIIIIZZ;
    public boolean LJIIIZ;

    public C2206941BIz() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2206941BIz)) {
            return false;
        }
        C2206941BIz c2206941BIz = (C2206941BIz) obj;
        return this.LIZ == c2206941BIz.LIZ && Intrinsics.areEqual(this.LIZIZ, c2206941BIz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2206941BIz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2206941BIz.LIZLLL) && Intrinsics.areEqual(this.LJ, c2206941BIz.LJ) && Intrinsics.areEqual(this.LJFF, c2206941BIz.LJFF) && Intrinsics.areEqual(this.LJI, c2206941BIz.LJI) && Intrinsics.areEqual(this.LJII, c2206941BIz.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2206941BIz.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Long l = this.LIZIZ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.LJIIIIZZ;
        return iHashCode7 + (l8 != null ? l8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobSwitchDirectly(touchTime=");
        sb.append(this.LIZ);
        sb.append(", finishRecognitionTime=");
        sb.append(this.LIZIZ);
        sb.append(", startPreloadTime=");
        sb.append(this.LIZJ);
        sb.append(", endPreloadTime=");
        sb.append(this.LIZLLL);
        sb.append(", startAnimTime=");
        sb.append(this.LJ);
        sb.append(", endAnimTime=");
        sb.append(this.LJFF);
        sb.append(", startOnEnterTime=");
        sb.append(this.LJI);
        sb.append(", endOnEnterTime=");
        sb.append(this.LJII);
        sb.append(", endBindDataTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2206941BIz(int i) {
        this.LIZ = 0L;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
