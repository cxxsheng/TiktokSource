package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905920ZZb {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final Surface LJ;
    public final SurfaceHolder LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C905920ZZb)) {
            return false;
        }
        C905920ZZb c905920ZZb = (C905920ZZb) obj;
        return Float.compare(this.LIZ, c905920ZZb.LIZ) == 0 && Float.compare(this.LIZIZ, c905920ZZb.LIZIZ) == 0 && Float.compare(this.LIZJ, c905920ZZb.LIZJ) == 0 && Float.compare(this.LIZLLL, c905920ZZb.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c905920ZZb.LJ) && Intrinsics.areEqual(this.LJFF, c905920ZZb.LJFF) && this.LJI == c905920ZZb.LJI;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        Surface surface = this.LJ;
        int iHashCode = (iFloatToIntBits + (surface == null ? 0 : surface.hashCode())) * 31;
        SurfaceHolder surfaceHolder = this.LJFF;
        return ((iHashCode + (surfaceHolder != null ? surfaceHolder.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraSurfaceParams(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", hight=");
        sb.append(this.LIZLLL);
        sb.append(", surface=");
        sb.append(this.LJ);
        sb.append(", surfaceHolder=");
        sb.append(this.LJFF);
        sb.append(", cropType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C905920ZZb(float f, float f2, float f3, float f4, Surface surface, int i, int i2) {
        surface = (i2 & 16) != 0 ? null : surface;
        i = (i2 & 64) != 0 ? 0 : i;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = surface;
        this.LJFF = null;
        this.LJI = i;
    }
}
