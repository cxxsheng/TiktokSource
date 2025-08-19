package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569230MEc {
    public final Float LIZ;
    public final Float LIZIZ;
    public final Float LIZJ;
    public final Float LIZLLL;
    public final Float LJ;
    public final Float LJFF;
    public final boolean LJI = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C569230MEc)) {
            return false;
        }
        C569230MEc c569230MEc = (C569230MEc) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c569230MEc.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c569230MEc.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c569230MEc.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c569230MEc.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c569230MEc.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c569230MEc.LJFF) && this.LJI == c569230MEc.LJI;
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.LJFF;
        return ((iHashCode5 + (f6 != null ? f6.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchViewParam(scaleX=");
        sb.append(this.LIZ);
        sb.append(", scaleY=");
        sb.append(this.LIZIZ);
        sb.append(", translationX=");
        sb.append(this.LIZJ);
        sb.append(", translationY=");
        sb.append(this.LIZLLL);
        sb.append(", pivotX=");
        sb.append(this.LJ);
        sb.append(", pivotY=");
        sb.append(this.LJFF);
        sb.append(", pinchToC2=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C569230MEc(Float f, Float f2, Float f3, Float f4, Float f5, Float f6) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
    }
}
