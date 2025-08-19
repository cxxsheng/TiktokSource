package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5A, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O5A {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Float LIZJ;
    public final Float LIZLLL;
    public final Long LJ;
    public final long LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0O5A)) {
            return false;
        }
        C0O5A c0o5a = (C0O5A) obj;
        return Intrinsics.areEqual(this.LIZ, c0o5a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0o5a.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c0o5a.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c0o5a.LIZLLL) && Intrinsics.areEqual(this.LJ, c0o5a.LJ) && this.LJFF == c0o5a.LJFF && this.LJI == c0o5a.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l != null ? l.hashCode() : 0)) * 31;
        long j = this.LJFF;
        return ((iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OverMaskConfig(color=");
        sb.append(this.LIZ);
        sb.append(", radius=");
        sb.append(this.LIZIZ);
        sb.append(", startAlpha=");
        sb.append(this.LIZJ);
        sb.append(", endAlpha=");
        sb.append(this.LIZLLL);
        sb.append(", animationDuration=");
        sb.append(this.LJ);
        sb.append(", maxDuration=");
        sb.append(this.LJFF);
        sb.append(", minHeight=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0O5A(String str, Integer num, Float f, Float f2, Long l, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = l;
        this.LJFF = j;
        this.LJI = i;
    }
}
