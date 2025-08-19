package X;

import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671860QGv {
    public final PointF LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C671860QGv)) {
            return false;
        }
        C671860QGv c671860QGv = (C671860QGv) obj;
        return Intrinsics.areEqual(this.LIZ, c671860QGv.LIZ) && this.LIZIZ == c671860QGv.LIZIZ && this.LIZJ == c671860QGv.LIZJ && Float.compare(this.LIZLLL, c671860QGv.LIZLLL) == 0 && Float.compare(this.LJ, c671860QGv.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c671860QGv.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        Integer num = this.LJFF;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offset:");
        sb.append(this.LIZ);
        sb.append(",dW:");
        sb.append(this.LIZIZ);
        sb.append(",dH:");
        sb.append(this.LIZJ);
        sb.append(",aW:");
        sb.append(this.LIZLLL);
        sb.append(",aH:");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C671860QGv(PointF mp4Offset, int i, int i2, float f, float f2, Integer num) {
        Intrinsics.checkNotNullParameter(mp4Offset, "mp4Offset");
        this.LIZ = mp4Offset;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = num;
    }
}
