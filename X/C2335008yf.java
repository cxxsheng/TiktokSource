package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2335008yf {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final Float LIZ;
    public final Float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final C2298008sh LJ;
    public float LJFF;
    public float LJI;
    public float LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2335008yf)) {
            return false;
        }
        C2335008yf c2335008yf = (C2335008yf) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c2335008yf.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c2335008yf.LIZIZ) && Float.compare(this.LIZJ, c2335008yf.LIZJ) == 0 && Float.compare(this.LIZLLL, c2335008yf.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c2335008yf.LJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        return ((((((iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandscapeSlidePositionEvent(startX=");
        sb.append(this.LIZ);
        sb.append(", startY=");
        sb.append(this.LIZIZ);
        sb.append(", endX=");
        sb.append(this.LIZJ);
        sb.append(", endY=");
        sb.append(this.LIZLLL);
        sb.append(", landscapeScreenSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2335008yf(Float f, Float f2, float f3, float f4, C2298008sh landscapeScreenSize) {
        Intrinsics.checkNotNullParameter(landscapeScreenSize, "landscapeScreenSize");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = landscapeScreenSize;
    }
}
